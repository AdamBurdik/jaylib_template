package me.adamix.config;

import static com.raylib.Raylib.FLAG_VSYNC_HINT;

import org.jetbrains.annotations.NotNull;

public class Config {
	public static final int VIRTUAL_WIDTH = 640;
	public static final int VIRTUAL_HEIGHT = 360;

	public static int WINDOW_WIDTH = 1280;
	public static int WINDOW_HEIGHT = 720;

	public static @NotNull String TITLE = "Hello, Raylib!";
	public static int MAX_FPS = 120;
	public static int FLAGS = FLAG_VSYNC_HINT;
}
