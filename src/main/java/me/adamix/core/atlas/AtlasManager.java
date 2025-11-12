package me.adamix.core.atlas;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.stream.JsonReader;
import com.raylib.Raylib;
import com.raylib.Raylib.Rectangle;
import com.raylib.Raylib.Texture;
import lombok.Getter;
import lombok.extern.java.Log;
import me.adamix.Main;
import me.adamix.core.logger.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class AtlasManager {
	@Getter
	private static Texture texture;
	private static final Map<String, Rectangle> regionMap = new HashMap<>();

	public static void loadTexture(@NotNull String filename) {
		texture = Raylib.LoadTexture(filename);
		Logger.info("Loaded {} for atlas", filename);
	}

	public static void loadJson(@NotNull String resourceName) throws IOException {
		try (InputStream input = Main.class.getClassLoader().getResourceAsStream(resourceName)) {
			if (input == null) throw new FileNotFoundException("Resource not found!");
			Reader reader = new InputStreamReader(input, StandardCharsets.UTF_8);

			JsonElement element = JsonParser.parseReader(reader);
			if (element == null) {
				throw new RuntimeException("Json file could not be read.");
			}

			JsonObject object = element.getAsJsonObject();
			for (String key : object.keySet()) {
				JsonObject child = object.get(key).getAsJsonObject();
				int x =  child.get("x").getAsInt();
				int y = child.get("y").getAsInt();
				int width = child.get("w").getAsInt();
				int height = child.get("h").getAsInt();

				regionMap.put(key, new Rectangle().x(x).y(y).width(width).height(height));
			}
		}
		Logger.info("Loaded {} for atlas", resourceName);
	}

	public static @Nullable  Rectangle get(@NotNull String name) {
		return regionMap.get(name);
	}
}
