package com.cyao.flatminecraft.platform.forge;

//? forge {

/*import com.cyao.flatminecraft.network.PaperWorldPayload;
import com.cyao.flatminecraft.platform.Platform;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.network.PacketDistributor;

public class ForgePlatform implements Platform {

	@Override
	public boolean isModLoaded(String modId) {
		return ModList.get().isLoaded(modId);
	}

	@Override
	public ModLoader loader() {
		return ModLoader.FORGE;
	}

	@Override
	public String mcVersion() {
		return FMLLoader.versionInfo().mcVersion();
	}

	@Override
	public boolean isDevelopmentEnvironment() {
		return !FMLLoader.isProduction();
	}

	@Override
	public void sendToPlayer(ServerPlayer player, PaperWorldPayload payload) {
		if (ForgeEntrypoint.CHANNEL.isRemotePresent(player.connection.connection)) {
			ForgeEntrypoint.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), payload);
		}
	}
}
*///?}
