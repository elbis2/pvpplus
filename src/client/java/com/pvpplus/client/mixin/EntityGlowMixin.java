package com.pvpplus.client.mixin;

import com.pvpplus.client.ShieldTracker;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.world.entity.Entity;

/** Kalkan tutan varliklari yesil, kirilmis kalkanlilari kirmizi parlatir. */
@Mixin(Entity.class)
public abstract class EntityGlowMixin {
	@Inject(method = "isCurrentlyGlowing", at = @At("HEAD"), cancellable = true, require = 0)
	private void pvpplus$glow(CallbackInfoReturnable<Boolean> cir) {
		if (ShieldTracker.get((Entity) (Object) this) != ShieldTracker.State.NONE) {
			cir.setReturnValue(true);
		}
	}

	@Inject(method = "getTeamColor", at = @At("HEAD"), cancellable = true, require = 0)
	private void pvpplus$color(CallbackInfoReturnable<Integer> cir) {
		ShieldTracker.State s = ShieldTracker.get((Entity) (Object) this);
		if (s == ShieldTracker.State.ACTIVE) cir.setReturnValue(ShieldTracker.GREEN);
		else if (s == ShieldTracker.State.DISABLED) cir.setReturnValue(ShieldTracker.RED);
	}
}
