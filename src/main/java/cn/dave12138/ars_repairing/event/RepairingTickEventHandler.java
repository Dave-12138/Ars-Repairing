package cn.dave12138.ars_repairing.event;

import cn.dave12138.ars_repairing.ArsRepairing;
import cn.dave12138.ars_repairing.Config;
import cn.dave12138.ars_repairing.RepairPlans;
import com.hollingsworth.arsnouveau.api.util.PerkUtil;
import com.hollingsworth.arsnouveau.common.capability.ManaCap;
import com.hollingsworth.arsnouveau.common.perk.RepairingPerk;
import com.hollingsworth.arsnouveau.setup.registry.CapabilityRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.items.IItemHandler;

import java.util.Optional;


@EventBusSubscriber
public class RepairingTickEventHandler {
    public static final TagKey<Item> NO_REPAIR = ItemTags.create(ResourceLocation.fromNamespaceAndPath(ArsRepairing.MOD_ID, "no_repair"));

    //tick
    @SubscribeEvent
    public static void playerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player instanceof ServerPlayer serverPlayer) {
//                "修复升级"等级,最高也就3
            double repairLevel = PerkUtil.countForPerk(RepairingPerk.INSTANCE, serverPlayer);
            if (repairLevel > 0) {
                Optional.ofNullable(serverPlayer.getCapability(RepairingTimer.CAPABILITY)).ifPresent(repairingTimer -> {
                    repairingTimer.startRepair();
                    if (repairingTimer.canRepair()) {
//                            用传参传等级可以节省一丁点微不足道的性能。。。吗？
                        repairAll(serverPlayer, repairLevel);
                    }
                    repairingTimer.startRepair();
                });
            }
//                tick
            Optional.ofNullable(serverPlayer.getCapability(RepairingTimer.CAPABILITY)).ifPresent(RepairingTimer::tick);
        }


    }

    private static void repairAll(Player player, double repairLevel) {
        Optional.of(CapabilityRegistry.getMana(player)).ifPresent(mana -> {
//        没魔力就一个也不修了
            if (mana.getCurrentMana() < Config.getRepairingCost() + Config.getRepairingCostBase()) {
                return;
            }

            IItemHandler inv = player.getCapability(Capabilities.ItemHandler.ENTITY);
            if (inv != null) {
                var baseUsed = false;
                for (int i = 0; i < inv.getSlots(); i++) {
                    ItemStack stack = inv.getStackInSlot(i);
                    if (tryRepair(player, stack, repairLevel, Config.getRepairingCost()) && !baseUsed) {
                        baseUsed = true;
                        mana.removeMana(Config.getRepairingCostBase());
                    }
                }
            }
        });
    }

    private static boolean tryRepair(Player player, ItemStack stack, double repairLevel, int cost) {
//        空槽不修，满耐久不修，主手正在用也不修不然可能打断操作
        if (stack.isEmpty() || stack.getDamageValue() <= 0 || (stack == player.getMainHandItem() && player.swinging)) {
            return false;
        }
//        有ars_repairing:no_repair标签不修
        if (stack.is(NO_REPAIR)) {
            return false;
        }
//        仅限附魔物品时不修无附魔
        if (Config.isEnchantedOnly() && !stack.isEnchanted()) {
            return false;
        }
//        配置是缓存着的，怎么会有额外性能开销呢
//        单物品修一次的消耗
        //        额外修正
        int extraDurability = Config.getRepairingBonus();
        ManaCap mana = CapabilityRegistry.getMana(player);
        if (mana == null) return false;
        if (mana.getCurrentMana() <= cost) return false;
        if (RepairPlans.repair(player, stack, (int) repairLevel, extraDurability)) {
            mana.removeMana(cost);
            return true;
        }
        return false;

//         魔艺自带的修理逻辑，感觉不如修复护符。。。强度
//        RepairingPerk.attemptRepair(stack, player);
    }

}
