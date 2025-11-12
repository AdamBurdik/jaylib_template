package me.adamix.scene;

import com.raylib.Colors;
import com.raylib.Helpers;
import me.adamix.config.Config;
import me.adamix.core.atlas.AtlasManager;
import me.adamix.core.scene.Scene;
import me.adamix.core.time.Time;
import me.adamix.core.utils.MathUtils;

import static com.raylib.Raylib.DrawCircle;
import static com.raylib.Raylib.DrawFPS;
import static com.raylib.Raylib.DrawRectangle;

public class MainScene extends Scene {
	private float t = 0;
	private boolean direction = true;

	@Override
	public void init() {

	}

	@Override
	public void update() {
		if (direction) {
			t += Time.delta();
		} else {
			t -= Time.delta();
		}
		if (t > 1f || t < 0f) {
			direction = !direction;
		}
	}

	@Override
	public void render() {
		// -- EXAMPLE DRAWING ---
		DrawRectangle(0, 0, 100, 100, Colors.BLACK);
		DrawRectangle(Config.VIRTUAL_WIDTH - 100, 0, 100, 100, Colors.BLACK);
		DrawRectangle(0, Config.VIRTUAL_HEIGHT - 100, 100, 100, Colors.BLACK);
		DrawRectangle(Config.VIRTUAL_WIDTH - 100, Config.VIRTUAL_HEIGHT - 100, 100, 100, Colors.BLACK);
		// -- EXAMPLE DRAWING ---


		// EXAMPLE 1: Easing comparison - multiple circles with different easing functions
		int startX = 400;
		int startY = 100;
		int spacing = 50;

		// Linear (no easing)
		DrawCircle(startX + (int) MathUtils.lerp(0, 200, t), startY, 8f, Colors.GRAY);

		// EaseOutQuad - smooth deceleration
		DrawCircle(startX + (int) MathUtils.lerp(0, 200, MathUtils.easeOutQuad(t)),
				startY + spacing, 8f, Colors.GREEN);

		// EaseInOutCubic - smooth acceleration and deceleration
		DrawCircle(startX + (int) MathUtils.lerp(0, 200, MathUtils.easeInOutCubic(t)),
				startY + spacing * 2, 8f, Colors.YELLOW);

		// EaseOutBack - overshoots then returns
		DrawCircle(startX + (int) MathUtils.lerp(0, 200, MathUtils.easeOutBack(t)),
				startY + spacing * 3, 8f, Colors.ORANGE);

		// EaseOutBounce - bouncy landing
		DrawCircle(startX + (int) MathUtils.lerp(0, 200, MathUtils.easeOutBounce(t)),
				startY + spacing * 4, 8f, Colors.RED);

		DrawFPS(10, 10);
	}

	@Override
	public void dispose() {

	}
}
