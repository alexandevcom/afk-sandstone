package com.alexandev.afksandstone;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.text.NumberFormat;
import java.util.Locale;
import javax.inject.Inject;
import net.runelite.client.ui.overlay.OverlayPanel;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.components.LineComponent;
import net.runelite.client.ui.overlay.components.TitleComponent;

public class AfkSandstonePanelOverlay extends OverlayPanel
{
	private static final NumberFormat NF = NumberFormat.getInstance(Locale.US);

	private final AfkSandstonePlugin plugin;

	@Inject
	AfkSandstonePanelOverlay(AfkSandstonePlugin plugin)
	{
		this.plugin = plugin;
		setPosition(OverlayPosition.TOP_LEFT);
	}

	@Override
	public Dimension render(Graphics2D g)
	{
		panelComponent.getChildren().clear();
		panelComponent.getChildren().add(TitleComponent.builder()
			.text("AFK Sandstone")
			.color(Color.ORANGE)
			.build());

		long minutes = Math.max(1, (System.currentTimeMillis() - plugin.sessionStart) / 60000);
		int sandInv = plugin.invYield + plugin.invSand;
		int sandPerHr = (int) (plugin.sessionYield * 60L / minutes);

		panelComponent.getChildren().add(LineComponent.builder()
			.left("Sand (inv):")
			.right(String.valueOf(sandInv))
			.build());
		panelComponent.getChildren().add(LineComponent.builder()
			.left("Grinder:")
			.right(NF.format(plugin.grinderCapacity))
			.build());
		panelComponent.getChildren().add(LineComponent.builder()
			.left("Sand/hr:")
			.right(NF.format(sandPerHr))
			.build());
		panelComponent.getChildren().add(LineComponent.builder()
			.left("Time:")
			.right(minutes + " min")
			.build());

		return super.render(g);
	}
}
