package org.example.utils;

import org.example.data.ConfigManager;
import org.example.logger.Logger;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.nio.file.Files;
import java.nio.file.Path;

public final class FileDialogUtils {
    private static final String LOG_NAME = "FileDialogUtils";

    private FileDialogUtils() {
    }

    public static void selectFile(Path path) {
        Logger.info(LOG_NAME, "Selecting File: %s".formatted(path.toString()));
        if (!Files.isRegularFile(path)) {
            throw new IllegalArgumentException(
                    "File not found: %s".formatted(path));
        }

        try {
            Robot robot = new Robot();

            StringSelection selection =
                    new StringSelection(path.toAbsolutePath().toString());

            Toolkit.getDefaultToolkit()
                    .getSystemClipboard()
                    .setContents(selection, null);

            robot.delay(ConfigManager.getInstance()
                    .getCustomConfigSchema().robotTimeout());

            robot.keyPress(java.awt.event.KeyEvent.VK_CONTROL);
            robot.keyPress(java.awt.event.KeyEvent.VK_V);
            robot.keyRelease(java.awt.event.KeyEvent.VK_V);
            robot.keyRelease(java.awt.event.KeyEvent.VK_CONTROL);

            robot.waitForIdle();
            robot.delay(ConfigManager.getInstance()
                    .getCustomConfigSchema().robotTimeout());

            robot.keyPress(java.awt.event.KeyEvent.VK_ENTER);
            robot.keyRelease(java.awt.event.KeyEvent.VK_ENTER);

        } catch (AWTException e) {
            throw new IllegalStateException(
                    "Failed to initialize file dialog automation", e);
        }
    }
}
