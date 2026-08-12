package com.dinosaur5.demongirlpet;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class DemonGirlPetPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(DemonGirlPetPlugin.class);
		RuneLite.main(args);
	}
}
