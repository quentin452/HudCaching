package fr.iamacat.hudcaching.asm;

import com.falsepattern.lib.mixin.IMixin;
import com.falsepattern.lib.mixin.ITargetedMod;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.function.Predicate;

import static com.falsepattern.lib.mixin.IMixin.PredicateHelpers.condition;

@RequiredArgsConstructor
public enum Mixin implements IMixin {
    MixinEntityRendererClass(Side.CLIENT, condition(() -> true), "MixinEntityRenderer"),
    MixinGuiIngameClass(Side.CLIENT, condition(() -> true), "MixinGuiIngame"),
    MixinGuiIngameForgeClass(Side.CLIENT, condition(() -> true), "MixinGuiIngameForge"),
    MixinFramebufferClass(Side.CLIENT, condition(() -> true), "MixinFramebuffer");

    @Getter
    private final Side side;
    @Getter
    private final Predicate<List<ITargetedMod>> filter;
    @Getter
    private final String mixin;
}