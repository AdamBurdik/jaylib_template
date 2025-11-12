package me.adamix;


import com.raylib.Colors;
import com.raylib.Raylib;
import me.adamix.config.Config;
import me.adamix.core.atlas.AtlasManager;
import me.adamix.core.input.Input;
import me.adamix.core.scene.Scene;
import me.adamix.core.scene.SceneManager;
import me.adamix.core.time.Time;
import me.adamix.core.utils.FileUtils;
import me.adamix.input.InputHandler;
import me.adamix.scene.MainScene;
import me.adamix.scene.menu.MenuScene;

import java.io.IOException;

import static com.raylib.Raylib.BeginDrawing;
import static com.raylib.Raylib.BeginTextureMode;
import static com.raylib.Raylib.ClearBackground;
import static com.raylib.Raylib.DrawTexturePro;
import static com.raylib.Raylib.EndDrawing;
import static com.raylib.Raylib.EndTextureMode;
import static com.raylib.Raylib.GetScreenHeight;
import static com.raylib.Raylib.GetScreenWidth;
import static com.raylib.Raylib.LoadRenderTexture;
import static com.raylib.Raylib.RenderTexture;
import static com.raylib.Raylib.SetTextureFilter;
import static com.raylib.Raylib.TEXTURE_FILTER_POINT;
import static com.raylib.Raylib.WindowShouldClose;
import static com.raylib.Raylib.Rectangle;

public class Game {
	private final RenderTexture target;

	public Game() {
		target = LoadRenderTexture(Config.VIRTUAL_WIDTH, Config.VIRTUAL_HEIGHT);
		SetTextureFilter(target.texture(), TEXTURE_FILTER_POINT);
	}

	public void init() throws IOException {
		SceneManager.registerScene("menu", new MenuScene());
		SceneManager.registerScene("main", new MainScene());
		SceneManager.switchScene("menu");

		AtlasManager.loadTexture(FileUtils.getResourcePath("atlas.png"));
		AtlasManager.loadJson("atlas.json");
	}

	private void update() {
		Time.update();
		InputHandler.handleGlobalInput();

		// Update current scene
		SceneManager.getCurrentScene().update();
	}

	private void render() {
		// Draw stuff to virtual texture
		BeginTextureMode(target);
		ClearBackground(Colors.WHITE);

		// Render current scene
		SceneManager.getCurrentScene().render();

		EndTextureMode();

		// Scale and draw virtual texture to screen
		BeginDrawing();

		float scaleX = (float) GetScreenWidth() / Config.VIRTUAL_WIDTH;
		float scaleY = (float) GetScreenHeight() / Config.VIRTUAL_HEIGHT;
		float scale = Math.min(scaleX, scaleY);

		float offsetX = (GetScreenWidth() - (Config.VIRTUAL_WIDTH * scale)) / 2f;
		float offsetY = (GetScreenHeight() - (Config.VIRTUAL_HEIGHT * scale)) / 2f;

		Input.updateMouse(offsetX, offsetY, scale);

		Rectangle src = new Rectangle().x(0).y(0).width(Config.VIRTUAL_WIDTH).height(-Config.VIRTUAL_HEIGHT);
		Rectangle dst = new Rectangle().x(offsetX).y(offsetY).width(Config.VIRTUAL_WIDTH * scale).height(-Config.VIRTUAL_HEIGHT * scale);

		// Without scaling
//		Rectangle src = new Rectangle().x(0).y(0).width(Config.VIRTUAL_WIDTH).height(-Config.VIRTUAL_HEIGHT);
//		Rectangle dst = new Rectangle().x(offsetX).y(offsetY).width(Config.VIRTUAL_WIDTH).height(-Config.VIRTUAL_HEIGHT);


		DrawTexturePro(target.texture(), src, dst, new Raylib.Vector2(), 0, Colors.WHITE);

		EndDrawing();
	}

	public void run() {
		while (!WindowShouldClose()) {
			update();
			render();
		}
	}
}
