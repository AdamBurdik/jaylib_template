package me.adamix.core.entity;

public interface Entity {
	// Called when entity is shown on screen
	void init();

	// Called every frame before render
	void update();

	// Called every frame after update
	void render();

	// Called when entity is removed from screen
	void dispose();
}
