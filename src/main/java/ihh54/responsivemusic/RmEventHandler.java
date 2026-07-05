package ihh54.responsivemusic;

import ihh54.responsivemusic.api.MusicTriggerManager;
import ihh54.responsivemusic.api.TriggerConditionRegistry;
import ihh54.responsivemusic.api.conditions.AndTriggerCondition;
import ihh54.responsivemusic.api.conditions.BiomeTriggerCondition;
import ihh54.responsivemusic.api.conditions.DaytimeTriggerCondition;
import ihh54.responsivemusic.api.conditions.DimensionTriggerCondition;
import ihh54.responsivemusic.api.conditions.HeightTriggerCondition;
import ihh54.responsivemusic.api.conditions.MainMenuTriggerCondition;
import ihh54.responsivemusic.api.conditions.NotTriggerCondition;
import ihh54.responsivemusic.api.conditions.OrTriggerCondition;
import ihh54.responsivemusic.api.conditions.UnderwaterTriggerCondition;
import ihh54.responsivemusic.api.conditions.WeatherTriggerCondition;
import ihh54.responsivemusic.api.conditions.WinScreenTriggerCondition;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.AddClientReloadListenersEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.InitializeClientRegistriesEvent;
import net.neoforged.neoforge.client.event.sound.PlaySoundEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public final class RmEventHandler {
    public static void init(IEventBus bus) {
        bus.addListener(AddClientReloadListenersEvent.class, RmEventHandler::addClientReloadListeners);
        bus.addListener(GatherDataEvent.Client.class, RmEventHandler::gatherDataClient);
        bus.addListener(InitializeClientRegistriesEvent.class, RmEventHandler::initializeClientRegistries);
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, RmEventHandler::tick);
        NeoForge.EVENT_BUS.addListener(PlaySoundEvent.class, RmEventHandler::playSound);
    }

    private static void addClientReloadListeners(AddClientReloadListenersEvent event) {
        event.addListener(MusicTriggerManager.ID, MusicTriggerManager.INSTANCE);
    }

    private static void gatherDataClient(GatherDataEvent.Client event) {
        event.addProvider(new RmLanguageProvider(event.getGenerator().getPackOutput()));
        new RmMusicTriggerResourcePackProvider(event);
    }

    private static void initializeClientRegistries(InitializeClientRegistriesEvent event) {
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

    private static void tick(ClientTickEvent.Post event) {
        RmMusicManager.INSTANCE.tick();
    }

    private static void playSound(PlaySoundEvent event) {
        RmMusicManager.INSTANCE.onPlaySound(event);
    }
}
