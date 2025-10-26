package fr.greta;

import fr.greta.controllers.LoggerController;
import fr.greta.controllers.OrderController;
import fr.greta.controllers.ProductController;
import fr.greta.controllers.ReadBinaryFile;
import fr.greta.ihm.GUISite;
import fr.greta.models.Site;

import javax.swing.*;

/**
 * The {@code Main} class serves as the entry point for the Inventory Management application.
 * <p>
 * It is responsible for:
 * <ul>
 *     <li>Initializing the main {@link Site} instance representing the current site context.</li>
 *     <li>Providing singleton-like access to {@link OrderController} and {@link ProductController} instances.</li>
 *     <li>Loading product and order data from binary files using {@link ReadBinaryFile}.</li>
 *     <li>Launching the graphical user interface via {@link GUISite}.</li>
 * </ul>
 * <p>
 * This class follows a lazy initialization pattern for its core components
 * (site, order controller, product controller) to ensure that each is created
 * only when first accessed.
 * </p>
 *
 * @author [Your Name]
 * @version 1.0
 * @since 2025-10-11
 */
public class Main {

    /**
     * The main site instance representing the application's data context.
     * Lazily initialized when first accessed through {@link #getSite()}.
     */
    private static Site site;

    /**
     * The controller responsible for managing orders.
     * Lazily initialized when first accessed through {@link #getOrderController()}.
     */
    private static OrderController orderController;

    /**
     * The controller responsible for managing products.
     * Lazily initialized when first accessed through {@link #getProductController()}.
     */
    private static ProductController productController;

    /**
     * Returns the singleton instance of the {@link Site}.
     * <p>
     * If the site has not yet been created, a new instance will be initialized.
     * </p>
     *
     * @return the current {@link Site} instance
     */
    public static Site getSite() {
        if (site == null) {
            site = new Site(Site::runProductsTask, Site::runOrdersTask);
        }
        return site;
    }

    /**
     * Set the instance of the site
     */
    public static void setSite(Site site) {
        Main.site = site;
    }

    /**
     * Returns the singleton instance of the {@link OrderController}.
     * <p>
     * If the controller has not yet been created, a new instance will be initialized.
     * </p>
     *
     * @return the current {@link OrderController} instance
     */
    public static OrderController getOrderController() {
        if (orderController == null) {
            orderController = new OrderController();
        }
        return orderController;
    }

    /**
     * Returns the singleton instance of the {@link ProductController}.
     * <p>
     * If the controller has not yet been created, a new instance will be initialized.
     * </p>
     *
     * @return the current {@link ProductController} instance
     */
    public static ProductController getProductController() {
        if (productController == null) {
            productController = new ProductController();
        }
        return productController;
    }

    /**
     * The main entry point of the application.
     * <p>
     * This method loads serialized product and order data from binary files
     * and then launches the graphical user interface.
     * </p>
     * <p>
     * If an error occurs while reading the data files, an error message dialog
     * is displayed to the user.
     * </p>
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        try {
            ReadBinaryFile.readOrders("data/orders.dat");
            ReadBinaryFile.readProducts("data/products.dat");
            LoggerController.info("Data charged successfully");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            LoggerController.error(e.getMessage());
        }

        new GUISite();
    }
}
