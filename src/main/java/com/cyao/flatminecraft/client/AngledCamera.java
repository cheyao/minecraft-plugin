package com.cyao.flatminecraft.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;

/**
 * The yaw of the {@link CameraMode#ANGLED} camera. It is angled towards the side the player faces, so more of what's
 * ahead is visible, and swings smoothly to the mirrored angle when the player turns around.
 */
public final class AngledCamera {
	/** How fast the camera swings: the remaining angle shrinks by e^-SPEED each second. */
	private static final float SPEED = 6.0f;

	private static float yaw = CameraMode.ANGLED.yaw;
	private static long lastNanos = -1;

	private AngledCamera() {
	}

	/** Called once per frame by the camera. */
	public static float yaw() {
		long now = System.nanoTime();
		float seconds = lastNanos < 0 ? 0.0f : Math.min((now - lastNanos) / 1.0e9f, 1.0f);
		lastNanos = now;

		LocalPlayer player = Minecraft.getInstance().player;
		if (player != null) {
			// Yaw 90 faces -X, which is the right side of the screen: angle the camera to the right (positive yaw)
			float facingX = -Mth.sin(player.getYRot() * Mth.DEG_TO_RAD);
			if (Math.abs(facingX) > 0.01f) {
				float target = facingX < 0 ? CameraMode.ANGLED.yaw : -CameraMode.ANGLED.yaw;
				yaw += (target - yaw) * (1.0f - (float) Math.exp(-SPEED * seconds));
			}
		}
		return yaw;
	}
}
