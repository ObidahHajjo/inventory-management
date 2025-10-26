package fr.greta.controllers;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class LoggerController {
    private static final Logger logger = Logger.getLogger(LoggerController.class.getName());
    private static FileHandler fileHandler;

    static {
        try {
            fileHandler = new FileHandler("app.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.setLevel(Level.ALL);
            fileHandler.setLevel(Level.ALL);
            logger.addHandler(fileHandler);
            logger.setUseParentHandlers(false);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void warning(String message) {
        logger.log(Level.WARNING, message);
    }
    public static void error(String message) {
        logger.log(Level.SEVERE, message);
    }
    public static void info(String message) {
        logger.log(Level.INFO, message);
    }
}
