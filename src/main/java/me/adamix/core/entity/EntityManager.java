package me.adamix.core.entity;

import org.jetbrains.annotations.NotNull;

import java.util.LinkedList;
import java.util.List;

public class EntityManager {
	public List<Entity> entityList = new LinkedList<>();

	public void addEntity(@NotNull Entity entity) {
		entityList.add(entity);
		entity.init();
	}

	public void removeEntity(@NotNull Entity entity) {
		entityList.remove(entity);
		entity.dispose();
	}

	public @NotNull List<@NotNull Entity> getEntities() {
		return entityList;
	}

	public void clear() {
		entityList.clear();
	}

	public void renderEntities() {
		for (Entity entity : entityList) {
			entity.render();
		}
	}

	public void updateEntities() {
		for (Entity entity : entityList) {
			entity.update();
		}
	}
}
