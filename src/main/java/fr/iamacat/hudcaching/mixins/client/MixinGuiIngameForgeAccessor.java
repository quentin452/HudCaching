package fr.iamacat.hudcaching.mixins.client;

import fr.iamacat.hudcaching.interfaces.GuiIngameForgeAccessor;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.client.GuiIngameForge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(GuiIngameForge.class)
public abstract class MixinGuiIngameForgeAccessor implements GuiIngameForgeAccessor {

    @Invoker(value = "renderCrosshairs", remap = false)
    public abstract void callRenderCrosshairs(int width, int height);

    @Invoker(value = "renderHelmet", remap = false)
    public abstract void callRenderHelmet(ScaledResolution res, float partialTicks, boolean hasScreen, int mouseX, int mouseY);

    @Invoker(value = "renderPortal", remap = false)
    public abstract void callRenderPortal(int width, int height, float partialTicks);
}