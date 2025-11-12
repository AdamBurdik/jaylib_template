package me.adamix.core.scene;

public abstract class Scene {
	// Called when scene has been switched to
	public abstract void init();

	// Called every frame before render
	public abstract void update();

	// Called every frame after update
	public abstract void render();

	// Called when scene is switched out
	public abstract void dispose();
}
