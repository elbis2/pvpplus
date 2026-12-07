package com.pvpplus.client;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** Crosshair'in altinda kendi kalkaninin durumunu gosteren cubuk. */
public final class ShieldHud {
	private ShieldHud() {}

	public static void init() {
		HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("pvpplus", "shield_status"), ShieldHud::render);
	}

	private static ItemStack findShield(LocalPlayer p) {
		ItemStack off = p.getOffhandItem();
		if (off.is(Items.SHIELD)) return off;
		ItemStack main = p.getMainHandItem();
		if (main.is(Items.SHIELD)) return main;
		return ItemStack.EMPTY;
	}

	private static void render(GuiGraphics g, DeltaTracker tracker) {
		Minecraft mc = Minecraft.getInstance();
		LocalPlayer p = mc.player;
		if (p == null || mc.options.hideGui) return;
		ItemStack shield = findShield(p);
		if (shield.isEmpty()) return;

		int cx = g.guiWidth() / 2;
		int y = g.guiHeight() / 2 + 34;
		int bw = 70;

		float fill;
		int color;
		String label;
		if (p.getCooldowns().isOnCooldown(shield)) {
			fill = p.getCooldowns().getCooldownPercent(shield, 0.0F);
			color = 0xFF000000 | ShieldTracker.RED;
			label = String.format("KALKAN KIRIK %.1fs", fill * 5.0F);
		} else if (p.isBlocking()) {
			fill = 1.0F;
			color = 0xFF000000 | ShieldTracker.GREEN;
			label = "KALKAN AKTIF";
		} else {
			fill = 1.0F;
			color = 0xFF2E9E4F;
			label = "KALKAN HAZIR";
		}

		g.fill(cx - bw / 2 - 1, y - 1, cx + bw / 2 + 1, y + 5, 0xAA000000);
		g.fill(cx - bw / 2, y, cx - bw / 2 + (int) (bw * fill), y + 4, color);
		g.drawString(mc.font, label, cx - mc.font.width(label) / 2, y + 8, color);
	}
}
