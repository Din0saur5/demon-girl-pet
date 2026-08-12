package com.dinosaur5.demongirlpet;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.Range;

@ConfigGroup(DemonGirlPetConfig.GROUP)
public interface DemonGirlPetConfig extends Config
{
	String GROUP = "demongirlpet";

	@ConfigItem(
		keyName = "showPet",
		name = "Show companion",
		description = "Show the demon-girl companion overlay"
	)
	default boolean showPet()
	{
		return true;
	}

	@ConfigItem(
		keyName = "flipOnYAxis",
		name = "Flip on Y axis",
		description = "Mirror the companion left-to-right"
	)
	default boolean flipOnYAxis()
	{
		return false;
	}

	@Range(min = 60, max = 220)
	@ConfigItem(
		keyName = "displayHeight",
		name = "Display height",
		description = "Height of the companion in pixels"
	)
	default int petHeight()
	{
		return 110;
	}

	@Range(min = 20, max = 100)
	@ConfigItem(
		keyName = "opacity",
		name = "Opacity",
		description = "Opacity of the companion as a percentage"
	)
	default int opacity()
	{
		return 100;
	}

	@ConfigItem(
		keyName = "hideWithChatbox",
		name = "Hide with chatbox",
		description = "Hide the companion when the chatbox is closed"
	)
	default boolean hideWithChatbox()
	{
		return false;
	}

	@ConfigItem(
		keyName = "hideWithSidePanel",
		name = "Hide with side panel",
		description = "Hide the companion when the side panel is closed"
	)
	default boolean hideWithSidePanel()
	{
		return false;
	}
}
