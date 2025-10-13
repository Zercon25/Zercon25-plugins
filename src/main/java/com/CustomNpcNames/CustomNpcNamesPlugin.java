package com.CustomNpcNames;

import com.google.inject.Provides;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.*;
import net.runelite.api.events.*;
import net.runelite.client.callback.ClientThread;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.game.chatbox.ChatboxPanelManager;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;

import java.util.*;

@Slf4j
@PluginDescriptor(
	    name = "Custom NPC Names",
        description = "Lets you change the name of individual NPCs.",
        tags = {"npc", "custom", "name", "entity", "id"}
)
public class CustomNpcNamesPlugin extends Plugin
{
    private CustomNpcNamesConfigManager pluginConfigManager;

	@Inject
	private Client client;
	@Inject
	private CustomNpcNamesConfig config;
    @Inject
    private ChatboxPanelManager chatboxPanelManager;
    @Inject
    private ConfigManager configManager;
    @Inject
    private OverlayManager overlayManager;
    @Inject
    private CustomNpcNamesOverlay customNpcNamesOverlay;
    @Inject
    private ClientThread clientThread;

    @Provides
    CustomNpcNamesConfig provideConfig(ConfigManager configManager)
    {
        return configManager.getConfig(CustomNpcNamesConfig.class);
    }

    public List<NPC> npcList = new ArrayList<>();

	@Override
	protected void startUp() throws Exception
	{
        pluginConfigManager = new CustomNpcNamesConfigManager(this, configManager);
        overlayManager.add(customNpcNamesOverlay);
	}

	@Override
	protected void shutDown() throws Exception
	{
        overlayManager.remove(customNpcNamesOverlay);
	}

    @Subscribe
    public void onMenuEntryAdded(MenuEntryAdded event)
    {
        final MenuEntry menuEntry = event.getMenuEntry();
        final MenuAction menuAction = menuEntry.getType();
        final NPC npc = menuEntry.getNpc();

        if (npc == null)
        {
            return;
        }

        if (menuAction == MenuAction.EXAMINE_NPC && client.isKeyPressed(KeyCode.KC_SHIFT))
        {
            int idx = -1;
            client.createMenuEntry(idx)
                    .setOption("Name")
                    .setTarget(menuEntry.getTarget())
                    .setType(menuAction.RUNELITE)
                    .onClick(e -> onNameMenuEntryOptionClicked(npc));
        }
    }

    @Subscribe
    public void onNpcSpawned(NpcSpawned event)
    {
        NPC npc = event.getNpc();
        if (npc != null && npcHasCustomName(npc))
        {
            npcList.add(npc);
        }
    }

    @Subscribe
    public void onNpcDespawned(NpcDespawned event)
    {
        npcList.remove(event.getNpc());
    }

    @Subscribe
    public void onGameStateChanged(GameStateChanged event)
    {
        if (event.getGameState() == GameState.LOGIN_SCREEN || event.getGameState() == GameState.HOPPING)
        {
            npcList.clear();
        }
        if (event.getGameState() == GameState.LOGGED_IN)
        {
            rebuildNpcList();
        }
    }

    private void onNameMenuEntryOptionClicked(NPC npc)
    {
        int npcId = npc.getId();
        String defaultNpcName = npc.getName();
        chatboxPanelManager.openTextInput("Name NPC: " + defaultNpcName)
                .value(getCurrentCustomNpcName(npcId))
                .onDone((newNpcName) -> { saveCustomNpcName(npcId, defaultNpcName, newNpcName); })
                .build();
    }

    private String getCurrentCustomNpcName(int npcId)
    {
        String name = pluginConfigManager.getCustomNpcName(npcId);
        if (name != null)
        {
            return name;
        }
        return "";
    }

    private void saveCustomNpcName(int npcId, String defaultNpcName, String customNpcName)
    {
        if (Objects.equals(customNpcName, "") || customNpcName == null)
        {
            pluginConfigManager.unsetCustomNpcName(npcId);
        }
        else
        {
            pluginConfigManager.setCustomNpcNAme(npcId, customNpcName);
            pluginConfigManager.setDefaultNpcNAme(npcId, defaultNpcName);
        }
    }

    private void rebuildNpcList()
    {
        clientThread.invokeLater(() -> {
            if (client.getGameState() == GameState.LOGGED_IN && client.getLocalPlayer() != null
                    && client.getLocalPlayer().getPlayerComposition() != null)
            {
                npcList.clear();
                for (NPC npc : client.getNpcs())
                {
                    if (npc != null && npcHasCustomName(npc))
                    {
                        npcList.add(npc);
                    }
                }
            }
        });
    }

    private boolean npcHasCustomName(NPC npc)
    {
        return !getCurrentCustomNpcName(npc.getId()).isEmpty();
    }
}
