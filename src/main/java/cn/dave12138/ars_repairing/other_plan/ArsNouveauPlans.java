package cn.dave12138.ars_repairing.other_plan;

import cn.dave12138.ars_repairing.reflection.RepairPlan;
import com.hollingsworth.arsnouveau.api.potion.IPotionProvider;
import com.hollingsworth.arsnouveau.api.registry.PotionProviderRegistry;
import com.hollingsworth.arsnouveau.common.items.PotionFlask;
import com.hollingsworth.arsnouveau.common.items.data.MultiPotionContents;
import com.hollingsworth.arsnouveau.setup.registry.DataComponentRegistry;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;

public class ArsNouveauPlans {
    private static final String POTION_FLASK_NAME = "item.ars_nouveau.potion_flask";
    private static final String POTION_FLASK_NAME_2 = "item.ars_nouveau.potion_flask_extend_time";
    private static final String POTION_FLASK_NAME_3 = "item.ars_nouveau.potion_flask_amplify";

    @RepairPlan({POTION_FLASK_NAME, POTION_FLASK_NAME_2, POTION_FLASK_NAME_3})
    public static boolean repairFlask(Player player, ItemStack stack, int repairLevel, int extraDurability) {
//        因为是新生魔艺的附属mod，可以直接调用新生魔艺里的实现
        if (stack.getItem() instanceof PotionFlask flask) {
            IPotionProvider data = PotionProviderRegistry.from(stack);
            if (data != null) {
                int usesRemaining = data.usesRemaining(stack);
                int maxUses = data.maxUses(stack);
                PotionContents contents = data.getPotionData(stack);
                var newContents = new MultiPotionContents(usesRemaining + 1, contents, maxUses);
                stack.set(DataComponentRegistry.MULTI_POTION, newContents);
                return true;
            }

        }
        return false;
    }
}
