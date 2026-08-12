package com.dinosaur5.demongirlpet;

import com.google.inject.Provides;
import javax.inject.Inject;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;

@PluginDescriptor(
	name = "Demon Girl Pet",
	description = "Adds a draggable demon-girl companion to the game view",
	tags = {"pet", "companion", "demon", "overlay", "cosmetic"}
)
public class DemonGirlPetPlugin extends Plugin
{
	@Inject
	private OverlayManager overlayManager;

	@Inject
	private DemonGirlPetOverlay overlay;

	@Override
	protected void startUp()
	{
		overlayManager.add(overlay);
	}

	@Override
	protected void shutDown()
	{
		overlayManager.remove(overlay);
	}

	@Provides
	DemonGirlPetConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(DemonGirlPetConfig.class);
	}
}
