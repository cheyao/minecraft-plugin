package com.cyao.flatminecraft.mixin;

import com.cyao.flatminecraft.PaperWorld;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Entity.class)
@MixinEnvironment(type = MixinEnvironment.Env.MAIN)
public abstract class EntityMixin {
	@Shadow
	public abstract Level level();

	// Keep every entity of a paper world inside the strip. Lower Z is towards the camera.
	@ModifyVariable(method = "setPosRaw(DDD)V", at = @At("HEAD"), ordinal = 2, argsOnly = true)
	private double clampZ(double z) {
		// Entities placed by world generation are filtered by WorldGenRegionMixin instead, using their real position
		if (!PaperWorld.isActive(this.level()) || PaperWorld.isGenerating()) {
			return z;
		}
		return Mth.clamp(z, PaperWorld.MIN_ENTITY_Z, PaperWorld.MAX_ENTITY_Z);
	}
}
