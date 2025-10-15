package com.BirdNestNotificationsExtended;

import com.google.common.collect.ImmutableMap;
import net.runelite.api.gameval.ItemID;

public enum EggNestType
{
    ZAMORAK,
    GUTHIX,
    SARADOMIN;

    private static final ImmutableMap<Integer, EggNestType> NEST_ID_TO_EGG_TYPE = new ImmutableMap.Builder<Integer, EggNestType>()
            .put(ItemID.BIRD_NEST_EGG_RED, EggNestType.ZAMORAK)
            .put(ItemID.BIRD_NEST_EGG_GREEN, EggNestType.GUTHIX)
            .put(ItemID.BIRD_NEST_EGG_BLUE, EggNestType.SARADOMIN)
            .build();

    static public EggNestType getEggTypeFromItem(int itemId)
    {
        return NEST_ID_TO_EGG_TYPE.get(itemId);
    }
}
