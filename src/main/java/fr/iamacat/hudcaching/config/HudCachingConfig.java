package fr.iamacat.hudcaching.config;

import net.minecraftforge.common.config.Configuration;
import java.io.File;

public class HudCachingConfig {
    
    public static boolean enableHudCaching = true;
    public static int hudCachingFPS = 20;
    
    private static Configuration config;
    
    public static void init(File configFile) {
        config = new Configuration(configFile);
        
        loadConfig();
    }
    
    public static void loadConfig() {
        config.load();
        
        enableHudCaching = config.getBoolean("enableHudCaching", "general", true, 
            "Enable HUD caching for improved performance. Renders HUD elements once per multiple frames and reuses the result.");
        
        hudCachingFPS = config.getInt("hudCachingFPS", "general", 20, 1, 60, 
            "The amount of frames to wait before updating the HUD elements. Higher values = better performance but less responsive HUD.");
        
        if (config.hasChanged()) {
            config.save();
        }
    }
}