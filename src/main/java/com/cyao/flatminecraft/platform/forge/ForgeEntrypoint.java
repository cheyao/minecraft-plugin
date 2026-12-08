package com.cyao.flatminecraft.platform.forge;

//? forge {

/*import com.cyao.flatminecraft.FlatMinecraft;
import com.cyao.flatminecraft.network.PaperWorldPayload;
import com.cyao.flatminecraft.world.PaperWorldGenerator;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.registries.RegisterEvent;

import java.util.Optional;
import java.util.function.Supplier;

@Mod(FlatMinecraft.MOD_ID)
public class ForgeEntrypoint {
	private static final String PROTOCOL_VERSION = "1";
	// Optional on both sides, so clients and servers without the mod can still connect
	public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
			PaperWorldPayload.ID,
			() -> PROTOCOL_VERSION,
			NetworkRegistry.acceptMissingOr(PROTOCOL_VERSION),
			NetworkRegistry.acceptMissingOr(PROTOCOL_VERSION)
	);

	public ForgeEntrypoint() {
		FlatMinecraft.onInitialize();

		IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
		modEventBus.addListener(EventPriority.NORMAL, false, RegisterEvent.class, ForgeEntrypoint::onRegister);

		CHANNEL.registerMessage(0, PaperWorldPayload.class, PaperWorldPayload::write, PaperWorldPayload::read,
				ForgeEntrypoint::handlePayload, Optional.of(NetworkDirection.PLAY_TO_CLIENT));

		MinecraftForge.EVENT_BUS.addListener(EventPriority.NORMAL, false, ServerStartedEvent.class, event -> FlatMinecraft.onServerStarted(event.getServer()));
		MinecraftForge.EVENT_BUS.addListener(EventPriority.NORMAL, false, PlayerEvent.PlayerLoggedInEvent.class, event -> sync(event.getEntity()));
		MinecraftForge.EVENT_BUS.addListener(EventPriority.NORMAL, false, PlayerEvent.PlayerChangedDimensionEvent.class, event -> sync(event.getEntity()));
		MinecraftForge.EVENT_BUS.addListener(EventPriority.NORMAL, false, PlayerEvent.PlayerRespawnEvent.class, event -> sync(event.getEntity()));

		if (FMLEnvironment.dist == Dist.CLIENT) {
			ForgeClient.init();
		}
	}

	private static void onRegister(RegisterEvent event) {
		event.register(Registries.CHUNK_GENERATOR, helper -> helper.register(FlatMinecraft.id("paper_world"), PaperWorldGenerator.CODEC));
	}

	private static void handlePayload(PaperWorldPayload payload, Supplier<NetworkEvent.Context> context) {
		context.get().enqueueWork(() -> FlatMinecraft.onClientPayload(payload.active()));
		context.get().setPacketHandled(true);
	}

	private static void sync(Player player) {
		if (player instanceof ServerPlayer serverPlayer) {
			FlatMinecraft.onPlayerEnteredLevel(serverPlayer);
		}
	}
}
*///?}
