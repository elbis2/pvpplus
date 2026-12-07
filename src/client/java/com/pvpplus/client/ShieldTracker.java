package com.pvpplus.client;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

/** Kalkan durumunu takip eder: aktif (yesil) veya baltayla kirilmis (kirmizi). */
public final class ShieldTracker {
	public enum State { NONE, ACTIVE, DISABLED }

	public static final int GREEN = 0x55FF55;
	public static final int RED = 0xFF3333;
	/** Baltayla kirilan kalkan 5 saniye (100 tick) kullanilamaz. */
	private static final long DISABLE_MS = 5000;

	private static final Map<Integer, Long> DISABLED_UNTIL = new ConcurrentHashMap<>();

	private ShieldTracker() {}

	public static void markDisabled(LivingEntity entity) {
		DISABLED_UNTIL.put(entity.getId(), System.currentTimeMillis() + DISABLE_MS);
	}

	public static State get(Entity entity) {
		if (!(entity instanceof LivingEntity living)) return State.NONE;
		Long until = DISABLED_UNTIL.get(living.getId());
		if (until != null) {
			if (until > System.currentTimeMillis()) return State.DISABLED;
			DISABLED_UNTIL.remove(living.getId());
		}
		return living.isBlocking() ? State.ACTIVE : State.NONE;
	}
}
