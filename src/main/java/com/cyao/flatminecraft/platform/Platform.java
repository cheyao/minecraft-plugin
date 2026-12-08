package com.cyao.flatminecraft.platform;

import com.cyao.flatminecraft.network.PaperWorldPayload;
import net.minecraft.server.level.ServerPlayer;

public interface Platform {
	boolean isModLoaded(String modId);

	ModLoader loader();

	String mcVersion();

	boolean isDevelopmentEnvironment();

	/** Sends the payload to a player, if their client has the mod installed. */
	void sendToPlayer(ServerPlayer player, PaperWorldPayload payload);

	enum ModLoader {
		FABRIC, NEOFORGE, FORGE
	}
}
