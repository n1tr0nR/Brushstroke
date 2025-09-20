package dev.nitron.brushstroke.content.data_components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;

import java.util.List;

public record FarmFoodComponent(int rarity) {
    public static final Codec<FarmFoodComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("rarity").forGetter(FarmFoodComponent::rarity)
    ).apply(instance, FarmFoodComponent::new));
}

