package ihh54.responsivemusic.api.conditions;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import ihh54.responsivemusic.api.ResponsiveMusic;
import ihh54.responsivemusic.api.TriggerCondition;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;

import java.util.Optional;

public record HeightTriggerCondition(Optional<Double> min, Optional<Double> max) implements TriggerCondition {
    public static final Identifier ID = ResponsiveMusic.id("height");
    public static final MapCodec<HeightTriggerCondition> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
        Codec.DOUBLE.optionalFieldOf("min").forGetter(HeightTriggerCondition::min),
        Codec.DOUBLE.optionalFieldOf("max").forGetter(HeightTriggerCondition::max)
    ).apply(inst, HeightTriggerCondition::new));

    public HeightTriggerCondition(double min, double max) {
        this(Optional.of(min), Optional.of(max));
    }

    @Override
    public Identifier id() {
        return ID;
    }

    @Override
    public boolean test() {
        Player player = Minecraft.getInstance().player;
        if (player == null) return false;
        double height = player.position().y();
        return min.map(e -> height >= e).orElse(true)
            && max.map(e -> height <= e).orElse(true);
    }
}
