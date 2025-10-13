package com.CustomNpcNames;

import lombok.Getter;
import lombok.Setter;
import net.runelite.api.NPC;

@Getter
@Setter
public class NPCInfo
{
    NPC npc;
    int npcId;
    String npcName;
    String npcCustomName;

    public NPCInfo(NPC npc, int npcId, String npcName, String npcCustomName)
    {
        this.npc = npc;
        this.npcId = npcId;
        this.npcName = npcName;
        this.npcCustomName = npcCustomName;
    }
}
