package com.BirdNestNotificationsExtended;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class BirdNestNotificationsExtendedPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(BirdNestNotificationsExtendedPlugin.class);
		RuneLite.main(args);
	}
}