package fr.iamacat.hudcaching.mixins.client;

import fr.iamacat.hudcaching.HUDCaching;
import net.minecraft.client.gui.GuiIngame;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiIngame.class)
public class MixinGuiIngame {
    
    @Inject(method = "renderGameOverlay", at = @At("HEAD"))
    private void hudcaching$resetCaptures(CallbackInfo ci) {
        if (HUDCaching.renderingCacheOverride) {
            HUDCaching.renderVignetteCaptured = false;
            HUDCaching.renderHelmetCaptured = false;
            HUDCaching.renderPortalCapturedTicks = -1;
        }
    }
    
    @Inject(method = "renderVignette", at = @At("HEAD"), cancellable = true)
    private void hudcaching$captureRenderVignette(CallbackInfo ci) {
        if (HUDCaching.renderingCacheOverride) {
            HUDCaching.renderVignetteCaptured = true;
            ci.cancel();
        }
    }
    
    @Inject(method = "renderPumpkinBlur", at = @At("HEAD"), cancellable = true)
    private void hudcaching$captureRenderPumpkinBlur(CallbackInfo ci) {
        if (HUDCaching.renderingCacheOverride) {
            HUDCaching.renderHelmetCaptured = true;
            ci.cancel();
        }
    }
    
    @Inject(method = "func_130015_b", at = @At("HEAD"), cancellable = true)
    private void hudcaching$captureRenderPortal(float partialTicks, int width, int height, CallbackInfo ci) {
        if (HUDCaching.renderingCacheOverride) {
            HUDCaching.renderPortalCapturedTicks = partialTicks;
            ci.cancel();
        }
    }
}