package com.cyao.flatminecraft.client;

import com.cyao.flatminecraft.FlatMinecraft;
import com.cyao.flatminecraft.PaperWorld;
import com.cyao.flatminecraft.PlayableWidth;
import com.mojang.serialization.Codec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
//? if >=26
/*import net.minecraft.server.permissions.Permissions;*/

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

/** Client settings, stored in config/flat_minecraft.properties. Shown in Options > Video Settings. */
public final class ClientConfig {
	private static final String CAMERA_MODE_KEY = "camera_mode";

	private static volatile CameraMode cameraMode = CameraMode.SIDE;
	private static boolean loaded;
	private static OptionInstance<CameraMode> cameraModeOption;

	private ClientConfig() {
	}

	public static CameraMode cameraMode() {
		load();
		return cameraMode;
	}

	/** The "2D Camera" button of the video settings. */
	public static OptionInstance<CameraMode> cameraModeOption() {
		load();
		if (cameraModeOption == null) {
			cameraModeOption = new OptionInstance<>(
				"options.flat_minecraft.camera",
				mode -> Tooltip.create(Component.translatable(mode.translationKey() + ".tooltip")),
				(caption, mode) -> Options.genericValueLabel(caption, Component.translatable(mode.translationKey())),
				new OptionInstance.Enum<>(Arrays.asList(CameraMode.values()), Codec.STRING.xmap(CameraMode::byId, mode -> mode.id)),
				cameraMode,
				mode -> {
					cameraMode = mode;
					save();
				}
			);
		}
		return cameraModeOption;
	}

	/**
	 * The playable width of the current world. It's a game rule of the world rather than a client setting, so it's only
	 * offered in a 2D world the player can change game rules in: singleplayer, or as an operator.
	 */
	public static boolean canChangePlayableWidth() {
		Minecraft minecraft = Minecraft.getInstance();
		if (minecraft.player == null || !PaperWorld.isClientActive()) {
			return false;
		}
		//? if >=26 {
		/*return minecraft.hasSingleplayerServer() || minecraft.player.permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER);
		*///?} else {
		return minecraft.hasSingleplayerServer() || minecraft.player.hasPermissions(2);
		//?}
	}

	/** Created each time, so it shows the world's current value. */
	public static OptionInstance<Integer> playableWidthOption() {
		return new OptionInstance<>(
			"options.flat_minecraft.playable_width",
			width -> Tooltip.create(Component.translatable("options.flat_minecraft.playable_width.tooltip")),
			(caption, width) -> Options.genericValueLabel(caption, Component.translatable("options.flat_minecraft.playable_width." + width)),
			new OptionInstance.Enum<>(List.of(1, 2, 3), Codec.intRange(PlayableWidth.MIN, PlayableWidth.MAX)),
			PaperWorld.getClientPlayableWidth(),
			ClientConfig::setPlayableWidth
		);
	}

	private static void setPlayableWidth(int width) {
		Minecraft minecraft = Minecraft.getInstance();
		MinecraftServer server = minecraft.getSingleplayerServer();
		if (server != null) {
			// Works without cheats enabled
			server.execute(() -> PlayableWidth.set(server, width));
		} else if (minecraft.getConnection() != null) {
			minecraft.getConnection().sendCommand("gamerule " + FlatMinecraft.MOD_ID + ":" + PlayableWidth.PATH + " " + width);
		}
	}

	private static Path file() {
		return Minecraft.getInstance().gameDirectory.toPath().resolve("config").resolve(FlatMinecraft.MOD_ID + ".properties");
	}

	private static synchronized void load() {
		if (loaded) {
			return;
		}
		loaded = true;
		Path file = file();
		if (!Files.exists(file)) {
			return;
		}
		Properties properties = new Properties();
		try (Reader reader = Files.newBufferedReader(file)) {
			properties.load(reader);
			cameraMode = CameraMode.byId(properties.getProperty(CAMERA_MODE_KEY, CameraMode.SIDE.id));
		} catch (IOException | IllegalArgumentException e) {
			FlatMinecraft.LOGGER.warn("Could not read {}, using the default settings", file, e);
		}
	}

	private static synchronized void save() {
		Path file = file();
		Properties properties = new Properties();
		properties.setProperty(CAMERA_MODE_KEY, cameraMode.id);
		try {
			Files.createDirectories(file.getParent());
			try (Writer writer = Files.newBufferedWriter(file)) {
				properties.store(writer, FlatMinecraft.MOD_FRIENDLY_NAME + " client settings. camera_mode: side, angled, third_person or free");
			}
		} catch (IOException e) {
			FlatMinecraft.LOGGER.warn("Could not save {}", file, e);
		}
	}
}
