package me.adamix.core.input;

import com.raylib.Raylib;
import lombok.Getter;

public class Input {
	@Getter
	private static int mouseX = 0;
	@Getter
	private static int mouseY = 0;

	public static void updateMouse(
			float offsetX,
			float offsetY,
			float scale
	) {
		mouseX = (int) ((Raylib.GetMouseX() - offsetX) / scale);
		mouseY = (int) ((Raylib.GetMouseY() - offsetY) / scale);
	}

	public static boolean isLeftDown() {
		return Raylib.IsMouseButtonDown(Raylib.MOUSE_BUTTON_LEFT);
	}
}
