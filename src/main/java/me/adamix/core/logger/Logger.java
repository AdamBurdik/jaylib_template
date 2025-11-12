package me.adamix.core.logger;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class Logger {
	// ANSI color codes
	private static final String RESET = "\u001B[0m";
	private static final String RED = "\u001B[31m";
	private static final String GREEN = "\u001B[32m";
	private static final String YELLOW = "\u001B[33m";
	private static final String BLUE = "\u001B[34m";

	public static void info(@NotNull String message, Object... args) {
		System.out.println(GREEN + "[INFO] " + format(message, args) + RESET);
	}

	public static void warn(@NotNull String message, Object... args) {
		System.out.println(YELLOW + "[WARN] " + format(message, args) + RESET);
	}

	public static void error(@NotNull String message, Object... args) {
		System.err.println(RED + "[ERROR] " + format(message, args) + RESET);
	}

	public static void debug(@NotNull String message, Object... args) {
		System.out.println(BLUE + "[DEBUG] " + format(message, args) + RESET);
	}

	private static String format(String message, Object... args) {
		for (Object arg : args) {
			String replacement = arg == null ? "null" : arg.toString();
			replacement = replacement.replace("\\", "\\\\").replace("$", "\\$");
			message = message.replaceFirst("\\{\\}", replacement);
		}
		return message;
	}
}
