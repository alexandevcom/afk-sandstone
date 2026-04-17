package com.alexandev.afksandstone;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class AfkSandstonePluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(AfkSandstonePlugin.class);
		RuneLite.main(args);
	}
}
