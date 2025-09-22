package fr.iamacat.hudcaching.mixins.client;

import fr.iamacat.hudcaching.interfaces.GuiIngameAccessor;
import net.minecraft.client.gui.GuiIngame;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(GuiIngame.class)
public abstract class MixinGuiIngameAccessor implements GuiIngameAccessor {

    @Invoker("renderVignette")
    public abstract void callRenderVignette(float brightness, int width, int height);

    @Invoker("renderPumpkinBlur")
    public abstract void callRenderPumpkinBlur(int width, int height);

    @Invoker("func_130015_b")
    public abstract void callRenderPortal(float partialTicks, int width, int height);
}