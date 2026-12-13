package net.lopymine.mossylib.yacl.custom;

import net.lopymine.mossylib.utils.ScreenUtils;
import net.minecraft.client.gui.screens.Screen;

public interface MossyScreen {

	@SuppressWarnings("all")
	static boolean isMossyScreen() {
		Screen rendering = MossyScreenRendering.current();
		return (rendering != null ? rendering : ScreenUtils.current()) instanceof MossyScreen;
	}

}
