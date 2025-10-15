package com.BirdNestNotificationsExtended;

import com.google.common.collect.ImmutableMap;
import net.runelite.api.gameval.ItemID;

public enum BirdNestType
{
    CLUE,
    EGG,
    RING,
    SEED;

    private static final ImmutableMap<Integer, BirdNestType> NEST_ID_TO_TYPE = new ImmutableMap.Builder<Integer, BirdNestType>()
            .put(ItemID.WC_CLUE_NEST_BEGINNER, BirdNestType.CLUE)
            .put(ItemID.WC_CLUE_NEST_EASY, BirdNestType.CLUE)
            .put(ItemID.WC_CLUE_NEST_MEDIUM, BirdNestType.CLUE)
            .put(ItemID.WC_CLUE_NEST_HARD, BirdNestType.CLUE)
            .put(ItemID.WC_CLUE_NEST_ELITE, BirdNestType.CLUE)
            .put(ItemID.BIRD_NEST_EGG_RED, BirdNestType.EGG)
            .put(ItemID.BIRD_NEST_EGG_GREEN, BirdNestType.EGG)
            .put(ItemID.BIRD_NEST_EGG_BLUE, BirdNestType.EGG)
            .put(ItemID.BIRD_NEST_RING, BirdNestType.RING)
            .put(ItemID.BIRD_NEST_SEEDS_JAN2019, BirdNestType.SEED)
            .build();

    static public BirdNestType getTypeFromItem(int itemId)
    {
        return NEST_ID_TO_TYPE.get(itemId);
    }
}
