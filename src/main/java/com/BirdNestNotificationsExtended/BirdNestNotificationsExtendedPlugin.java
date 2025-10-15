package com.BirdNestNotificationsExtended;

import com.google.inject.Provides;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.ChatMessageType;
import net.runelite.api.Client;
import net.runelite.api.events.ChatMessage;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.GameTick;
import net.runelite.api.events.ItemSpawned;
import net.runelite.api.gameval.ItemID;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.plugins.woodcutting.config.ClueNestTier;
import net.runelite.client.Notifier;

@Slf4j
@PluginDescriptor(
	name = "Bird Nest Notifications Extended",
    description = "Enable notifications for specific types of bird nests.",
    tags = {"birds", "nest", "notifications", "wc", "woodcutting", "forestry"}
)
public class BirdNestNotificationsExtendedPlugin extends Plugin
{
    @Inject
    private Notifier notifier;

	@Inject
	private Client client;

	@Inject
	private BirdNestNotificationsExtendedConfig config;

    private ClueNestTier clueTierSpawned;
    private BirdNestType birdNestType;
    private EggNestType eggNestType;
    private boolean entlingHaircutMessageTriggered;

	@Override
	protected void startUp() throws Exception
	{

	}

	@Override
	protected void shutDown() throws Exception
	{
        clueTierSpawned = null;
        birdNestType = null;
        eggNestType = null;
        entlingHaircutMessageTriggered = false;
	}

	@Subscribe
	public void onGameStateChanged(GameStateChanged gameStateChanged)
	{

	}

	@Provides
    BirdNestNotificationsExtendedConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(BirdNestNotificationsExtendedConfig.class);
	}

    @Subscribe
    public void onGameTick(GameTick gameTick)
    {
        clueTierSpawned = null;
        birdNestType = null;
        eggNestType = null;
        entlingHaircutMessageTriggered = false;
    }

    @Subscribe // Partially taken from Woodcutting plugin.
    public void onItemSpawned(ItemSpawned itemSpawned)
    {
        if (clueTierSpawned == null && birdNestType == null && eggNestType == null)
        {
            birdNestType = BirdNestType.getTypeFromItem(itemSpawned.getItem().getId());

            switch(birdNestType)
            {
                case CLUE:
                    clueTierSpawned = ClueNestTier.getTierFromItem(itemSpawned.getItem().getId());
                    clueNestChatMessage();
                    break;
                case EGG:
                    eggNestType = EggNestType.getEggTypeFromItem(itemSpawned.getItem().getId());
                    break;
                default:
                    break;
            }
        }

        if (entlingHaircutMessageTriggered)
        {
            eggNestChatMessage();
            entlingHaircutMessageTriggered = false;
        }
    }

    @Subscribe // Partially taken from Woodcutting plugin.
    public void onChatMessage(ChatMessage event)
    {
        if (event.getType() != ChatMessageType.SPAM
                && event.getType() != ChatMessageType.GAMEMESSAGE
                && event.getType() != ChatMessageType.MESBOX)
        {
            return;
        }

        final var msg = event.getMessage();

        if (msg.contains("A bird's nest falls out of the tree"))
        {
            switch (birdNestType)
            {
                case CLUE:
                    clueNestChatMessage();
                    break;
                case EGG:
                    eggNestChatMessage();
                    break;
                case SEED:
                    notifier.notify(config.showSeedNestNotification(), "A Seed egg bird nest has spawned!");
                    break;
                case RING:
                    notifier.notify(config.showRingNestNotification(), "A Ring egg bird nest has spawned!");
                    break;
                default:
                    break;
            }
            // Clear the nest that has previously spawned
            clueTierSpawned = null;
            birdNestType = null;
            eggNestType = null;
        }

        // Entling haircut game message happens before the egg nest spawns so we have to do things
        // in reverse order than usual.
        if (msg.contains("entlings haircuts"))
        {
            entlingHaircutMessageTriggered = true;
        }
    }

    private void eggNestChatMessage()
    {
        switch (eggNestType)
        {
            case ZAMORAK:
                notifier.notify(config.showEggNestNotification(), "A Zamorak egg bird nest has spawned! Kneel before the Lord of Chaos!");
                break;
            case GUTHIX:
                notifier.notify(config.showEggNestNotification(), "A Guthix egg bird nest has spawned! May the Sleeping God forgive us when he wakes.");
                break;
            case SARADOMIN:
                notifier.notify(config.showEggNestNotification(), "A Saradomin egg bird nest has spawned! Praise be him, the Lord of Light!");
                break;
            default:
                break;
        }
    }

    private void clueNestChatMessage()
    {
        switch (clueTierSpawned)
        {
            case BEGINNER:
                if (config.showBeginnerClueNestNotification())
                    notifier.notify(config.showClueNestNotification(), "A Beginner Clue bird nest has spawned!");
                break;
            case EASY:
                if (config.showEasyClueNestNotification())
                    notifier.notify(config.showClueNestNotification(), "A Easy Clue bird nest has spawned!");
                break;
            case MEDIUM:
                if (config.showMediumClueNestNotification())
                    notifier.notify(config.showClueNestNotification(), "A Medium Clue bird nest has spawned!");
                break;
            case HARD:
                if (config.showHardClueNestNotification())
                    notifier.notify(config.showClueNestNotification(), "A Hard Clue bird nest has spawned!");
                break;
            case ELITE:
                if (config.showEliteClueNestNotification())
                    notifier.notify(config.showClueNestNotification(), "A Elite Clue bird nest has spawned!");
                break;
            default:
                break;
        }
    }
}
