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
		ClientPlayNetworking.registerGlobalReceiver(PaperWorldPayload.TYPE, (payload, context) -> FlatMinecraft.onClientPayload(payload));
		//?} else {
		/*ClientPlayNetworking.registerGlobalReceiver(PaperWorldPayload.ID, (client, handler, buf, responseSender) -> {
			PaperWorldPayload payload = PaperWorldPayload.read(buf);
			client.execute(() -> FlatMinecraft.onClientPayload(payload));
		});
		*///?}
		ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> FlatMinecraft.onClientDisconnect());
	}
}
//?}
