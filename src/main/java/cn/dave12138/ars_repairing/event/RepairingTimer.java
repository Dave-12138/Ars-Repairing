package cn.dave12138.ars_repairing.event;

import cn.dave12138.ars_repairing.ArsRepairing;
import cn.dave12138.ars_repairing.Config;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.capabilities.EntityCapability;

//@AutoRegisterCapability
public class RepairingTimer {
    public static final String NAME = "repairing_timer";
    public static final EntityCapability<RepairingTimer, Void> CAPABILITY = EntityCapability.createVoid(ResourceLocation.fromNamespaceAndPath(ArsRepairing.MOD_ID, NAME), RepairingTimer.class);
    private int tickCount = 0;
    private boolean shouldUpdate = false;

    public void tick() {
        if (shouldUpdate) {
            if (tickCount > 0) {
                tickCount--;
            }
            shouldUpdate = false;
        }
    }

    public void startRepair() {
        shouldUpdate = Config.getRepairingDelay() != -1;
    }

    public boolean canRepair() {
        if (tickCount == 0) {
            tickCount = Config.getRepairingDelay();
            shouldUpdate = false;
            return true;
        }
        return false;
    }


}
