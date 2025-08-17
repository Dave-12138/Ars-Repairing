package cn.dave12138.ars_repairing;

import cn.dave12138.ars_repairing.event.RepairingTimer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.ICapabilityProvider;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, modid = ArsRepairing.MOD_ID)
public class ArsRepairingReg {

    @SubscribeEvent
    public static void registerRepairingTimerCap(RegisterCapabilitiesEvent event) {
        event.registerEntity(RepairingTimer.CAPABILITY, EntityType.PLAYER, new ICapabilityProvider<>() {
            private RepairingTimer cache;

            @Override
            public @Nullable RepairingTimer getCapability(@NotNull Player player, Void unused) {
                if (player instanceof ServerPlayer) {
                    if (cache == null) {
                        cache = new RepairingTimer();
                    }
                    return cache;
                }
                return null;
            }
        });
    }
}
