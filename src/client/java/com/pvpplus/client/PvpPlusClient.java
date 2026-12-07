package com.pvpplus.client;

import net.fabricmc.api.ClientModInitializer;

public class PvpPlusClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		WTap.init();
		ShieldHud.init();
	}
}
