package fr.iamacat.hudcaching.mixins.client;

import fr.iamacat.hudcaching.HUDCaching;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.client.GuiIngameForge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiIngameForge.class)
public class MixinGuiIngameForge {
    
    @Inject(method = "renderGameOverlay", at = @At("HEAD"))
    private void hudcaching$resetCaptures(CallbackInfo ci) {
        if (HUDCaching.renderingCacheOverride) {
            HUDCaching.renderVignetteCaptured = false;
            HUDCaching.renderHelmetCaptured = false;
            HUDCaching.renderPortalCapturedTicks = -1;
            HUDCaching.renderCrosshairsCaptured = false;
        }
    }

    @Inject(method = "renderCrosshairs", at = @At("HEAD"), cancellable = true, remap = false)
    private void hudcaching$captureRenderCrosshair(CallbackInfo ci) {
        if (HUDCaching.renderingCacheOverride) {
            HUDCaching.renderCrosshairsCaptured = true;
            HUDCaching.fixGLStateBeforeRenderingCache();
            ci.cancel();
        }
    }

    @Inject(method = "renderHelmet", at = @At("HEAD"), cancellable = true, remap = false)
    private void hudcaching$captureRenderHelmet(ScaledResolution res, float partialTicks, boolean hasScreen, int mouseX, int mouseY, CallbackInfo ci) {
        if (HUDCaching.renderingCacheOverride) {
            HUDCaching.renderHelmetCaptured = true;
            ci.cancel();
        }
    }

    @Inject(method = "renderPortal", at = @At("HEAD"), cancellable = true, remap = false)
    private void hudcaching$captureRenderPortal(int width, int height, float partialTicks, CallbackInfo ci) {
        if (HUDCaching.renderingCacheOverride) {
            HUDCaching.renderPortalCapturedTicks = partialTicks;
            ci.cancel();
        }
    }
}