package fr.iamacat.hudcaching.proxy;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import fr.iamacat.hudcaching.HUDCaching;
import fr.iamacat.hudcaching.config.HudCachingConfig;
import net.minecraftforge.common.MinecraftForge;

public class ClientProxy extends CommonProxy {
    
    @Override
    public void preInit(FMLPreInitializationEvent event) {
        super.preInit(event);
        
        HudCachingConfig.init(event.getSuggestedConfigurationFile());
    }
    
    @Override
    public void init(FMLInitializationEvent event) {
        super.init(event);
        
        if (HudCachingConfig.enableHudCaching) {
            FMLCommonHandler.instance().bus().register(HUDCaching.INSTANCE);
            MinecraftForge.EVENT_BUS.register(HUDCaching.INSTANCE);
        }
    }
}