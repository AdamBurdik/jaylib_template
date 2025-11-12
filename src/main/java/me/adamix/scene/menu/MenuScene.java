package me.adamix.scene.menu;

import com.raylib.Colors;
import me.adamix.core.collision.AABB;
import me.adamix.core.entity.EntityManager;
import me.adamix.core.scene.Scene;
import me.adamix.core.scene.SceneManager;
import me.adamix.core.ui.Button;

public class MenuScene extends Scene {
	private final EntityManager entityManager = new EntityManager();

	@Override
	public void init() {
		entityManager.addEntity(
				new Button(new AABB(100, 100, 150, 50), "play", 35, Colors.BLACK, Colors.ORANGE, button -> {
			SceneManager.switchScene("main");
		}));
	}

	@Override
	public void update() {
		entityManager.updateEntities();
	}

	@Override
	public void render() {
		entityManager.renderEntities();
	}

	@Override
	public void dispose() {
		entityManager.clear();
	}
}
