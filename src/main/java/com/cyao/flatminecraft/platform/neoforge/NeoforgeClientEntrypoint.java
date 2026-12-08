package com.cyao.flatminecraft.platform.neoforge;

//? neoforge {

/*import com.cyao.flatminecraft.FlatMinecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = FlatMinecraft.MOD_ID, dist = Dist.CLIENT)
public class NeoforgeClientEntrypoint {

	public NeoforgeClientEntrypoint() {
		FlatMinecraft.onInitializeClient();

		NeoForge.EVENT_BUS.addListener(ClientPlayerNetworkEvent.LoggingOut.class, event -> FlatMinecraft.onClientDisconnect());
	}
}
*///?}
