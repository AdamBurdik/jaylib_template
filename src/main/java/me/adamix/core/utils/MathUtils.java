package me.adamix.core.utils;

public class MathUtils {

	// ===== CONSTANTS =====
	public static final float PI = (float) Math.PI;
	public static final float TWO_PI = PI * 2;
	public static final float HALF_PI = PI / 2;
	public static final float DEG_TO_RAD = PI / 180f;
	public static final float RAD_TO_DEG = 180f / PI;

	// ===== CLAMPING =====

	public static float clamp(float value, float min, float max) {
		return Math.max(min, Math.min(max, value));
	}

	public static int clamp(int value, int min, int max) {
		return Math.max(min, Math.min(max, value));
	}

	public static float clamp01(float value) {
		return clamp(value, 0f, 1f);
	}

	// ===== INTERPOLATION =====

	public static float lerp(float start, float end, float t) {
		return start + (end - start) * t;
	}

	public static float lerpClamped(float start, float end, float t) {
		return lerp(start, end, clamp01(t));
	}

	// Inverse lerp - returns t value for a given value between start and end
	public static float inverseLerp(float start, float end, float value) {
		return (value - start) / (end - start);
	}

	// Smooth interpolation (ease in/out)
	public static float smoothstep(float start, float end, float t) {
		t = clamp01(t);
		t = t * t * (3f - 2f * t);
		return lerp(start, end, t);
	}

	// Smoother interpolation
	public static float smootherstep(float start, float end, float t) {
		t = clamp01(t);
		t = t * t * t * (t * (t * 6f - 15f) + 10f);
		return lerp(start, end, t);
	}

	// ===== EASING FUNCTIONS =====
	// All easing functions take t in range [0, 1]

	// Quadratic
	public static float easeInQuad(float t) {
		return t * t;
	}

	public static float easeOutQuad(float t) {
		return t * (2f - t);
	}

	public static float easeInOutQuad(float t) {
		return t < 0.5f ? 2f * t * t : -1f + (4f - 2f * t) * t;
	}

	// Cubic
	public static float easeInCubic(float t) {
		return t * t * t;
	}

	public static float easeOutCubic(float t) {
		float f = t - 1f;
		return f * f * f + 1f;
	}

	public static float easeInOutCubic(float t) {
		return t < 0.5f ? 4f * t * t * t : (t - 1f) * (2f * t - 2f) * (2f * t - 2f) + 1f;
	}

	// Quartic
	public static float easeInQuart(float t) {
		return t * t * t * t;
	}

	public static float easeOutQuart(float t) {
		float f = t - 1f;
		return 1f - f * f * f * f;
	}

	public static float easeInOutQuart(float t) {
		if (t < 0.5f) {
			return 8f * t * t * t * t;
		} else {
			float f = t - 1f;
			return 1f - 8f * f * f * f * f;
		}
	}

	// Quintic
	public static float easeInQuint(float t) {
		return t * t * t * t * t;
	}

	public static float easeOutQuint(float t) {
		float f = t - 1f;
		return f * f * f * f * f + 1f;
	}

	public static float easeInOutQuint(float t) {
		if (t < 0.5f) {
			return 16f * t * t * t * t * t;
		} else {
			float f = (2f * t) - 2f;
			return 0.5f * f * f * f * f * f + 1f;
		}
	}

	// Sine
	public static float easeInSine(float t) {
		return 1f - (float) Math.cos(t * HALF_PI);
	}

	public static float easeOutSine(float t) {
		return (float) Math.sin(t * HALF_PI);
	}

	public static float easeInOutSine(float t) {
		return 0.5f * (1f - (float) Math.cos(PI * t));
	}

	// Exponential
	public static float easeInExpo(float t) {
		return t == 0f ? 0f : (float) Math.pow(2f, 10f * (t - 1f));
	}

	public static float easeOutExpo(float t) {
		return t == 1f ? 1f : 1f - (float) Math.pow(2f, -10f * t);
	}

	public static float easeInOutExpo(float t) {
		if (t == 0f || t == 1f) return t;

		if (t < 0.5f) {
			return 0.5f * (float) Math.pow(2f, 20f * t - 10f);
		} else {
			return 0.5f * (2f - (float) Math.pow(2f, -20f * t + 10f));
		}
	}

	// Circular
	public static float easeInCirc(float t) {
		return 1f - (float) Math.sqrt(1f - t * t);
	}

