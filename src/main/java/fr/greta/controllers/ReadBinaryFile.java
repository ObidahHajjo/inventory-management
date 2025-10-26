package fr.greta.controllers;

import fr.greta.Main;
import fr.greta.models.Order;
import fr.greta.models.Product;
import org.apache.maven.plugin.logging.Log;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Handles reading products and orders from binary files.
 * <p>
 * Provides methods to load serialized {@link Product} and {@link Order} objects
 * into the application's site instance.
 * </p>
 */
public class ReadBinaryFile {

    /**
     * Reads products from the given binary file path and updates the site inventory.
     *
     * @param mediaFilePath path to the products binary file
     */
    public static void readProducts(String mediaFilePath) throws IOException, ClassNotFoundException {
        if (!checkFile(mediaFilePath)) {
            System.out.println("File :" + mediaFilePath + " not found!");
            LoggerController.error("File :" + mediaFilePath + " not found!");
            return;
        }
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(mediaFilePath));
        Object data = ois.readObject();
        Map<String, Product> list = null;

        if (data instanceof Map<?, ?> rawMap) {
            Map<String, Product> validated = new HashMap<>();
            for (Map.Entry<?, ?> entry : rawMap.entrySet()) {
                if (entry.getKey() instanceof String key && entry.getValue() instanceof Product product) {
                    validated.put(key, product);
                }
            }
            list = validated;
        }

        if (list == null) {
            System.out.println("No products found!");
            Main.getSite().setProducts(new HashMap<>());
            return;
        }
        Main.getSite().setProducts(list);
    }

    /**
     * Reads orders from the given binary file path and updates the site's order list.
     *
     * @param emprunterFilePath path to the orders binary file
     */
    public static void readOrders(String emprunterFilePath) throws IOException, ClassNotFoundException {
        if (!checkFile(emprunterFilePath)) {
            System.out.println("File :" + emprunterFilePath + " not found!");
            LoggerController.error("File :" + emprunterFilePath + " not found!");
            return;
        }

        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(emprunterFilePath));
        Object data = ois.readObject();
        Map<String, Order> list = null;

        if (data instanceof Map<?, ?> rawMap) {
            Map<String, Order> validated = new HashMap<>();
            for (Map.Entry<?, ?> entry : rawMap.entrySet()) {
                if (entry.getKey() instanceof String key && entry.getValue() instanceof Order order) {
                    validated.put(key, order);
                }
            }
            list = validated;
        }

        if (list == null) {
            System.out.println("No orders found!");
            Main.getSite().setOrders(new HashMap<>());
            return;
        }

        Main.getSite().setOrders(list);
    }

    /**
     * Checks if a file exists at the given path.
     *
     * @param nomFichier path to the file
     * @return true if the file exists, false otherwise
     */
    public static boolean checkFile(String nomFichier) {
        File file = new File(nomFichier);
        return file.exists();
    }
}
