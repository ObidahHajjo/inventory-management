package fr.greta.controllers;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class IdsGenerator {

    private static final String FILE_PATH = "data/ids.properties";
    private static final String ORDER_KEY = "lastOrderId";
    private static final String PRODUCT_KEY = "lastProductId";

    private static int lastOrderId = 0;
    private static int lastProductId = 0;
    private static boolean testMode = false;

    static {
        loadIds();
    }

    /**
     * Loads the last IDs from the file.
     */
    private static void loadIds() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                saveIds(); // create file with 0 ids
            }
            Properties props = new Properties();
            try (FileInputStream fis = new FileInputStream(file)) {
                props.load(fis);
            }
            lastOrderId = Integer.parseInt(props.getProperty(ORDER_KEY, "0"));
            lastProductId = Integer.parseInt(props.getProperty(PRODUCT_KEY, "0"));
        } catch (IOException e) {
            e.printStackTrace();
            LoggerController.error(e.getMessage());
        }
    }

    /**
     * Saves the current IDs to the file.
     */
    private static void saveIds() {
        if (testMode) return;
        try {
            Properties props = new Properties();
            props.setProperty(ORDER_KEY, String.valueOf(lastOrderId));
            props.setProperty(PRODUCT_KEY, String.valueOf(lastProductId));
            try (FileOutputStream fos = new FileOutputStream(FILE_PATH)) {
                props.store(fos, "Last IDs for Orders and Products");
            }
        } catch (IOException e) {
            e.printStackTrace();LoggerController.error(e.getMessage());
        }
    }

    /**
     * Gets the next order number in the format ORD-00001.
     * @return unique order number
     */
    public static synchronized String nextOrderId() {
        lastOrderId++;
        saveIds();
        return String.format("ORD-%05d", lastOrderId);
    }

    /**
     * Gets the next product reference in the format PRD-0001.
     * @return unique product reference
     */
    public static synchronized String nextProductId() {
        lastProductId++;
        saveIds();
        return String.format("PRD-%04d", lastProductId);
    }

    /**
     * Returns the last order ID used (without incrementing).
     */
    public static synchronized int getLastOrderId() {
        return lastOrderId;
    }

    /**
     * Returns the last product ID used (without incrementing).
     */
    public static synchronized int getLastProductId() {
        return lastProductId;
    }

    public static void setTestMode(boolean enabled) {
        testMode = enabled;
    }

    public static synchronized void resetForTests() {
        lastOrderId = 0;
        lastProductId = 0;
    }

}
