/**
 * Opens terminal and executes Main.java based on the current file path
 * Operates on Windows and macOS
**/

//=== IMPORTED MODULES ===\\
import java.io.*;
import java.nio.file.FileSystems;

//=== CLASS ===\\
public class Initial {
	//=== MAIN FUNCTION ===\\
	public static void main(String[] args) {
		try {
			// get the file path and system's folder separator
			String currPath = System.getProperty("user.dir");
			String separator = FileSystems.getDefault().getSeparator();

			// create processBuilder and check OS
			ProcessBuilder processBuilder = new ProcessBuilder();
			if (System.getProperty("os.name").toLowerCase().contains("win")) {
				// create "folder path" Strings
				String classPath = currPath + separator + "out" + separator + "production" + separator + "control_your_variables";
				// create command with arguments
				processBuilder.command("cmd", "/C", "start cmd.exe -ArgumentList \"/k java -cp \\\"" + classPath + ";lib" + separator + "*\\\" Main\"");
			}
			else if (System.getProperty("os.name").toLowerCase().contains("mac")) {
				// create "folder path" Strings
				String classPath = currPath + separator + "out" + separator + "production" + separator + "control_your_variables";
				// create AppleScript to open Terminal and run Java command
				String appleScript = "tell application \"Terminal\"\n" +
					"    do script \"cd '" + currPath + "' && java -cp '" + classPath + ":lib/*' Main\"\n" +
					"end tell";
				processBuilder.command("osascript", "-e", appleScript);
			}
			// execute commands in terminal
			processBuilder.start();
		}
		catch (IOException e) {
			try (BufferedWriter writer = new BufferedWriter(new FileWriter("error.txt"))) {
				writer.write("an error occurred when starting the application");
				writer.newLine();
				writer.write(e.getMessage());
				for (StackTraceElement stackItem : e.getStackTrace()) {
					writer.write(stackItem.toString());
				}
			} catch (IOException exception) {
				assert true;
			}
		}
	}
}
