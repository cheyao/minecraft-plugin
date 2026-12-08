package com.cyao.flatminecraft.platform.fabric;

//? fabric {

import com.cyao.flatminecraft.FlatMinecraft;
import com.cyao.flatminecraft.network.PaperWorldPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class FabricClientEntrypoint implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		FlatMinecraft.onInitializeClient();

		//? if >=1.20.5 {
		ClientPlayNetworking.registerGlobalReceiver(PaperWorldPayload.TYPE, (payload, context) -> FlatMinecraft.onClientPayload(payload.active()));
		//?} else {
		/*ClientPlayNetworking.registerGlobalReceiver(PaperWorldPayload.ID, (client, handler, buf, responseSender) -> {
			boolean active = PaperWorldPayload.read(buf).active();
			client.execute(() -> FlatMinecraft.onClientPayload(active));
		});
		*///?}
		ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> FlatMinecraft.onClientDisconnect());
	}
}
//?}
