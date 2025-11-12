package me.adamix.core.collision;

import me.adamix.core.utils.MathUtils;
import org.jetbrains.annotations.NotNull;

public record AABB(int x, int y, int width, int height) {

	// Check if this AABB intersects with another AABB
	public boolean intersects(@NotNull AABB other) {
		return MathUtils.rectsOverlap(x, y, width, height,
				other.x, other.y, other.width, other.height);
	}

	// Check if this AABB contains a point
	public boolean contains(int px, int py) {
		return MathUtils.pointInRect(px, py, x, y, width, height);
	}

	public boolean contains(float px, float py) {
		return MathUtils.pointInRect(px, py, x, y, width, height);
	}

	// Get the center point of this AABB
	public int getCenterX() {
		return x + width / 2;
	}

	public int getCenterY() {
		return y + height / 2;
	}

	// Get edges
	public int getLeft() {
		return x;
	}

	public int getRight() {
		return x + width;
	}

	public int getTop() {
		return y;
	}

	public int getBottom() {
		return y + height;
	}

	// Create a new AABB offset by dx, dy
	public AABB offset(int dx, int dy) {
		return new AABB(x + dx, y + dy, width, height);
	}

	// Create a new AABB expanded by amount in all directions
	public AABB expand(int amount) {
		return new AABB(x - amount, y - amount,
				width + amount * 2, height + amount * 2);
	}

	// Create a new AABB shrunk by amount in all directions
	public AABB shrink(int amount) {
		return expand(-amount);
	}

	// Distance from this AABB's center to another AABB's center
	public float distanceTo(@NotNull AABB other) {
		return MathUtils.distance(getCenterX(), getCenterY(),
				other.getCenterX(), other.getCenterY());
	}

	// Distance squared (faster, no sqrt)
	public float distanceSquaredTo(@NotNull AABB other) {
		return MathUtils.distanceSquared(getCenterX(), getCenterY(),
				other.getCenterX(), other.getCenterY());
	}

	// Check if this AABB is completely inside another AABB
	public boolean isInside(@NotNull AABB other) {
		return x >= other.x && y >= other.y &&
				getRight() <= other.getRight() &&
				getBottom() <= other.getBottom();
	}

	// Get the overlapping area with another AABB (returns null if no overlap)
	public AABB getIntersection(@NotNull AABB other) {
		if (!intersects(other)) return null;

		int x1 = Math.max(x, other.x);
		int y1 = Math.max(y, other.y);
		int x2 = Math.min(getRight(), other.getRight());
		int y2 = Math.min(getBottom(), other.getBottom());

		return new AABB(x1, y1, x2 - x1, y2 - y1);
	}

	// Get the smallest AABB that contains both AABBs
	public AABB union(@NotNull AABB other) {
		int x1 = Math.min(x, other.x);
		int y1 = Math.min(y, other.y);
		int x2 = Math.max(getRight(), other.getRight());
		int y2 = Math.max(getBottom(), other.getBottom());

		return new AABB(x1, y1, x2 - x1, y2 - y1);
	}

	// Get penetration depth when intersecting (useful for physics)
	// Returns the minimum translation vector to separate the AABBs
	public int[] getPenetration(@NotNull AABB other) {
		if (!intersects(other)) return new int[]{0, 0};

		int overlapLeft = getRight() - other.getLeft();
		int overlapRight = other.getRight() - getLeft();
		int overlapTop = getBottom() - other.getTop();
		int overlapBottom = other.getBottom() - getTop();

		int minOverlapX = Math.min(overlapLeft, overlapRight);
		int minOverlapY = Math.min(overlapTop, overlapBottom);

		// Return the smallest penetration
		if (minOverlapX < minOverlapY) {
			return new int[]{overlapLeft < overlapRight ? -minOverlapX : minOverlapX, 0};
		} else {
			return new int[]{0, overlapTop < overlapBottom ? -minOverlapY : minOverlapY};
		}
	}

	// Check if moving from current position would collide
	public boolean wouldIntersect(@NotNull AABB other, int dx, int dy) {
		return offset(dx, dy).intersects(other);
	}

	// Get area of this AABB
	public int getArea() {
		return width * height;
	}

	// Get perimeter of this AABB
	public int getPerimeter() {
		return 2 * (width + height);
	}
}