package dev.xcolorful.cgccompat.fpmodel.client.mixin.firstperson;

import dev.tr7zw.firstperson.LogicHandler;
import dev.xcolorful.customgun.client.compat.firstperson.FirstPersonCompat;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 当 CGC 本帧接管第一人称手部渲染时，让 FPM 让出手部；未开启兼容或 CGC 没有可渲染物品时保持原行为。
 * <ul>
 *     <li>{@link #cgccfpmodel$showVanillaHands}：FPM 不再取消手部事件</li>
 *     <li>{@link #cgccfpmodel$hideArmsAndItems}：FPM 隐藏模型手臂和模型手持物</li>
 * </ul>
 * 判定全部来自 CGC 的 {@link FirstPersonCompat}：keeper 物品（含收枪窗口）才是本帧真正要渲染的物品，
 * 因此不会出现 FPM 读实时手持槽位导致的切枪/收枪闪烁。
 */
@Mixin(LogicHandler.class)
public class LogicHandlerMixin {

    @Inject(method = "showVanillaHands()Z", at = @At("HEAD"),
            cancellable = true,
            remap = false)
    private void cgccfpmodel$showVanillaHands(CallbackInfoReturnable<Boolean> cir) {
        if (cgccfpmodel$shouldForceYield()) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "hideArmsAndItems(Lnet/minecraft/world/entity/LivingEntity;)Z", at = @At("HEAD"),
            cancellable = true,
            remap = false)
    private void cgccfpmodel$hideArmsAndItems(LivingEntity livingEntity,
                                              CallbackInfoReturnable<Boolean> cir) {
        if (livingEntity != Minecraft.getInstance().player) return;
        if (cgccfpmodel$shouldForceYield()) {
            cir.setReturnValue(true);
        }
    }

    /**
     * @return CGC 是否应在当前帧接管第一人称手部渲染
     */
    private static boolean cgccfpmodel$shouldForceYield() {
        if (!FirstPersonCompat.enableFirstPersonRenderCompat()) return false;

        var itemLocation = FirstPersonCompat.getFirstPersonAnimatedItemLocation();
        if (itemLocation == null) return false;

        return !FirstPersonCompat.shouldRenderVanillaHand(itemLocation);
    }
}
