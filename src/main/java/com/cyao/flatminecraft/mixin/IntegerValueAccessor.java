package com.cyao.flatminecraft.mixin;
//? if <26 {

import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.function.BiConsumer;

@Mixin(GameRules.IntegerValue.class)
@MixinEnvironment(type = MixinEnvironment.Env.MAIN)
public interface IntegerValueAccessor {
	@Invoker("create")
	static GameRules.Type<GameRules.IntegerValue> flat_minecraft$create(int defaultValue, BiConsumer<MinecraftServer, GameRules.IntegerValue> changeListener) {
		throw new AssertionError();
	}
}
//?}
