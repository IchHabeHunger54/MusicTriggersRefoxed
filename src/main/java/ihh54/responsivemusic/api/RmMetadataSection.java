package ihh54.responsivemusic.api;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.packs.metadata.MetadataSectionType;

/// Mod metadata section for `pack.mcmeta` files.
///
/// @param playContinuously Whether music will be played continuously when the resource pack is loaded.
public record RmMetadataSection(boolean playContinuously) {
    public static final Codec<RmMetadataSection> CODEC = RecordCodecBuilder.create(inst -> inst.group(
        Codec.BOOL.fieldOf("play_continuously").forGetter(RmMetadataSection::playContinuously)
    ).apply(inst, RmMetadataSection::new));
    public static final MetadataSectionType<RmMetadataSection> TYPE = new MetadataSectionType<>(ResponsiveMusic.id("metadata").toString(), CODEC);
}
