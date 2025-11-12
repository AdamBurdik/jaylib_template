package me.adamix;

import me.adamix.config.Config;

import java.io.IOException;

import static com.raylib.Raylib.InitWindow;
import static com.raylib.Raylib.SetConfigFlags;
import static com.raylib.Raylib.SetTargetFPS;

public class Main {

	static void main(String[] args) throws IOException {
		SetConfigFlags(Config.FLAGS);
		InitWindow(Config.WINDOW_WIDTH, Config.WINDOW_HEIGHT, Config.TITLE);
		SetTargetFPS(Config.MAX_FPS);

		Game game = new Game();
		game.init();
		game.run();
	}
}