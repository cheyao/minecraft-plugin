package com.cyao.flatminecraft;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;

//? if >=26.4 {
/*import net.minecraft.advancements.predicates.MinMaxBounds;
import net.minecraft.commands.arguments.IntegerArgument;
*///?} else if >=26 {
/*import com.mojang.brigadier.arguments.IntegerArgumentType;
*///?}
//? if >=26 {
/*import com.mojang.serialization.Codec;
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
		//? if >=26.4 {
		/^var argument = new IntegerArgument(MinMaxBounds.Bounds.between(MIN, MAX));
		^///?} else {
		/^var argument = IntegerArgumentType.integer(MIN, MAX);
		^///?}
		rule = new GameRule<>(GameRuleCategory.PLAYER, GameRuleType.INT, argument,
				GameRuleTypeVisitor::visitInteger, Codec.intRange(MIN, MAX), value -> value, DEFAULT, FeatureFlagSet.of());
		return rule;
	}

	public static int get(ServerLevel level) {
		return clamp(level.getGameRules().get(rule), MIN, MAX);
	}

	/^* Changes the game rule. Server thread only. ^/
	public static void set(MinecraftServer server, int width) {
		server.getGameRules().set(rule, clamp(width, MIN, MAX), server);
	}
	*///?} else {
	private static GameRules.Key<GameRules.IntegerValue> key;

	public static void register() {
		key = GameRulesAccessor.flat_minecraft$register(FlatMinecraft.MOD_ID + ":" + PATH, GameRules.Category.PLAYER,
				IntegerValueAccessor.flat_minecraft$create(DEFAULT, (server, value) -> FlatMinecraft.onPlayableWidthChanged(server)));
	}

	public static int get(ServerLevel level) {
		return clamp(level.getGameRules().getInt(key), MIN, MAX);
	}

	/** Changes the game rule. Server thread only. */
	public static void set(MinecraftServer server, int width) {
		server.getGameRules().getRule(key).set(clamp(width, MIN, MAX), server);
	}
	//?}

	private static int clamp(int value, int min, int max) {
		return Math.max(min, Math.min(max, value));
	}

	private PlayableWidth() {
	}
}
