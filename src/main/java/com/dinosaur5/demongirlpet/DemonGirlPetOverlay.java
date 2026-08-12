package com.dinosaur5.demongirlpet;

import java.awt.AlphaComposite;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.inject.Inject;
import net.runelite.api.Client;
import net.runelite.api.gameval.InterfaceID;
import net.runelite.api.gameval.VarClientID;
import net.runelite.api.widgets.Widget;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.util.ImageUtil;

public class DemonGirlPetOverlay extends Overlay
{
	private static final BufferedImage PET_IMAGE = ImageUtil.loadImageResource(
		DemonGirlPetOverlay.class,
		"fairy-pet.png"
	);

	private final DemonGirlPetConfig config;
	private final Client client;

	@Inject
	DemonGirlPetOverlay(
		DemonGirlPetPlugin plugin,
		DemonGirlPetConfig config,
		Client client
	)
	{
		super(plugin);
		this.config = config;
		this.client = client;
		setPosition(OverlayPosition.ABOVE_CHATBOX_RIGHT);
		setLayer(OverlayLayer.ABOVE_WIDGETS);
		setPriority(Overlay.PRIORITY_LOW);
		setMovable(true);
		setSnappable(true);
	}

	@Override
	public Dimension render(Graphics2D graphics)
	{
		if (!config.showPet() || PET_IMAGE == null || shouldHideForClosedPanel())
		{
			return null;
		}

		int height = config.petHeight();
		int width = Math.max(1, Math.round(
			(float) PET_IMAGE.getWidth() * height / PET_IMAGE.getHeight()
		));
		Graphics2D petGraphics = (Graphics2D) graphics.create();
		try
		{
			petGraphics.setComposite(AlphaComposite.getInstance(
				AlphaComposite.SRC_OVER,
				config.opacity() / 100.0f
			));
			petGraphics.setRenderingHint(
				RenderingHints.KEY_INTERPOLATION,
				RenderingHints.VALUE_INTERPOLATION_BICUBIC
			);
			if (config.flipOnYAxis())
			{
				petGraphics.drawImage(PET_IMAGE, width, 0, -width, height, null);
			}
			else
			{
				petGraphics.drawImage(PET_IMAGE, 0, 0, width, height, null);
			}
		}
		finally
		{
			petGraphics.dispose();
		}

		return new Dimension(width, height);
	}

	private boolean shouldHideForClosedPanel()
	{
		boolean chatboxClosed = isChatboxClosed();
		if (config.hideWithChatbox() && chatboxClosed)
		{
			return true;
		}

		return config.hideWithSidePanel() && firstVisibleBounds(
			InterfaceID.Toplevel.SIDE_PANELS,
			InterfaceID.ToplevelOsrsStretch.SIDE_CONTAINER,
			InterfaceID.ToplevelPreEoc.SIDE_BACKGROUND
		) == null;
	}

	private boolean isChatboxClosed()
	{
		if (client.getVarcIntValue(VarClientID.OSM_CHATBOX_DISABLED) != 0)
		{
			return true;
		}

		Widget chatDisplay = client.getWidget(InterfaceID.Chatbox.CHATDISPLAY);
		if (chatDisplay != null)
		{
			return chatDisplay.isHidden();
		}

		return firstVisibleBounds(
			InterfaceID.Toplevel.CHAT_CONTAINER,
			InterfaceID.ToplevelOsrsStretch.CHAT_CONTAINER,
			InterfaceID.ToplevelPreEoc.CHAT_CONTAINER
		) == null;
	}

	private Rectangle firstVisibleBounds(int... candidates)
	{
		for (int candidate : candidates)
		{
			Widget widget = client.getWidget(candidate);
			if (widget == null || widget.isHidden())
			{
				continue;
			}

			Rectangle bounds = widget.getBounds();
			if (bounds != null && bounds.width > 0 && bounds.height > 0)
			{
				return bounds;
			}
		}
		return null;
	}

}
