package cn.dave12138.ars_repairing;

//import cn.dave12138.ars_repairing.registry.ModRegistry;

import cn.dave12138.ars_repairing.other_plan.ArsNouveauPlans;
import cn.dave12138.ars_repairing.other_plan.VampirismPlans;
import cn.dave12138.ars_repairing.other_plan.YuanCraftPlans;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(ArsRepairing.MOD_ID)
public class ArsRepairing {
    public static final String MOD_ID = "ars_repairing";

    static final Logger LOGGER = LogManager.getLogger();

    public ArsRepairing(IEventBus modbus, ModContainer modContainer) {
//        IEventBus modbus = FMLJavaModLoadingContext.get().getModEventBus();
        modbus.addListener(this::setup);
//        modbus.addListener(this::doClientStuff);
//        NeoForge.EVENT_BUS.register(this);
//        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    //    @SubscribeEvent
    private void setup(final FMLCommonSetupEvent event) {
//        ArsNouveauRegistry.registerSounds();
//        这里应该用反射扫描批量注册的，可惜java根本没办法很方便的这么写
//        换C#直接秒了（
        RepairPlans.registerPlanClass(ArsNouveauPlans.class);
        RepairPlans.registerPlanClass(YuanCraftPlans.class);
        RepairPlans.registerPlanClass(VampirismPlans.class);
    }

//
//    private void doClientStuff(final FMLClientSetupEvent event) {
//
//    }
//
//    // You can use SubscribeEvent and let the Event Bus discover methods to call
//    @SubscribeEvent
//    public void onServerStarting(ServerStartingEvent event) {
//        // do something when the server starts
//        LOGGER.info("HELLO from server starting");
//    }

}
