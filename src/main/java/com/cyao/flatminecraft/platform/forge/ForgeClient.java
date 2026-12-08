package com.cyao.flatminecraft.platform.forge;

//? forge {

/*import com.cyao.flatminecraft.FlatMinecraft;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.EventPriority;

// Client-only: only loaded when running on a physical client
public final class ForgeClient {
	private ForgeClient() {
	}

	public static void init() {
		FlatMinecraft.onInitializeClient();

		MinecraftForge.EVENT_BUS.addListener(EventPriority.NORMAL, false, ClientPlayerNetworkEvent.LoggingOut.class, event -> FlatMinecraft.onClientDisconnect());
	}
}
*///?}
