package com.cyao.flatminecraft.platform.neoforge;

//? neoforge {

/*import com.cyao.flatminecraft.FlatMinecraft;
import com.cyao.flatminecraft.PlayableWidth;
import com.cyao.flatminecraft.network.PaperWorldPayload;
import com.cyao.flatminecraft.world.PaperWorldGenerator;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(FlatMinecraft.MOD_ID)
public class NeoforgeEntrypoint {

	public NeoforgeEntrypoint(IEventBus modEventBus) {
		FlatMinecraft.onInitialize();

		modEventBus.addListener(NeoforgeEntrypoint::onRegister);
		modEventBus.addListener(NeoforgeEntrypoint::onRegisterPayloads);
		NeoForge.EVENT_BUS.addListener(ServerStartedEvent.class, event -> FlatMinecraft.onServerStarted(event.getServer()));
		NeoForge.EVENT_BUS.addListener(PlayerEvent.PlayerLoggedInEvent.class, event -> sync(event.getEntity()));
		NeoForge.EVENT_BUS.addListener(PlayerEvent.PlayerChangedDimensionEvent.class, event -> sync(event.getEntity()));
		NeoForge.EVENT_BUS.addListener(PlayerEvent.PlayerRespawnEvent.class, event -> sync(event.getEntity()));
	}

	private static void onRegister(RegisterEvent event) {
		event.register(Registries.CHUNK_GENERATOR, FlatMinecraft.id("paper_world"), () -> PaperWorldGenerator.CODEC);
		//? if >=26
		/^event.register(Registries.GAME_RULE, FlatMinecraft.id(PlayableWidth.PATH), PlayableWidth::createRule);^/
	}

	private static void onRegisterPayloads(RegisterPayloadHandlersEvent event) {
		event.registrar("2").optional().playToClient(PaperWorldPayload.TYPE, PaperWorldPayload.CODEC,
				(payload, context) -> FlatMinecraft.onClientPayload(payload));
	}

	private static void sync(Player player) {
		if (player instanceof ServerPlayer serverPlayer) {
			FlatMinecraft.onPlayerEnteredLevel(serverPlayer);
		}
	}
}
*///?}
