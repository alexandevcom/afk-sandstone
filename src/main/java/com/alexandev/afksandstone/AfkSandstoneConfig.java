package com.alexandev.afksandstone;

import java.awt.Color;
import net.runelite.client.config.Alpha;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup("afksandstone")
public interface AfkSandstoneConfig extends Config
{
	@ConfigItem(
		keyName = "flashOnIdle",
		name = "Flash on idle",
		description = "Flash the screen when mining stops"
	)
	default boolean flashOnIdle() { return true; }

	@ConfigItem(
		keyName = "flashOnInvFull",
		name = "Flash on full inventory",
		description = "Flash the screen when the inventory fills up"
	)
	default boolean flashOnInvFull() { return true; }

	@ConfigItem(
		keyName = "idleTicks",
		name = "Idle ticks",
		description = "Number of game ticks without mining before the idle flash triggers"
	)
	default int idleTicks() { return 5; }

	@Alpha
	@ConfigItem(
		keyName = "flashColor",
		name = "Flash color",
		description = "Color of the flash overlay"
	)
	default Color flashColor() { return new Color(255, 0, 0, 120); }

	@ConfigItem(
		keyName = "flashDurationMs",
		name = "Flash duration (ms)",
		description = "How long the flash lasts"
	)
	default int flashDurationMs() { return 1500; }

	@ConfigItem(
		keyName = "highlightRocks",
		name = "Highlight active rocks",
		description = "Outline sandstone rocks that are not depleted"
	)
	default boolean highlightRocks() { return true; }

	@Alpha
	@ConfigItem(
		keyName = "rockHighlightColor",
		name = "Rock outline color",
		description = "Color of the outline on active sandstone rocks"
	)
	default Color rockHighlightColor() { return new Color(0, 255, 0, 200); }
}
