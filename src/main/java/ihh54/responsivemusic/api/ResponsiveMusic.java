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

/// Main mod class. Contains some helpers.
@Mod(value = ResponsiveMusic.MOD_ID, dist = Dist.CLIENT)
public final class ResponsiveMusic {
    /// The mod id.
    public static final String MOD_ID = "responsivemusic";
    /// The mod's logger.
    public static final Logger LOGGER = LogUtils.getLogger();

    /// Mod constructor.
    ///
    /// @param bus       Injected [IEventBus] parameter.
    /// @param container Injected [ModContainer] parameter.
    public ResponsiveMusic(IEventBus bus, ModContainer container) {
        RmConfig.init(container);
        RmEventHandler.init(bus);
    }

    /// Shorthand for a Responsive Music [Identifier].
    ///
    /// @param path The path of the [Identifier].
    /// @return An [Identifier] with the mod's namespace and the given path.
    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
