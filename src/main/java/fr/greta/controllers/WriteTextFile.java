package fr.greta.controllers;

import fr.greta.Main;
import fr.greta.helpers.ParseLocalDateToString;
import fr.greta.models.Order;
import fr.greta.models.Product;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Handles writing {@link Product} and {@link Order} objects to human-readable text files.
 * <p>
 * Provides methods to create backups and write orders to text files in the "text" directory.
 * The class automatically creates the "text" directory if it does not exist.
 * </p>
 */
public class WriteTextFile {

    /**
     * Writes all delivered orders to a text file "text/orders.txt".
     * <p>
     * Each line contains:
     * Order info + client name + product reference and quantity.
     * </p>
     *
     * @throws IOException if an I/O error occurs while writing the file
     */
    public static void writeOrders() throws IllegalArgumentException,IOException {
        File dir = new File("text");
        dir.mkdir();

        String fullFileName = dir.getAbsolutePath() + File.separator + "orders.txt";

        try (PrintWriter write = new PrintWriter(new BufferedWriter(new FileWriter(fullFileName)))) {
            StringBuilder sb = new StringBuilder();
            Map<String, Order> orders = Main.getSite().getOrders();
            if(orders.isEmpty())
                throw new IllegalArgumentException("Orders list is empty and can not write empty file");
            for (Map.Entry<String, Order> entry : orders.entrySet()) {
                if (entry.getValue().isDelivered()) {
                    for (Map.Entry<Product, Integer> productEntry : entry.getValue().getProducts().entrySet()) {
                        sb.append(entry.getValue().getNumber())
                                .append(";")
                                .append(ParseLocalDateToString.parse(entry.getValue().getCreationDate()))
                                .append(";")
                                .append(entry.getValue().getClientName())
                                .append(";")
                                .append(productEntry.getKey().getReference())
                                .append("=")
                                .append(productEntry.getValue())
                                .append("\n");
                    }
                }
            }

            write.println(sb.toString());
        }
    }

    /**
     * Writes backup files for all orders and products.
     * <p>
     * Creates "text/ordersBackup.txt" and "text/productsBackup.txt" with all data in human-readable format.
     * Each line contains order or product info separated by semicolons.
     * </p>
     *
     * @throws IOException if an I/O error occurs while writing the files
     */
    public static void writeBackup() throws IOException {
        Map<String, Order> orders = Main.getSite().getOrders();
        Map<String, Product> products = Main.getSite().getProducts();

        if(orders.isEmpty())
            throw new IllegalArgumentException("Orders list is empty and can not write empty file");
        if(products.isEmpty())
            throw new IllegalArgumentException("Products list is empty and can not write empty file");

        File dir = new File("text");
        dir.mkdir();

        // Write orders backup
        String fullOrdersFileName = dir.getAbsolutePath() + File.separator + "ordersBackup.txt";
        try (PrintWriter write = new PrintWriter(new BufferedWriter(new FileWriter(fullOrdersFileName)))) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, Order> entry : orders.entrySet()) {
                for (Map.Entry<Product, Integer> productEntry : entry.getValue().getProducts().entrySet()) {
                    sb.append(entry.getValue().getNumber())
                            .append(";")
                            .append(ParseLocalDateToString.parse(entry.getValue().getCreationDate()))
                            .append(";")
                            .append(entry.getValue().getClientName())
                            .append(";")
                            .append(productEntry.getKey().getReference())
                            .append("=")
                            .append(productEntry.getValue())
                            .append("\n");
                }
            }
            write.println(sb.toString());
        }

        // Write products backup
        String fullProductsFileName = dir.getAbsolutePath() + File.separator + "productsBackup.txt";
        try (PrintWriter write = new PrintWriter(new BufferedWriter(new FileWriter(fullProductsFileName)))) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, Product> entry : products.entrySet()) {
                sb.append(entry.getKey())
                        .append(";")
                        .append(entry.getValue().getName())
                        .append(";")
                        .append(entry.getValue().getDescription())
                        .append(";")
                        .append(entry.getValue().getPrice())
                        .append(";")
                        .append(entry.getValue().getQuantity())
                        .append("\n");
            }
            write.println(sb.toString());
        }
    }
}
