package fr.greta.tasks;

import fr.greta.Main;
import fr.greta.controllers.LoggerController;
import fr.greta.controllers.WriteBinaryFile;
import fr.greta.controllers.WriteTextFile;
import fr.greta.helpers.ShowMessage;
import fr.greta.ihm.Formulaire;

import java.io.IOException;
import java.util.Map;

/**
 * Represents a set of background tasks for writing data to files.
 * <p>
 * Supports writing products and orders to binary files as well as writing backups and text-based orders.
 * Each task runs in its own thread for asynchronous execution.
 * </p>
 */
public class WriteFilesTask {

    /**
     * Task to write all orders to a binary file.
     */
    public static class writeOrderFileTask extends Thread {

        /**
         * Executes the task to write orders to a binary file.
         * <p>
         * Calls {@link WriteBinaryFile#writeOrders(Map)} with the current site's orders.
         * Exceptions are caught and printed to the console.
         * </p>
         */
        @Override
        public void run() {
            try {
                WriteBinaryFile.writeOrders(Main.getSite().getOrders());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * Task to write all products to a binary file.
     */
    public static class writeProductsFileTask extends Thread {

        /**
         * Executes the task to write products to a binary file.
         * <p>
         * Calls {@link WriteBinaryFile#writeProducts(Map)} with the current site's products.
         * Exceptions are caught and printed to the console.
         * </p>
         */
        @Override
        public void run() {
            try {
                WriteBinaryFile.writeProducts(Main.getSite().getProducts());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * Container for text-based file writing tasks.
     */
    public static class writeTextFile {

        private final Formulaire form;

        public writeTextFile(Formulaire form) {
            this.form = form;
        }

        /**
         * Task to create a backup file.
         */
        public class writeBackup extends Thread {

            /**
             * Executes the task to write a backup.
             * <p>
             * Calls {@link WriteTextFile#writeBackup()}.
             * Exceptions are caught and printed to the console.
             * </p>
             */
            @Override
            public void run() {
                try {
                    WriteTextFile.writeBackup();
                    ShowMessage.show("Backup created successfully", false,form);
                } catch (IOException | IllegalArgumentException e) {
                    ShowMessage.show(e.getMessage(), true, form);
                    LoggerController.error(e.getMessage());
                }
            }
        }

        /**
         * Task to write orders in text format.
         */
        public class writeOrders extends Thread {

            /**
             * Executes the task to write orders to a text file.
             * <p>
             * Calls {@link WriteTextFile#writeOrders()}.
             * Exceptions are caught and printed to the console.
             * </p>
             */
            @Override
            public void run() {
                try {
                    WriteTextFile.writeOrders();
                } catch (IOException | IllegalArgumentException e) {
                    ShowMessage.show(e.getMessage(), true, form);
                    LoggerController.error(e.getMessage());
                } catch (Exception e) {
                    e.printStackTrace();
                    LoggerController.error(e.getMessage());
                }
            }
        }
    }
}
