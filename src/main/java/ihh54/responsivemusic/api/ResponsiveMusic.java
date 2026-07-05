package ihh54.responsivemusic.api;

import com.mojang.logging.LogUtils;
import ihh54.responsivemusic.RmConfig;
import ihh54.responsivemusic.RmEventHandler;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(value = ResponsiveMusic.MOD_ID, dist = Dist.CLIENT)
public final class ResponsiveMusic {
    public static final String MOD_ID = "responsivemusic";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ResponsiveMusic(IEventBus bus, ModContainer container) {
        RmConfig.init(container);
        RmEventHandler.init(bus);
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
