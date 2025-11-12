package me.adamix.core.time;

import static com.raylib.Raylib.GetFrameTime;

public class Time {
	private static double deltaTime;

	public static void update() {
		deltaTime = GetFrameTime();
	}

	public static double delta() { return deltaTime; }
}
