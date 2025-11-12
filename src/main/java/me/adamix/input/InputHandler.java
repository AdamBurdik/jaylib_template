package me.adamix.input;

import com.raylib.Raylib;
import me.adamix.core.utils.DisplayUtils;

import static com.raylib.Raylib.IsKeyPressed;

public class InputHandler {
	public static void handleGlobalInput() {
		if (IsKeyPressed(Raylib.KEY_F11)) {
			DisplayUtils.toggleBorderless();
		}
	}
}
