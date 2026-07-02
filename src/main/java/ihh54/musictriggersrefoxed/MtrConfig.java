package ihh54.musictriggersrefoxed;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class MtrConfig {
    public static final ModConfigSpec.BooleanValue PLAY_CONTINUOUSLY;
    public static final ModConfigSpec.BooleanValue IGNORE_EMPTY_MUSIC;
    public static final ModConfigSpec.BooleanValue EXTRA_LOGGING;
    static final ModConfigSpec SPEC;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        PLAY_CONTINUOUSLY = builder
            .comment("Whether music will always be played, ignoring vanilla's timing. If false, will play music only when vanilla would also play music.")
            .translation("config." + MusicTriggersRefoxed.MOD_ID + ".play_continuously")
            .define("play_continuously", true);
        IGNORE_EMPTY_MUSIC = builder
            .comment("Whether music will always be played, even if vanilla explicitly disables it (e.g. in Pale Forests).")
            .translation("config." + MusicTriggersRefoxed.MOD_ID + ".ignore_empty_music")
            .define("ignore_empty_music", false);
        EXTRA_LOGGING = builder
            .comment("Whether additional information will be logged. Set this to true if you are developing a music pack.")
            .translation("config." + MusicTriggersRefoxed.MOD_ID + ".extra_logging")
            .define("extra_logging", false);
        SPEC = builder.build();
    }
}
