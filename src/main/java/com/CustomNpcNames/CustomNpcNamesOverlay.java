package com.CustomNpcNames;

import net.runelite.api.Client;
import net.runelite.api.NPC;
import net.runelite.api.Actor;
import net.runelite.api.Point;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.OverlayUtil;

import java.awt.*;
import java.util.Objects;
import javax.inject.Inject;

public class CustomNpcNamesOverlay extends Overlay
{
    private final CustomNpcNamesPlugin plugin;
    private final CustomNpcNamesConfigManager configManager;

    @Inject
    private Client client;
    @Inject
    public CustomNpcNamesOverlay(CustomNpcNamesPlugin plugin, CustomNpcNamesConfigManager configManager)
    {
        this.plugin = plugin;
        setPosition(OverlayPosition.DYNAMIC);
        setLayer(OverlayLayer.ABOVE_SCENE);

        this.configManager = configManager;
    }

    @Override
    public Dimension render(Graphics2D graphics)
    {
        plugin.npcList.forEach(npc -> renderName(graphics, npc));

        return null;
    }

    private void renderName(Graphics2D graphics, NPC npc)
    {
        if (npc.isDead())
        {
            return;
        }

        String customNpcName = configManager.getCustomNpcName(npc.getId());
        if (customNpcName != null && !customNpcName.isEmpty())
        {
            Point npcNameLocation = npc.getCanvasTextLocation(graphics, customNpcName, npc.getModelHeight());
            if (npcNameLocation != null)
            {
                OverlayUtil.renderTextLocation(graphics, npcNameLocation, customNpcName, graphics.getColor());
            }
        }
    }
}
