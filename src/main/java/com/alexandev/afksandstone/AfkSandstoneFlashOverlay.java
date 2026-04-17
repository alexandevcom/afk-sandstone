package com.alexandev.afksandstone;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import javax.inject.Inject;
import net.runelite.api.Client;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;

public class AfkSandstoneFlashOverlay extends Overlay
{
	private final Client client;
	private final AfkSandstoneConfig config;
	private long flashStart;

	@Inject
	AfkSandstoneFlashOverlay(Client client, AfkSandstoneConfig config)
	{
		this.client = client;
		this.config = config;
		setPosition(OverlayPosition.DYNAMIC);
		setLayer(OverlayLayer.ALWAYS_ON_TOP);
	}

	void trigger() { flashStart = System.currentTimeMillis(); }
	void reset() { flashStart = 0; }

	@Override
	public Dimension render(Graphics2D g)
	{
		if (flashStart == 0) return null;
		long elapsed = System.currentTimeMillis() - flashStart;
		int duration = config.flashDurationMs();
		if (elapsed >= duration) { flashStart = 0; return null; }

		float progress = elapsed / (float) duration;
		float pulse = (float) Math.abs(Math.sin(progress * Math.PI * 3));
		float fade = 1f - progress;

		Color base = config.flashColor();
		int alpha = Math.max(0, Math.min(255, Math.round(base.getAlpha() * pulse * fade)));
		g.setColor(new Color(base.getRed(), base.getGreen(), base.getBlue(), alpha));
		g.fillRect(0, 0, client.getCanvasWidth(), client.getCanvasHeight());
		return null;
	}
}
