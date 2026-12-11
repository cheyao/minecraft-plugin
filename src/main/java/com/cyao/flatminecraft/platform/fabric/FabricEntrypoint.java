package com.cyao.flatminecraft.platform.fabric;

//? fabric {

import com.cyao.flatminecraft.FlatMinecraft;
import com.cyao.flatminecraft.PlayableWidth;
//? if >=1.20.5
import com.cyao.flatminecraft.network.PaperWorldPayload;
import com.cyao.flatminecraft.world.PaperWorldGenerator;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityWorldChangeEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
//? if >=1.20.5
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
//? if <1.20.5 {
/*import com.cyao.flatminecraft.network.PaperWorldPayload;
import net.fabricmc.fabric.api.networking.v1.S2CPlayChannelEvents;
*///?}
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public class FabricEntrypoint implements ModInitializer {

	@Override
	public void onInitialize() {
		FlatMinecraft.onInitialize();

		Registry.register(BuiltInRegistries.CHUNK_GENERATOR, FlatMinecraft.id("paper_world"), PaperWorldGenerator.CODEC);
		//? if >=26
		/*Registry.register(BuiltInRegistries.GAME_RULE, FlatMinecraft.id(PlayableWidth.PATH), PlayableWidth.createRule());*/

		//? if >=1.20.5
		PayloadTypeRegistry.playS2C().register(PaperWorldPayload.TYPE, PaperWorldPayload.CODEC);
		ServerLifecycleEvents.SERVER_STARTED.register(FlatMinecraft::onServerStarted);
		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> FlatMinecraft.onPlayerEnteredLevel(handler.getPlayer()));
		ServerEntityWorldChangeEvents.AFTER_PLAYER_CHANGE_WORLD.register((player, origin, destination) -> FlatMinecraft.onPlayerEnteredLevel(player));
		ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> FlatMinecraft.onPlayerEnteredLevel(newPlayer));
		//? if <1.20.5 {
		/*// Before 1.20.5 the client may only tell which channels it can receive after joining, when JOIN has already passed.
		// Channels announced during login are registered while the connection is still being set up (and before
		// the player is in the player list); JOIN handles those.
		S2CPlayChannelEvents.REGISTER.register((handler, sender, server, channels) -> {
			if (channels.contains(PaperWorldPayload.ID) && server.getPlayerList().getPlayer(handler.getPlayer().getUUID()) == handler.getPlayer()) {
				FlatMinecraft.syncPlayer(handler.getPlayer());
			}
		});
		*///?}
	}
}
//?}
