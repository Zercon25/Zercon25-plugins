package com.BirdNestNotificationsExtended;

import net.runelite.client.config.*;

@ConfigGroup("BirdNestNotification")
public interface BirdNestNotificationsExtendedConfig extends Config
{
    @ConfigSection(
            position = 99,
            name = "Clue Nest Tiers",
            description = "Configuration for Bird nest notifications."
    )
    String clueTierSection = "Clue Nest Tiers";

    @ConfigItem(
            position = 1,
            keyName = "showClueNestNotification",
            name = "Clue Nest Notification",
            description = "Configures whether to notify you of an clue nest spawn."
    )
    default Notification showClueNestNotification()
    {
        return Notification.ON;
    }

	@ConfigItem(
        position = 2,
		keyName = "showEggNestNotification",
		name = "Egg Nest Notification",
		description = "Configures whether to notify you of an egg nest spawn."
	)
    default Notification showEggNestNotification()
    {
        return Notification.ON;
    }

    @ConfigItem(
            position = 3,
            keyName = "showRingNestNotification",
            name = "Ring Nest Notification",
            description = "Configures whether to notify you of an ring nest spawn."
    )
    default Notification showRingNestNotification()
    {
        return Notification.ON;
    }

    @ConfigItem(
            position = 4,
            keyName = "showSeedNestNotification",
            name = "Seed Nest Notification",
            description = "Configures whether to notify you of an seed nest spawn."
    )
    default Notification showSeedNestNotification()
    {
        return Notification.ON;
    }

    // Clue nest tiers section
    @ConfigItem(
            position = 5,
            keyName = "showBeginnerClueNestNotification",
            name = "Beginner Clues",
            description = "Configures whether to notify you of an Beginner clue nest spawn.",
            section = clueTierSection
    )
    default boolean showBeginnerClueNestNotification()
    {
        return true;
    }

    @ConfigItem(
            position = 6,
            keyName = "showEasyClueNestNotification",
            name = "Easy Clues",
            description = "Configures whether to notify you of an Easy clue nest spawn.",
            section = clueTierSection
    )
    default boolean showEasyClueNestNotification()
    {
        return true;
    }

    @ConfigItem(
            position = 7,
            keyName = "showMediumClueNestNotification",
            name = "Medium Clues",
            description = "Configures whether to notify you of an Medium clue nest spawn.",
            section = clueTierSection
    )
    default boolean showMediumClueNestNotification()
    {
        return true;
    }

    @ConfigItem(
            position = 8,
            keyName = "showHardClueNestNotification",
            name = "Hard Clues",
            description = "Configures whether to notify you of an Hard clue nest spawn.",
            section = clueTierSection
    )
    default boolean showHardClueNestNotification()
    {
        return true;
    }

    @ConfigItem(
            position = 9,
            keyName = "showEliteClueNestNotification",
            name = "Elite Clues",
            description = "Configures whether to notify you of an Elite clue nest spawn.",
            section = clueTierSection
    )
    default boolean showEliteClueNestNotification()
    {
        return true;
    }

}
