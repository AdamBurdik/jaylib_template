package me.adamix.core.scene;

import me.adamix.core.logger.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public class SceneManager {
	public static @NotNull Map<String, Scene> scenes = new HashMap<String, Scene>();
	public static @Nullable Scene currentScene = null;

	public static void registerScene(@NotNull String name, @NotNull Scene scene) {
		scenes.put(name, scene);
		Logger.info("Scene {} registered", name);
	}

	public static @Nullable Scene getScene(@NotNull String name) {
		return scenes.get(name);
	}

	public static void switchScene(@NotNull String name) {
		if (currentScene != null) currentScene.dispose();
		currentScene = scenes.get(name);
		currentScene.init();
		Logger.info("Switching to {} scene", name);
	}

	public static @Nullable Scene getCurrentScene() {
		return currentScene;
	}
}
