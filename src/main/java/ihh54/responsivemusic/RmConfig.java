package ihh54.responsivemusic;

import ihh54.responsivemusic.api.ResponsiveMusic;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.ModConfigSpec;

public final class RmConfig {
    public static final ModConfigSpec.BooleanValue PLAY_CONTINUOUSLY;
    public static final ModConfigSpec.BooleanValue IGNORE_EMPTY_MUSIC;
    public static final ModConfigSpec.BooleanValue EXTRA_LOGGING;
    private static final ModConfigSpec SPEC;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        PLAY_CONTINUOUSLY = builder
            .comment("Whether music will always be played, ignoring vanilla's timing. If false, will play music only when vanilla would also play music.")
            .translation("config." + ResponsiveMusic.MOD_ID + ".play_continuously")
            .define("play_continuously", false);
        IGNORE_EMPTY_MUSIC = builder
            .comment("Whether music will always be played, even if vanilla explicitly disables it (e.g. in Pale Forests).")
            .translation("config." + ResponsiveMusic.MOD_ID + ".ignore_empty_music")
            .define("ignore_empty_music", false);
        EXTRA_LOGGING = builder
            .comment("Whether additional information will be logged. Set this to true if you are developing a music pack.")
            .translation("config." + ResponsiveMusic.MOD_ID + ".extra_logging")
            .define("extra_logging", false);
        SPEC = builder.build();
    }

    public static void init(ModContainer container) {
        container.registerConfig(ModConfig.Type.CLIENT, RmConfig.SPEC);
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }
}
