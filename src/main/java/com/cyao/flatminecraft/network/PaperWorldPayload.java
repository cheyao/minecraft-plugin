package com.cyao.flatminecraft.network;

//? if >=1.20.5 {
import com.cyao.flatminecraft.FlatMinecraft;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

/**
 * Sent to a client whenever it enters a level, telling it whether that level is a paper world.
 */
public record PaperWorldPayload(boolean active) implements CustomPacketPayload {
	public static final Type<PaperWorldPayload> TYPE = new Type<>(FlatMinecraft.id("paper_world"));
	public static final StreamCodec<ByteBuf, PaperWorldPayload> CODEC =
			StreamCodec.composite(ByteBufCodecs.BOOL, PaperWorldPayload::active, PaperWorldPayload::new);

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
//?} else {
/*import com.cyao.flatminecraft.FlatMinecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

// Sent to a client whenever it enters a level, telling it whether that level is a paper world.
public record PaperWorldPayload(boolean active) {
	public static final ResourceLocation ID = FlatMinecraft.id("paper_world");

	public static PaperWorldPayload read(FriendlyByteBuf buf) {
		return new PaperWorldPayload(buf.readBoolean());
	}

	public void write(FriendlyByteBuf buf) {
		buf.writeBoolean(this.active);
	}
}
*///?}
