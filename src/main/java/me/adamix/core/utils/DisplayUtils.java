package me.adamix.core.utils;


import static com.raylib.Raylib.ClearWindowState;
import static com.raylib.Raylib.FLAG_WINDOW_UNDECORATED;
import static com.raylib.Raylib.GetCurrentMonitor;
import static com.raylib.Raylib.GetMonitorHeight;
import static com.raylib.Raylib.GetMonitorWidth;
import static com.raylib.Raylib.SetWindowPosition;
import static com.raylib.Raylib.SetWindowSize;
import static com.raylib.Raylib.SetWindowState;
import static com.raylib.Raylib.ShowCursor;

public class DisplayUtils {
	public static boolean fullscreen = false;

	public static void toggleBorderless() {
		ShowCursor();
		if (!fullscreen) {
			int m = GetCurrentMonitor();
			SetWindowState(FLAG_WINDOW_UNDECORATED);
			SetWindowSize(GetMonitorWidth(m), GetMonitorHeight(m));
			SetWindowPosition(0, 0);
		} else {
			ClearWindowState(FLAG_WINDOW_UNDECORATED);
			SetWindowSize(1280, 720);
			SetWindowPosition(100, 100);
		}
		fullscreen = !fullscreen;
	}
}
