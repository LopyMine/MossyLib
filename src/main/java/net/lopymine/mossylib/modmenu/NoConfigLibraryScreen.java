package net.lopymine.mossylib.modmenu;

import com.google.common.collect.Sets;
import net.lopymine.mossylib.utils.ScreenUtils;
import net.minecraft.SharedConstants;
import net.minecraft.util.*;
import net.minecraft.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.lopymine.mossylib.client.MossyLibClient;
import net.lopymine.mossylib.utils.ModMenuUtils;
import java.net.*;
import java.util.*;
import org.jetbrains.annotations.*;

//? if >=26.3 {
import com.mojang.blaze3d.Blaze3D;
//?}

public class NoConfigLibraryScreen {

	private static final Set<String> ALLOWED_PROTOCOLS = Sets.newHashSet("http", "https");
	//? if fabric {
	private static final String YACL_MODRINTH_LINK = "https://modrinth.com/mod/yacl/versions?l=fabric&g=";
	//?} elif neoforge {
	/*private static final String YACL_MODRINTH_LINK = "https://modrinth.com/mod/yacl/versions?l=neoforge&g=";
	*///?} else {
	/*private static final String YACL_MODRINTH_LINK = "https://modrinth.com/mod/yacl/versions?l=forge&g=";
	*///?}

	private NoConfigLibraryScreen() {
		throw new IllegalStateException("Screen class, use createScreen(...) method!");
	}

	public static @NotNull Screen createScreen(Screen parent, String modId) {
		return new ConfirmScreen((open) -> NoConfigLibraryScreen.onConfirm(open, parent), ModMenuUtils.getModTitle(modId), ModMenuUtils.getNoConfigScreenMessage(), CommonComponents.GUI_CONTINUE, CommonComponents.GUI_BACK);
	}

	private static void onConfirm(boolean open, Screen parent) {
		if (open) {
			try {
				String url = NoConfigLibraryScreen.YACL_MODRINTH_LINK + SharedConstants.getCurrentVersion()./*? if >=1.21.6 {*/ name() /*?} else {*//*getName()*//*?}*/;
				URI link = new URI(url);
				String string = link.getScheme();
				if (string == null) {
					throw new URISyntaxException(url, "Missing protocol");
				}
				if (!NoConfigLibraryScreen.ALLOWED_PROTOCOLS.contains(string.toLowerCase(Locale.ROOT))) {
					throw new URISyntaxException(url, "Unsupported protocol: " + string.toLowerCase(Locale.ROOT));
				}
				//? if >=26.3 {
				Blaze3D.openUri(link);
				//?} else {
				/*Util.getPlatform().openUri(link);
				 *///?}
			} catch (URISyntaxException e) {
				MossyLibClient.LOGGER.error("Can't open YACL Modrinth page:", e);
			}
		} else {
			ScreenUtils.set(parent);
		}
	}

	public static Screen createScreenAboutOldVersion(Screen parent, String version, String modId) {
		return new ConfirmScreen((open) -> NoConfigLibraryScreen.onConfirm(open, parent), ModMenuUtils.getModTitle(modId), ModMenuUtils.getOldConfigScreenMessage(version), CommonComponents.GUI_CONTINUE, CommonComponents.GUI_BACK);
	}
}