	public static float easeOutCirc(float t) {
		return (float) Math.sqrt(1f - (t - 1f) * (t - 1f));
	}

	public static float easeInOutCirc(float t) {
		if (t < 0.5f) {
			return 0.5f * (1f - (float) Math.sqrt(1f - 4f * t * t));
		} else {
			return 0.5f * ((float) Math.sqrt(1f - (2f * t - 2f) * (2f * t - 2f)) + 1f);
		}
	}

	// Back (overshoots then returns)
	public static float easeInBack(float t) {
		float c1 = 1.70158f;
		float c3 = c1 + 1f;
		return c3 * t * t * t - c1 * t * t;
	}

	public static float easeOutBack(float t) {
		float c1 = 1.70158f;
		float c3 = c1 + 1f;
		return 1f + c3 * (float) Math.pow(t - 1f, 3f) + c1 * (float) Math.pow(t - 1f, 2f);
	}

	public static float easeInOutBack(float t) {
		float c1 = 1.70158f;
		float c2 = c1 * 1.525f;

		if (t < 0.5f) {
			return ((float) Math.pow(2f * t, 2f) * ((c2 + 1f) * 2f * t - c2)) / 2f;
		} else {
			return ((float) Math.pow(2f * t - 2f, 2f) * ((c2 + 1f) * (t * 2f - 2f) + c2) + 2f) / 2f;
		}
	}

	// Elastic (spring-like)
	public static float easeInElastic(float t) {
		if (t == 0f || t == 1f) return t;
		return -(float) Math.pow(2f, 10f * t - 10f) * (float) Math.sin((t * 10f - 10.75f) * (2f * PI) / 3f);
	}

	public static float easeOutElastic(float t) {
		if (t == 0f || t == 1f) return t;
		return (float) Math.pow(2f, -10f * t) * (float) Math.sin((t * 10f - 0.75f) * (2f * PI) / 3f) + 1f;
	}

	public static float easeInOutElastic(float t) {
		if (t == 0f || t == 1f) return t;

		float c5 = (2f * PI) / 4.5f;

		if (t < 0.5f) {
			return -((float) Math.pow(2f, 20f * t - 10f) * (float) Math.sin((20f * t - 11.125f) * c5)) / 2f;
		} else {
			return ((float) Math.pow(2f, -20f * t + 10f) * (float) Math.sin((20f * t - 11.125f) * c5)) / 2f + 1f;
		}
	}

	// Bounce
	public static float easeOutBounce(float t) {
		float n1 = 7.5625f;
		float d1 = 2.75f;

		if (t < 1f / d1) {
			return n1 * t * t;
		} else if (t < 2f / d1) {
			return n1 * (t -= 1.5f / d1) * t + 0.75f;
		} else if (t < 2.5f / d1) {
			return n1 * (t -= 2.25f / d1) * t + 0.9375f;
		} else {
			return n1 * (t -= 2.625f / d1) * t + 0.984375f;
		}
	}

	public static float easeInBounce(float t) {
		return 1f - easeOutBounce(1f - t);
	}

	public static float easeInOutBounce(float t) {
		return t < 0.5f
				? (1f - easeOutBounce(1f - 2f * t)) / 2f
				: (1f + easeOutBounce(2f * t - 1f)) / 2f;
	}

	// Helper to apply easing to lerp
	public static float easedLerp(float start, float end, float t, EasingFunction easing) {
		return lerp(start, end, easing.apply(t));
	}

	// Functional interface for easing functions
	@FunctionalInterface
	public interface EasingFunction {
		float apply(float t);
	}

	// ===== ANGLES =====

	public static float toRadians(float degrees) {
		return degrees * DEG_TO_RAD;
	}

	public static float toDegrees(float radians) {
		return radians * RAD_TO_DEG;
	}

	// Normalize angle to [-PI, PI] range
	public static float normalizeAngle(float angle) {
		angle %= TWO_PI;
		if (angle > PI) angle -= TWO_PI;
		if (angle < -PI) angle += TWO_PI;
		return angle;
	}

	// Shortest angle difference between two angles
	public static float angleDifference(float a, float b) {
		float diff = (b - a) % TWO_PI;
		if (diff > PI) diff -= TWO_PI;
		if (diff < -PI) diff += TWO_PI;
		return diff;
	}

	// Lerp between angles (takes shortest path)
	public static float lerpAngle(float a, float b, float t) {
		return a + angleDifference(a, b) * t;
	}

