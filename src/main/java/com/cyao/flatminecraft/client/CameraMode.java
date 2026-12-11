package com.cyao.flatminecraft.client;

/** How the camera behaves in a 2D world. */
public enum CameraMode {
	/** Fixed, looking straight at the strip from the side. */
	SIDE("side", true, true, 0.0f, 0.0f),
	/** Looking at the strip at an angle from above, from the side the player faces (see {@link AngledCamera}). */
	ANGLED("angled", true, true, 35.0f, 40.0f),
	/** Follows the mouse, always in third person. */
	THIRD_PERSON("third_person", false, true, 0.0f, 0.0f),
	/** Vanilla: follows the mouse, F5 cycles the perspective. */
	FREE("free", false, false, 0.0f, 0.0f);

	public final String id;
	/** Whether the camera ignores the mouse and keeps {@link #yaw} and {@link #pitch}. */
	public final boolean fixed;
	public final boolean forceThirdPerson;
	public final float yaw;
	public final float pitch;

	CameraMode(String id, boolean fixed, boolean forceThirdPerson, float yaw, float pitch) {
		this.id = id;
		this.fixed = fixed;
		this.forceThirdPerson = forceThirdPerson;
		this.yaw = yaw;
		this.pitch = pitch;
	}

	public String translationKey() {
		return "options.flat_minecraft.camera." + this.id;
	}

	public static CameraMode byId(String id) {
		for (CameraMode mode : values()) {
			if (mode.id.equals(id)) {
				return mode;
			}
		}
		return SIDE;
	}
}
