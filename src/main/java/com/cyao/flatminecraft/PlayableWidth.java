package com.cyao.flatminecraft;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;

//? if >=26 {
/*import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.serialization.Codec;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import net.minecraft.world.level.gamerules.GameRuleType;
import net.minecraft.world.level.gamerules.GameRuleTypeVisitor;
*///?} else {
import com.cyao.flatminecraft.mixin.GameRulesAccessor;
import com.cyao.flatminecraft.mixin.IntegerValueAccessor;
import net.minecraft.world.level.GameRules;
//?}

/**
 * The {@code flat_minecraft:playable_width} game rule: how many rows of the strip entities can walk in, 1 to 3,
 * counted from the front row (the one nearest the camera).
 */
public final class PlayableWidth {
	public static final int MIN = 1;
	public static final int MAX = 3;
	public static final int DEFAULT = 2;
	public static final String PATH = "playable_width";

	//? if >=26 {
	/*public static GameRule<Integer> rule;

	/^* Registered by the loader entrypoints, into the game rule registry. ^/
	public static GameRule<Integer> createRule() {
		rule = new GameRule<>(GameRuleCategory.PLAYER, GameRuleType.INT, IntegerArgumentType.integer(MIN, MAX),
				GameRuleTypeVisitor::visitInteger, Codec.intRange(MIN, MAX), value -> value, DEFAULT, FeatureFlagSet.of());
		return rule;
	}

	public static int get(ServerLevel level) {
		return Mth.clamp(level.getGameRules().get(rule), MIN, MAX);
	}

	/^* Changes the game rule. Server thread only. ^/
	public static void set(MinecraftServer server, int width) {
		server.getGameRules().set(rule, Mth.clamp(width, MIN, MAX), server);
	}
	*///?} else {
	private static GameRules.Key<GameRules.IntegerValue> key;

	public static void register() {
		key = GameRulesAccessor.flat_minecraft$register(FlatMinecraft.MOD_ID + ":" + PATH, GameRules.Category.PLAYER,
				IntegerValueAccessor.flat_minecraft$create(DEFAULT, (server, value) -> FlatMinecraft.onPlayableWidthChanged(server)));
	}

	public static int get(ServerLevel level) {
		return Mth.clamp(level.getGameRules().getInt(key), MIN, MAX);
	}

	/** Changes the game rule. Server thread only. */
	public static void set(MinecraftServer server, int width) {
		server.getGameRules().getRule(key).set(Mth.clamp(width, MIN, MAX), server);
	}
	//?}

	private PlayableWidth() {
	}
}
