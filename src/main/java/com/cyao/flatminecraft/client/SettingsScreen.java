package com.cyao.flatminecraft.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

//? if >=1.20.5 {
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
//?} else {
/*import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.OptionsList;
import net.minecraft.client.gui.screens.OptionsSubScreen;
import net.minecraft.network.chat.CommonComponents;
*///?}

/** The mod's settings, opened from the mod list (Mod Menu on Fabric, the Mods screen on NeoForge and Forge). */
public class SettingsScreen extends OptionsSubScreen {
	private static final Component TITLE = Component.translatable("options.flat_minecraft.title");

	public SettingsScreen(Screen parent) {
		super(parent, Minecraft.getInstance().options, TITLE);
	}

	//? if >=1.20.5 {
	@Override
	protected void addOptions() {
		this.list.addBig(ClientConfig.cameraModeOption());
		if (ClientConfig.canChangePlayableWidth()) {
			this.list.addBig(ClientConfig.playableWidthOption());
		}
	}
	//?} else {
	/*private OptionsList list;

	@Override
	protected void init() {
		this.list = new OptionsList(this.minecraft, this.width, this.height, 32, this.height - 32, 25);
		this.list.addBig(ClientConfig.cameraModeOption());
		if (ClientConfig.canChangePlayableWidth()) {
			this.list.addBig(ClientConfig.playableWidthOption());
		}
		this.addWidget(this.list);
		this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose())
				.bounds(this.width / 2 - 100, this.height - 27, 200, 20).build());
	}

	@Override
	public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
		this.renderBackground(graphics);
		this.list.render(graphics, mouseX, mouseY, partialTick);
		graphics.drawCenteredString(this.font, this.title, this.width / 2, 15, 0xFFFFFF);
		super.render(graphics, mouseX, mouseY, partialTick);
	}
	*///?}
}
