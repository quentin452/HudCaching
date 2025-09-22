package fr.iamacat.hudcaching;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import fr.iamacat.hudcaching.proxy.CommonProxy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(modid = HudCachingMod.MODID, version = HudCachingMod.VERSION, name = HudCachingMod.NAME)
public class HudCachingMod {
    public static final String MODID = "hudcaching";
    public static final String NAME = "HUD Caching Standalone";
    public static final String VERSION = "1.0.0";

    public static final Logger LOGGER = LogManager.getLogger(MODID);

    @SidedProxy(clientSide = "fr.iamacat.hudcaching.proxy.ClientProxy", serverSide = "fr.iamacat.hudcaching.proxy.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        LOGGER.info("HUD Caching Standalone starting...");
        proxy.preInit(event);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.init(event);
    }
}