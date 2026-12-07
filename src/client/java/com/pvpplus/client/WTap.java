package com.pvpplus.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;

/**
 * Her vurusta otomatik W-tap. SADECE tek oyunculuda calisir
 * (coklu oyunculu sunucuya baglaninca kendini kapatir).
 */
public final class WTap {
	/** W tusu kac tick birakilsin (1 tick = 0.05 sn). */
	private static final int RELEASE_TICKS = 2;
	/** Iki W-tap arasi minimum bekleme (tick). */
	private static final int COOLDOWN_TICKS = 4;

	private static int releaseLeft = 0;
	private static int cooldown = 0;
	private static boolean wasSprinting = false;

	private WTap() {}

	public static void init() {
		AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
			Minecraft mc = Minecraft.getInstance();
			if (player == mc.player
					&& entity instanceof LivingEntity
					&& mc.getSingleplayerServer() != null
					&& releaseLeft == 0
					&& cooldown == 0
					&& mc.options.keyUp.isDown()) {
				wasSprinting = mc.player.isSprinting();
				mc.options.keyUp.setDown(false);
				mc.player.setSprinting(false);
				releaseLeft = RELEASE_TICKS;
			}
			return InteractionResult.PASS;
		});
		ClientTickEvents.END_CLIENT_TICK.register(WTap::tick);
	}

	private static void tick(Minecraft mc) {
		if (cooldown > 0) cooldown--;
		if (releaseLeft <= 0) return;
		if (mc.player == null || mc.getSingleplayerServer() == null) {
			releaseLeft = 0;
			return;
		}
		releaseLeft--;
		if (releaseLeft == 0) {
			mc.options.keyUp.setDown(true);
			if (wasSprinting) mc.player.setSprinting(true);
			cooldown = COOLDOWN_TICKS;
		} else {
			mc.options.keyUp.setDown(false);
		}
	}
}
