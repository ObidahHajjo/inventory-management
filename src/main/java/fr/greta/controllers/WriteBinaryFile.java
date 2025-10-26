package fr.greta.controllers;

import fr.greta.models.Order;
import fr.greta.models.Product;

import java.io.*;
import java.util.Map;

/**
 * Handles writing {@link Product} and {@link Order} objects to binary files.
 * <p>
 * Products are serialized into "data/products.dat" and orders into "data/orders.dat".
 * The class automatically creates the "data" directory if it does not exist.
 * </p>
 */
public class WriteBinaryFile {

    /**
     * Writes a map of products to a binary file "data/products.dat".
     *
     * @param list map of product references to {@link Product} objects
     * @throws IOException if an I/O error occurs while writing the file
     */
    public static void writeProducts(Map<String, Product> list) throws IOException {
        File rep = new File("data");
        rep.mkdir();
        String nomFichierSortie = "data" + File.separator + "products.dat";
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomFichierSortie))) {
            oos.writeObject(list);
        }
    }

    /**
     * Writes a map of orders to a binary file "data/orders.dat".
     *
     * @param list map of order numbers to {@link Order} objects
     * @throws IOException if an I/O error occurs while writing the file
     */
    public static void writeOrders(Map<String, Order> list) throws IOException {
        File rep = new File("data");
        rep.mkdir();
        String nomFichierSortie = "data" + File.separator + "orders.dat";
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomFichierSortie))) {
            oos.writeObject(list);
        }
    }
}
