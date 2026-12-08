package com.cyao.flatminecraft.platform.fabric;

//? fabric {

import com.cyao.flatminecraft.platform.Platform;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import com.cyao.flatminecraft.network.PaperWorldPayload;
import net.minecraft.server.level.ServerPlayer;

public class FabricPlatform implements Platform {

	@Override
	public boolean isModLoaded(String modId) {
		return FabricLoader.getInstance().isModLoaded(modId);
	}

	@Override
	public ModLoader loader() {
		return ModLoader.FABRIC;
	}

	@Override
	public String mcVersion() {
		return FabricLoader.getInstance().getModContainer("minecraft").orElseThrow().getMetadata().getVersion().getFriendlyString();
	}

	@Override
	public boolean isDevelopmentEnvironment() {
		return FabricLoader.getInstance().isDevelopmentEnvironment();
	}

	@Override
	public void sendToPlayer(ServerPlayer player, PaperWorldPayload payload) {
		//? if >=1.20.5 {
		if (ServerPlayNetworking.canSend(player, PaperWorldPayload.TYPE)) {
			ServerPlayNetworking.send(player, payload);
		}
		//?} else {
		/*if (ServerPlayNetworking.canSend(player, PaperWorldPayload.ID)) {
			net.minecraft.network.FriendlyByteBuf buf = net.fabricmc.fabric.api.networking.v1.PacketByteBufs.create();
			payload.write(buf);
			ServerPlayNetworking.send(player, PaperWorldPayload.ID, buf);
		}
		*///?}
	}
}
//?}
