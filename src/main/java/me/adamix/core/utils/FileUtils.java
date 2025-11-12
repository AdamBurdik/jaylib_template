package me.adamix.core.utils;

import me.adamix.Main;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class FileUtils {
	public static String getResourcePath(String resourceName) throws IOException {
		// Get the resource as a stream
		InputStream input = Main.class.getClassLoader().getResourceAsStream(resourceName);
		if (input == null) throw new IOException("Resource not found: " + resourceName);

		// Create a temp file
		File tempFile = File.createTempFile("raylib_", "_" + resourceName);
		tempFile.deleteOnExit();

		// Copy the resource contents to the temp file
		try (FileOutputStream out = new FileOutputStream(tempFile)) {
			byte[] buffer = new byte[8192];
			int read;
			while ((read = input.read(buffer)) != -1) {
				out.write(buffer, 0, read);
			}
		}

		input.close();

		return tempFile.getAbsolutePath();
	}

}
