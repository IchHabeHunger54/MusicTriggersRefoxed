package ihh54.musictriggersrefoxed;

import ihh54.musictriggersrefoxed.condition.AndTriggerCondition;
import ihh54.musictriggersrefoxed.condition.BiomeTriggerCondition;
import ihh54.musictriggersrefoxed.condition.DaytimeTriggerCondition;
import ihh54.musictriggersrefoxed.condition.DimensionTriggerCondition;
import ihh54.musictriggersrefoxed.condition.HeightTriggerCondition;
import ihh54.musictriggersrefoxed.condition.MainMenuTriggerCondition;
import ihh54.musictriggersrefoxed.condition.NotTriggerCondition;
import ihh54.musictriggersrefoxed.condition.OrTriggerCondition;
import ihh54.musictriggersrefoxed.condition.UnderwaterTriggerCondition;
import ihh54.musictriggersrefoxed.condition.WeatherTriggerCondition;
import ihh54.musictriggersrefoxed.condition.WinScreenTriggerCondition;
import ihh54.musictriggersrefoxed.condition.TriggerConditionRegistry;
import ihh54.musictriggersrefoxed.data.MtrLanguageProvider;
import ihh54.musictriggersrefoxed.data.MtrMusicTriggerResourcePackProvider;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.event.AddClientReloadListenersEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.InitializeClientRegistriesEvent;
import net.neoforged.neoforge.client.event.sound.PlaySoundEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(value = MusicTriggersRefoxed.MOD_ID, dist = Dist.CLIENT)
public final class MusicTriggersRefoxed {
    public static final String MOD_ID = "musictriggersrefoxed";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public MusicTriggersRefoxed(IEventBus bus, ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        container.registerConfig(ModConfig.Type.CLIENT, MtrConfig.SPEC);
        bus.addListener(AddClientReloadListenersEvent.class, this::addClientReloadListeners);
        bus.addListener(GatherDataEvent.Client.class, this::gatherDataClient);
        bus.addListener(InitializeClientRegistriesEvent.class, this::initializeClientRegistries);
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, this::tick);
        NeoForge.EVENT_BUS.addListener(PlaySoundEvent.class, this::playSound);
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    private void addClientReloadListeners(AddClientReloadListenersEvent event) {
        event.addListener(MusicTriggerManager.ID, MusicTriggerManager.INSTANCE);
    }

    private void gatherDataClient(GatherDataEvent.Client event) {
        event.addProvider(new MtrLanguageProvider(event.getGenerator().getPackOutput()));
        new MtrMusicTriggerResourcePackProvider(event);
    }

    private void initializeClientRegistries(InitializeClientRegistriesEvent event) {
        TriggerConditionRegistry.register(AndTriggerCondition.ID, AndTriggerCondition.CODEC);
        TriggerConditionRegistry.register(BiomeTriggerCondition.ID, BiomeTriggerCondition.CODEC);
        TriggerConditionRegistry.register(DaytimeTriggerCondition.ID, DaytimeTriggerCondition.CODEC);
        TriggerConditionRegistry.register(DimensionTriggerCondition.ID, DimensionTriggerCondition.CODEC);
        TriggerConditionRegistry.register(HeightTriggerCondition.ID, HeightTriggerCondition.CODEC);
        TriggerConditionRegistry.register(MainMenuTriggerCondition.ID, MainMenuTriggerCondition.CODEC);
        TriggerConditionRegistry.register(NotTriggerCondition.ID, NotTriggerCondition.CODEC);
        TriggerConditionRegistry.register(OrTriggerCondition.ID, OrTriggerCondition.CODEC);
        TriggerConditionRegistry.register(UnderwaterTriggerCondition.ID, UnderwaterTriggerCondition.CODEC);
        TriggerConditionRegistry.register(WeatherTriggerCondition.ID, WeatherTriggerCondition.CODEC);
        TriggerConditionRegistry.register(WinScreenTriggerCondition.ID, WinScreenTriggerCondition.CODEC);
    }

    private void tick(ClientTickEvent.Post event) {
        MtrMusicManager.INSTANCE.tick();
    }

    private void playSound(PlaySoundEvent event) {
        MtrMusicManager.INSTANCE.onPlaySound(event);
    }
}
