package cn.dave12138.ars_repairing.other_plan;

import cn.dave12138.ars_repairing.reflection.RepairPlan;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

//原石工艺
public class YuanCraftPlans {
    /**
     * 奇物 神秘磁力
     */
    @RepairPlan("item.primogemcraft.qwsmcl")
    public static boolean repairSmCl(Player player, ItemStack stack, int repairLevel, int extraDurability) {

//        什么意思，神秘磁力_生效？
        var tagName = "smcl_sx";
        double old = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble(tagName);
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putDouble(tagName, Math.max(old - (repairLevel + extraDurability), 0)));
//        damage就不用改了，它会自动变过去
        return true;
    }

    /**
     * 奇物 错误代码
     */
    @RepairPlan({"item.primogemcraft.jingqueyouyadaima",
            "item.primogemcraft.luanqibazaodedaima",
            "item.primogemcraft.meiyouzhushidaima",
            "item.primogemcraft.wuxiandiguidedaima",
            "item.primogemcraft.youdianqiqiaodedaima",
            "item.primogemcraft.zhongguizhongjudedaima"})
    public static boolean repairCodes(Player player, ItemStack stack, int repairLevel, int extraDurability) {
        CompoundTag tag = player.getPersistentData();
        for (int i = 0; i < 6; i++) {
            String tagName = "daima%d_naijiu".formatted(i + 1);
            tag.putBoolean(tagName, true);
        }
        return true;
    }

    /**
     * 经验书
     */
    @RepairPlan({"item.primogemcraft.liulangzhedejingyan",
            "item.primogemcraft.dayingxiongdejingyan",
            "item.primogemcraft.maoxianjiadejingyan"})
    public static boolean repairKnowledgeBook(ItemStack stack, int repairLevel, int extraDurability) {
        final String tagName = "naijiu_xianzhi";
        double old = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble(tagName);
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putDouble(tagName, Math.min(old + repairLevel + extraDurability, stack.getMaxDamage())));
//        damage就不用改了，它会自动变过去
        return true;
    }

}
