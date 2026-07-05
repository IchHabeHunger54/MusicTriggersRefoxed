package ihh54.responsivemusic.api.conditions;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import ihh54.responsivemusic.api.ResponsiveMusic;
import ihh54.responsivemusic.api.TriggerCondition;
import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.neoforged.neoforge.common.extensions.IHolderExtension;
import org.jspecify.annotations.Nullable;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/// Trigger condition that checks the current biome.
public final class BiomeTriggerCondition implements TriggerCondition {
    private static final Codec<String> ID_OR_TAG_CODEC = Codec.STRING.validate(s -> {
        try {
            Identifier.parse(s.startsWith("#") ? s.substring(1) : s);
            return DataResult.success(s);
        } catch (IdentifierException e) {
            return DataResult.error(() -> "String " + s + " is not a valid identifier or tag name");
        }
    });
    public static final Identifier ID = ResponsiveMusic.id("biome");
    public static final MapCodec<BiomeTriggerCondition> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
        Codec.withAlternative(ID_OR_TAG_CODEC.listOf(), ID_OR_TAG_CODEC, List::of).fieldOf("biomes").forGetter(BiomeTriggerCondition::biomes)
    ).apply(inst, BiomeTriggerCondition::new));
    private final List<String> biomes;
    private final Set<ResourceKey<Biome>> cachedBiomes = new HashSet<>();
    @Nullable
    private Integer registryHash = null;

    /// @param biomes A list of strings, representing either biome tags (if prefixed with `#`) or biome names (if not prefixed with `#`).
    /// This is evaluated and cached at first execution time, due to biomes loading after trigger conditions.
    /// If a value does not evaluate to a value for whatever reason, a warning is logged and it is ignored.
    public BiomeTriggerCondition(List<String> biomes) {
        this.biomes = biomes;
    }

    @Override
    public Identifier id() {
        return ID;
    }

    @Override
    public boolean test() {
        Minecraft mc = Minecraft.getInstance();
        Level level = mc.level;
        if (level == null) return false;
        updateCache(level);
        Player player = mc.player;
        return player != null && cachedBiomes.contains(level.getBiome(player.blockPosition()).getKey());
    }

    public List<String> biomes() {
        return biomes;
    }

    private void updateCache(Level level) {
        int hash = level.registryAccess().hashCode();
        if (registryHash != null && registryHash == hash) return;
        registryHash = hash;
        cachedBiomes.clear();
        for (String s : biomes) {
            if (s.startsWith("#")) {
                level.registryAccess()
                    .get(TagKey.create(Registries.BIOME, Identifier.parse(s.substring(1))))
                    .ifPresentOrElse(
                        e -> e.stream().map(IHolderExtension::getKey).filter(Objects::nonNull).forEach(cachedBiomes::add),
                        () -> ResponsiveMusic.LOGGER.warn("Failed to parse biome tag from string {}", s));
            } else {
                level.registryAccess()
                    .get(ResourceKey.create(Registries.BIOME, Identifier.parse(s)))
                    .map(IHolderExtension::getKey)
                    .ifPresentOrElse(
                        cachedBiomes::add,
                        () -> ResponsiveMusic.LOGGER.warn("Failed to parse biome from string {}", s));
            }
        }
    }

    @Override
    public boolean equals(@Nullable Object o) {
        if (o == this) return true;
        if (o == null || o.getClass() != this.getClass()) return false;
        BiomeTriggerCondition that = (BiomeTriggerCondition) o;
        return Objects.equals(this.biomes, that.biomes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(biomes);
    }
}
