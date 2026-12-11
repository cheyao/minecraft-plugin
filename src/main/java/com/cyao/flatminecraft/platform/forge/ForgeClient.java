package com.cyao.flatminecraft.platform.forge;

//? forge {

/*import com.cyao.flatminecraft.FlatMinecraft;
import com.cyao.flatminecraft.client.SettingsScreen;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.EventPriority;

// Client-only: only loaded when running on a physical client
public final class ForgeClient {
	private ForgeClient() {
	}

	public static void init() {
		FlatMinecraft.onInitializeClient();

		// The "Config" button on the mod's entry in the Mods screen
		ModLoadingContext.get().registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class,
				() -> new ConfigScreenHandler.ConfigScreenFactory((minecraft, parent) -> new SettingsScreen(parent)));

		MinecraftForge.EVENT_BUS.addListener(EventPriority.NORMAL, false, ClientPlayerNetworkEvent.LoggingOut.class, event -> FlatMinecraft.onClientDisconnect());
	}
}
*///?}
