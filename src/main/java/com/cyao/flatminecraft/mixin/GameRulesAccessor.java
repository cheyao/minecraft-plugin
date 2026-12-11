package com.cyao.flatminecraft.mixin;
//? if <26 {

import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.world.level.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(GameRules.class)
@MixinEnvironment(type = MixinEnvironment.Env.MAIN)
public interface GameRulesAccessor {
	@Invoker("register")
	static <T extends GameRules.Value<T>> GameRules.Key<T> flat_minecraft$register(String name, GameRules.Category category, GameRules.Type<T> type) {
		throw new AssertionError();
	}
}
//?}
