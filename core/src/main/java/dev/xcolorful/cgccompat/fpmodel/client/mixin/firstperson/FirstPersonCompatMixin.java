package dev.xcolorful.cgccompat.fpmodel.client.mixin.firstperson;

import dev.xcolorful.cgccompat.fpmodel.core.config.CgccFPMConfig;
import dev.xcolorful.customgun.client.compat.firstperson.FirstPersonCompat;
import dev.tr7zw.firstperson.FirstPersonModelCore;
import dev.tr7zw.firstperson.versionless.config.FirstPersonSettings;
import dev.tr7zw.firstperson.versionless.config.VanillaHands;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import javax.annotation.Nullable;

/**
 * 把 CGC 预留的钩子 {@code FirstPersonCompat} 接到 First-person Model 上
 */
@Mixin(FirstPersonCompat.class)
public class FirstPersonCompatMixin {

    @Inject(method = "enableFirstPersonRenderCompat", at = @At("HEAD"),
            cancellable = true,
            remap = false)
    private static void cgccfpmodel$enableFirstPersonRenderCompat(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(CgccFPMConfig.enableFirstPersonRenderCompat);
    }

    /**
     * FPM 的这些配置都会让它让出第一人称手部渲染：
     * <ul>
     *     <li>{@link VanillaHands#ALL} / {@link VanillaHands#ALL_DOUBLE}：始终显示原版手</li>
     *     <li>{@link VanillaHands#ITEMS}：手持任意物品时显示原版手；能走到这里说明主手是 CGC 动画物品（非空）</li>
     *     <li>{@code autoVanillaHands}：FPM 只渲染身体</li>
     *     <li>{@code autoToggleModItems}：FPM 完全不接管</li>
     * </ul>
     */
    @Inject(method = "shouldRenderVanillaHand", at = @At("HEAD"),
            cancellable = true,
            remap = false)
    private static void cgccfpmodel$shouldRenderVanillaHand(ResourceLocation itemLocation,
                                                            CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(cgccfpmodel$isConfiguredVanillaHand(itemLocation));
    }

    private static boolean cgccfpmodel$isConfiguredVanillaHand(@Nullable ResourceLocation itemLocation) {
        if (itemLocation == null) return false;

        FirstPersonModelCore firstPersonModel = FirstPersonModelCore.instance;
        if (firstPersonModel == null) return false;

        FirstPersonSettings config = firstPersonModel.getConfig();
        if (config == null) return false;

        VanillaHands mode = config.vanillaHandsMode;
        switch (mode) {
            case OFF -> {}
            case ALL, ALL_DOUBLE, ITEMS -> {
                return true;
            }
            default -> {}
        }

        String itemId = itemLocation.toString();
        return (config.autoVanillaHands != null && config.autoVanillaHands.contains(itemId))
                || (config.autoToggleModItems != null && config.autoToggleModItems.contains(itemId));
    }
}
