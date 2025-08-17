package cn.dave12138.ars_repairing;

//import net.neoforged.common.ForgeConfigSpec;
//import net.neoforged.eventbus.api.SubscribeEvent;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, modid = ArsRepairing.MOD_ID)
public class Config {

    private static final ModConfigSpec.Builder BUILDER;
    private static final ModConfigSpec.IntValue REPAIRING_DELAY;
    private static final ModConfigSpec.IntValue REPAIRING_COST;
    private static final ModConfigSpec.IntValue REPAIRING_COST_BASE;
    private static final ModConfigSpec.IntValue REPAIRING_BONUS;
    private static final ModConfigSpec.BooleanValue ENCHANTED_ONLY;
    static final ModConfigSpec SPEC;

    static {
        BUILDER = new ModConfigSpec.Builder();
        REPAIRING_DELAY = BUILDER
                .comment("两次维修之间的间隔，单位Tick。 20 ticks = 1秒。魔艺原版为200。-1关闭，最小0，默认为20。")
                .defineInRange("repairingDelay", 20, -1, Integer.MAX_VALUE);
        REPAIRING_COST_BASE = BUILDER
                .comment("每次触发维修消耗的魔力。默认 20。")
                .defineInRange("repairingCostBase", 20, 0, Integer.MAX_VALUE);
        REPAIRING_COST = BUILDER
                .comment("每次维修一个物品（格）时额外消耗的魔力，单位为Mana/个物品。默认 0。")
                .defineInRange("repairingCost", 0, 0, Integer.MAX_VALUE);
        REPAIRING_BONUS = BUILDER
                .comment("每次维修提升的耐久值是修复纤维等级+该值，魔艺原版为1。如果为负数可以消耗魔力倒扣耐久。这里默认为0。")
                .defineInRange("repairingBonus", 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        ENCHANTED_ONLY = BUILDER
                .comment("只修附魔物品，默认false。")
                .define("enchantedOnly", false);

        SPEC = BUILDER.build();
    }

    public static int getRepairingDelay() {
        return repairingDelay;
    }

    public static int getRepairingCost() {
        return repairingCost;
    }

    public static int getRepairingCostBase() {
        return repairingCostBase;
    }

    public static int getRepairingBonus() {
        return repairingBonus;
    }
    public static boolean isEnchantedOnly() {
        return enchantedOnly;
    }

    private static int repairingDelay = 20;
    private static int repairingCostBase = 20;
    private static int repairingCost;
    private static int repairingBonus;
    private static boolean enchantedOnly;


    private static void renewConfig() {
        repairingDelay = REPAIRING_DELAY.get();
        repairingCostBase = REPAIRING_COST_BASE.get();
        repairingCost = REPAIRING_COST.get();
        repairingBonus = REPAIRING_BONUS.get();
        enchantedOnly = ENCHANTED_ONLY.get();
    }

    @SubscribeEvent
    public static void onLoad(ModConfigEvent.Loading event) {
        renewConfig();
    }

    @SubscribeEvent
    public static void onReload(final ModConfigEvent.Reloading configEvent) {
        renewConfig();
    }

}
