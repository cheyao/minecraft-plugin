package com.cyao.flatminecraft.platform.neoforge;

//? neoforge {

/*import com.cyao.flatminecraft.platform.Platform;
import com.cyao.flatminecraft.network.PaperWorldPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLLoader;
import net.neoforged.neoforge.network.PacketDistributor;

public class NeoforgePlatform implements Platform {

	@Override
	public boolean isModLoaded(String modId) {
		return ModList.get().isLoaded(modId);
	}

	@Override
	public ModLoader loader() {
		return ModLoader.NEOFORGE;
	}

	//~ if >1.21.7 'FMLLoader.' -> 'FMLLoader.getCurrent().' {
	@Override
	public String mcVersion() {
		//~ if >1.21.7 'versionInfo()' -> 'getVersionInfo()'
		return FMLLoader.versionInfo().mcVersion();
	}

	@Override
	public boolean isDevelopmentEnvironment() {
		return !FMLLoader.isProduction();
	}
	//~}

	@Override
	public void sendToPlayer(ServerPlayer player, PaperWorldPayload payload) {
		if (player.connection.hasChannel(payload.type())) {
			PacketDistributor.sendToPlayer(player, payload);
		}
	}
}
*///?}
