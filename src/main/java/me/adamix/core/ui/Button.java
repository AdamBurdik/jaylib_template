package me.adamix.core.ui;

import com.raylib.Colors;
import com.raylib.Raylib.Color;
import me.adamix.core.collision.AABB;
import me.adamix.core.entity.Entity;
import me.adamix.core.input.Input;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

import static com.raylib.Raylib.DrawRectangle;
import static com.raylib.Raylib.DrawText;
import static com.raylib.Raylib.MeasureText;

public record Button(
		@NotNull AABB aabb,
		@NotNull String text,
		int fontSize,
		@NotNull Color textColor,
		@NotNull Color backgroundColor,
		@NotNull Consumer<Button> consumer
) implements Entity {

	// Constructor with default colors
	public Button(@NotNull AABB aabb, @NotNull String text, int fontSize, @NotNull Consumer<Button> consumer) {
		this(aabb, text, fontSize, Colors.WHITE, Colors.DARKGRAY, consumer);
	}

	// Constructor with default font size and colors
	public Button(@NotNull AABB aabb, @NotNull String text, @NotNull Consumer<Button> consumer) {
		this(aabb, text, 20, Colors.WHITE, Colors.DARKGRAY, consumer);
	}

	@Override
	public void init() {

	}

	@Override
	public void update() {
		if (Input.isLeftDown() && aabb.contains(Input.getMouseX(), Input.getMouseY())) {
			consumer.accept(this);
		}
	}

	@Override
	public void render() {
		// Draw button background
		DrawRectangle(aabb.x(), aabb.y(), aabb.width(), aabb.height(), backgroundColor);

		// Center text in button
		int textWidth = MeasureText(text, fontSize);
		int textX = aabb.x() + (aabb.width() - textWidth) / 2;
		int textY = aabb.y() + (aabb.height() - fontSize) / 2;

		DrawText(text, textX, textY, fontSize, textColor);
	}

	@Override
	public void dispose() {

	}
}