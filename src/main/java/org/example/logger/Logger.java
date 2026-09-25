package org.example.logger;

public final class Logger {
    private Logger() {
    }

    public static void info(String source, String message) {
        aquality.selenium.core.logging.Logger.getInstance().info("%s :: %s".formatted(source, message)) ;
    }
}