	// ===== DISTANCE & VECTORS =====

	public static float distance(float x1, float y1, float x2, float y2) {
		float dx = x2 - x1;
		float dy = y2 - y1;
		return (float) Math.sqrt(dx * dx + dy * dy);
	}

	public static float distanceSquared(float x1, float y1, float x2, float y2) {
		float dx = x2 - x1;
		float dy = y2 - y1;
		return dx * dx + dy * dy;
	}

	public static float magnitude(float x, float y) {
		return (float) Math.sqrt(x * x + y * y);
	}

	public static float magnitudeSquared(float x, float y) {
		return x * x + y * y;
	}

	// Returns angle in radians from point 1 to point 2
	public static float angleToPoint(float x1, float y1, float x2, float y2) {
		return (float) Math.atan2(y2 - y1, x2 - x1);
	}

	// Dot product of two 2D vectors
	public static float dot(float x1, float y1, float x2, float y2) {
		return x1 * x2 + y1 * y2;
	}

	// Cross product of two 2D vectors (returns scalar z component)
	public static float cross(float x1, float y1, float x2, float y2) {
		return x1 * y2 - y1 * x2;
	}

	// Normalize a 2D vector (returns new x, y as array)
	public static float[] normalize(float x, float y) {
		float mag = magnitude(x, y);
		if (mag == 0) return new float[]{0, 0};
		return new float[]{x / mag, y / mag};
	}

	// ===== MOVEMENT & DAMPING =====

	// Smooth damp - spring-like movement toward target
	public static float smoothDamp(float current, float target, float velocity,
	                               float smoothTime, float deltaTime) {
		smoothTime = Math.max(0.0001f, smoothTime);
		float omega = 2f / smoothTime;
		float x = omega * deltaTime;
		float exp = 1f / (1f + x + 0.48f * x * x + 0.235f * x * x * x);
		float change = current - target;
		float temp = (velocity + omega * change) * deltaTime;
		velocity = (velocity - omega * temp) * exp;
		return target + (change + temp) * exp;
	}

	// Move toward target with max speed
	public static float moveTowards(float current, float target, float maxDelta) {
		if (Math.abs(target - current) <= maxDelta) {
			return target;
		}
		return current + Math.signum(target - current) * maxDelta;
	}

	// ===== COLLISION & GEOMETRY =====

	// Check if point is in circle
	public static boolean pointInCircle(float px, float py, float cx, float cy, float radius) {
		return distanceSquared(px, py, cx, cy) <= radius * radius;
	}

	// Check if point is in rectangle
	public static boolean pointInRect(float px, float py, float rx, float ry,
	                                  float width, float height) {
		return px >= rx && px <= rx + width && py >= ry && py <= ry + height;
	}

	// Check if two circles overlap
	public static boolean circlesOverlap(float x1, float y1, float r1,
	                                     float x2, float y2, float r2) {
		float radiusSum = r1 + r2;
		return distanceSquared(x1, y1, x2, y2) <= radiusSum * radiusSum;
	}

	// Check if two rectangles overlap (AABB collision)
	public static boolean rectsOverlap(float x1, float y1, float w1, float h1,
	                                   float x2, float y2, float w2, float h2) {
		return x1 < x2 + w2 && x1 + w1 > x2 &&
				y1 < y2 + h2 && y1 + h1 > y2;
	}

	// ===== MISC UTILITIES =====

	// Map value from one range to another
	public static float map(float value, float inMin, float inMax,
	                        float outMin, float outMax) {
		return outMin + (outMax - outMin) * ((value - inMin) / (inMax - inMin));
	}

	// Ping pong - bounces value between 0 and length
	public static float pingPong(float t, float length) {
		t = t % (length * 2f);
		return length - Math.abs(t - length);
	}

	// Repeat - wraps value between 0 and length
	public static float repeat(float t, float length) {
		return clamp(t - (float) Math.floor(t / length) * length, 0, length);
	}

	// Sign function (-1, 0, or 1)
	public static int sign(float value) {
		return value > 0 ? 1 : (value < 0 ? -1 : 0);
	}

	// Check if value is approximately equal (within epsilon)
	public static boolean approximately(float a, float b, float epsilon) {
		return Math.abs(a - b) < epsilon;
	}

	public static boolean approximately(float a, float b) {
		return approximately(a, b, 0.0001f);
	}
}