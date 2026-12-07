package com.pvpplus.client.mixin;

import com.pvpplus.client.ShieldTracker;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.world.entity.LivingEntity;

/** Entity event 30 = kalkan baltayla kirildi. */
@Mixin(LivingEntity.class)
public abstract class LivingEntityEventMixin {
	@Inject(method = "handleEntityEvent", at = @At("HEAD"), require = 0)
	private void pvpplus$shieldBreak(byte event, CallbackInfo ci) {
		if (event == 30) {
			ShieldTracker.markDisabled((LivingEntity) (Object) this);
		}
	}
}
