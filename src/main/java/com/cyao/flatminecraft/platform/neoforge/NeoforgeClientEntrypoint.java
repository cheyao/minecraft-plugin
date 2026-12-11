package com.cyao.flatminecraft.platform.neoforge;

//? neoforge {

/*import com.cyao.flatminecraft.FlatMinecraft;
import com.cyao.flatminecraft.client.SettingsScreen;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = FlatMinecraft.MOD_ID, dist = Dist.CLIENT)
public class NeoforgeClientEntrypoint {

	public NeoforgeClientEntrypoint(ModContainer container) {
		FlatMinecraft.onInitializeClient();

		// The "Config" button on the mod's entry in the Mods screen
		container.registerExtensionPoint(IConfigScreenFactory.class, (IConfigScreenFactory) (mod, parent) -> new SettingsScreen(parent));

		NeoForge.EVENT_BUS.addListener(ClientPlayerNetworkEvent.LoggingOut.class, event -> FlatMinecraft.onClientDisconnect());
	}
}
*///?}
