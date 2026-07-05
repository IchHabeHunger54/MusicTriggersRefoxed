package ihh54.responsivemusic.api.conditions;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import ihh54.responsivemusic.api.ResponsiveMusic;
import ihh54.responsivemusic.api.TriggerCondition;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.Locale;

/// Trigger condition that checks the current weather.
///
/// @param weather The weather to check for.
public record WeatherTriggerCondition(Weather weather) implements TriggerCondition {
    public static final Identifier ID = ResponsiveMusic.id("weather");
    public static final MapCodec<WeatherTriggerCondition> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
        Weather.CODEC.fieldOf("weather").forGetter(WeatherTriggerCondition::weather)
    ).apply(inst, WeatherTriggerCondition::new));

    @Override
    public Identifier id() {
        return ID;
    }

    @Override
    public boolean test() {
        Minecraft mc = Minecraft.getInstance();
        Level level = mc.level;
        Player player = mc.player;
        if (player == null || level == null || !level.canHaveWeather()) return false;
        if (!level.isRainingAt(player.blockPosition())) return weather == Weather.CLEAR;
        return switch (weather) {
            case THUNDER -> level.isThundering();
            case RAIN -> level.isRaining() && !level.isThundering();
            case CLEAR -> !level.isRaining();
        };
    }

    /// Represents the different weather states.
    public enum Weather implements StringRepresentable {
        CLEAR,
        RAIN,
        THUNDER;

        public static final Codec<Weather> CODEC = StringRepresentable.fromEnum(Weather::values);

        @Override
        public String getSerializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }
}
