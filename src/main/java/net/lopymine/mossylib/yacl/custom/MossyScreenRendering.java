package net.lopymine.mossylib.yacl.custom;

import java.util.*;
import net.minecraft.client.gui.screens.Screen;
import org.jetbrains.annotations.Nullable;

public class MossyScreenRendering {

	private static final Deque<Screen> RENDERING = new ArrayDeque<>();

	public static void push(Screen screen) {
		int maxDepth = 16;
		if (RENDERING.size() >= maxDepth) {
			RENDERING.clear();
		}
		RENDERING.push(screen);
	}

	public static void pop(Screen screen) {
		if (RENDERING.peek() == screen) {
			RENDERING.pop();
		} else {
			RENDERING.remove(screen);
		}
	}

	@Nullable
	public static Screen current() {
		return RENDERING.peek();
	}
}
