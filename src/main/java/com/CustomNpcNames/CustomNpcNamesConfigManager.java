package com.CustomNpcNames;

import net.runelite.client.config.ConfigManager;

import javax.inject.Inject;
import java.util.ArrayList;
import java.util.List;

public class CustomNpcNamesConfigManager
{
    private final ConfigManager configManager;

    public static final String CONFIG_GROUP = "CustomNpcNames";
    public static final String CONFIG_DEFAULT_NPC_NAME = "defaultNpcName";
    public static final String CONFIG_CUSTOM_NPC_NAME = "customNpcName";

    @Inject
    CustomNpcNamesConfigManager(CustomNpcNamesPlugin plugin, ConfigManager configManager)
    {
        this.configManager = configManager;
    }

    private String defaultNpcNameConfigKey(int npcId)
    {
        return CONFIG_DEFAULT_NPC_NAME + "-" + npcId;
    }
    private String customNpcNameConfigKey(int npcId)
    {
        return CONFIG_CUSTOM_NPC_NAME + "-" + npcId;
    }

    // Custom NPC Name Getters & Setters
    public String getCustomNpcName(int npcId)
    {
        return configManager.getRSProfileConfiguration(CONFIG_GROUP, customNpcNameConfigKey(npcId));
    }
    public void setCustomNpcNAme(int npcId, String customNpcName)
    {
        configManager.setRSProfileConfiguration(CONFIG_GROUP, customNpcNameConfigKey(npcId), customNpcName);
    }
    public void unsetCustomNpcName(int npcId)
    {
        configManager.unsetRSProfileConfiguration(CONFIG_GROUP, customNpcNameConfigKey(npcId));
    }

    // Default NPC Name Getters & Setters
    public String getDefaultNpcName(int npcId)
    {
        return configManager.getRSProfileConfiguration(CONFIG_GROUP, defaultNpcNameConfigKey(npcId));
    }
    public void setDefaultNpcNAme(int npcId, String NpcName)
    {
        configManager.setRSProfileConfiguration(CONFIG_GROUP, defaultNpcNameConfigKey(npcId), NpcName);
    }

    public List<Integer> getAllSavedNpcIds()
    {
        List<Integer> idList = new ArrayList<>();

        final String profileKey = configManager.getRSProfileKey();
        List<String> configKeys = configManager.getRSProfileConfigurationKeys(CONFIG_GROUP, profileKey, CONFIG_DEFAULT_NPC_NAME);

        for (String key : configKeys) {
            String prefix = CONFIG_DEFAULT_NPC_NAME + "-";
            if (key.startsWith(prefix)) {
                idList.add(Integer.valueOf(key.replace(prefix, "")));
            }
        }

        return idList;
    }
}
