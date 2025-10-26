package fr.greta.ihm;

import fr.greta.Main;
import fr.greta.controllers.*;
import fr.greta.helpers.ShowMessage;
import fr.greta.ihm.ordersIHMs.GUIAddOrder;
import fr.greta.ihm.productsIHMs.GUIAddProduct;
import fr.greta.ihm.styles.ButtonStyle;
import fr.greta.ihm.styles.LabelStyle;
import fr.greta.ihm.styles.TextFieldStyle;
import fr.greta.models.Order;
import fr.greta.models.Product;
import fr.greta.models.Site;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * The {@code GUISite} class is the main graphical user interface (GUI)
 * for managing a {@link Site}, including its {@link Product}s and {@link Order}s.
 * <p>
 * It provides functionalities for:
 * <ul>
 *     <li>Adding, modifying, and removing products and orders</li>
 *     <li>Delivering orders</li>
 *     <li>Sending summary emails</li>
 *     <li>Creating backup files</li>
 *     <li>Searching and refreshing displayed data</li>
 * </ul>
 * <p>
 * This class implements the {@link FormulaireInt} interface and uses
 * a {@link Formulaire} object for constructing the interactive GUI.
 * <p>
 * The GUI displays total sales, lists of products and orders, and provides
 * status messages (success/error).
 */
public class GUISite implements FormulaireInt {

    /**
     * The main form container that handles UI elements and layout.
     */
    private final Formulaire form;

    /**
     * A map of all available products in the site.
     */
    public Map<String, Product> productsList;

    /**
     * A map of all available orders in the site.
     */
    public Map<String, Order> ordersList;

    /**
     * Order controller instance
     */
    private final OrderController orderController;

    /**
     * The {@link ProductController} instance
     */
    private final ProductController productController;

    /**
     * Constructs the {@code GUISite} graphical interface.
     * <p>
     * Initializes the form layout, adds buttons, search bar, lists,
     * and attaches listeners for interactive elements.
     * It also computes the total sales from delivered orders and displays them.
     */
    public GUISite() {
        this.orderController = Main.getOrderController();
        this.productController = Main.getProductController();
        Site site = Main.getSite();
        this.productsList = site.getAllProducts();
        this.ordersList = site.getAllOrders();

        double totalSales = ordersList.values().stream()
                .filter(Order::isDelivered)
                .mapToDouble(order -> order.getProducts().entrySet().stream()
                        .mapToDouble(e -> e.getKey().getPrice() * e.getValue())
                        .sum()
                )
                .sum();
        Formulaire form = createForm(totalSales);
        this.form = form;
        form.show();
    }

    /**
     * Handles form submission based on the triggered button.
     *
     * @param form      the form instance
     * @param nomSubmit the name of the button that triggered the event
     */
    public void submit(Formulaire form, String nomSubmit) {
        switch (nomSubmit) {
            case "ALL" -> refresh();
            case "ADD_PRODUCT" -> new GUIAddProduct(this);
            case "REMOVE_PRODUCT" -> productController.remove(form, this);
            case "MODIFY_PRODUCT" -> productController.showModifyPage(form, this);
            case "CREATE_ORDER" -> new GUIAddOrder(this);
            case "MODIFY_ORDER" -> orderController.showModifyPage(form, this);
            case "REMOVE_ORDER" -> orderController.remove(form, this);
            case "DELIVER" -> orderController.deliver(form, this);
            case "EMAIL" -> SendEmailController.sendEmail(form);
            case "BACKUP" -> BackupController.createBackup(form);
            case "FTP" -> SendFTPController.sendFTP(form);
            case "EXIT" -> form.close();
            default -> ShowMessage.show("Function " + nomSubmit + " does not exist!", true, form);
        }
    }

    /**
     * Refreshes the products and orders lists displayed in the form.
     */
    public void refresh() {
        try {

            if (ordersList == null || ordersList.isEmpty())
                form.setValue("ORDERS", "No orders found");
            else {
                double totalSales = ordersList.values().stream()
                        .filter(Order::isDelivered)
                        .mapToDouble(order -> order.getProducts().entrySet().stream()
                                .mapToDouble(e -> e.getKey().getPrice() * e.getValue())
                                .sum()
                        )
                        .sum();
                form.setValue("TSALES", "Total sales : " + totalSales + "€");
                form.setListData("ORDERS", ordersList);
            }

            if (productsList == null || productsList.isEmpty())
                form.setValue("PRODUCTS", "No products found");
            else form.setListData("PRODUCTS", productsList);
        } catch (Exception e) {
            ShowMessage.show("Error while refreshing!", true, form);
        }
    }

    /**
     * Returns the current form associated with this GUI.
     *
     * @return the {@link Formulaire} instance
     */
    public Formulaire getForm() {
        return form;
    }

    /**
     * Create new {@link Formulaire}
     *
     * @param totalSales the total sales of the delivered orders
     * @return the {@link Formulaire} created
     */
    private Formulaire createForm(double totalSales) {
        Formulaire form = new Formulaire("Inventory", this, 0, 0);

        // UI setup and layout configuration
        form.setPosition(20, 20);
        form.horizontal();

        form.addButton("ADD_PRODUCT", "Add Product", "Add Product", ButtonStyle.ADD);
        form.addPosition(100, 0);
        form.addButton("MODIFY_PRODUCT", "Modify Product", "Modify Product", ButtonStyle.MODIFY);
        form.addPosition(100, 0);
        form.addButton("REMOVE_PRODUCT", "Remove Product", "Remove Product", ButtonStyle.REMOVE);
        form.addPosition(100, 0);

        form.nextLine(20);
        form.addPosition(0, 50);
        form.horizontal();
        form.addButton("CREATE_ORDER", "Create an order", "Create an order", ButtonStyle.ADD);
        form.addPosition(100, 0);
        form.addButton("MODIFY_ORDER", "Modify Order", "Modify Order", ButtonStyle.MODIFY);
        form.addPosition(100, 0);
        form.addButton("REMOVE_ORDER", "Remove Order", "Remove Order", ButtonStyle.REMOVE);
        form.addPosition(100, 0);

        form.nextLine(20);
        form.addPosition(0, 50);
        form.horizontal();
        form.addButton("DELIVER", "Deliver Order", "Deliver Order", ButtonStyle.ADD);
        form.addPosition(100, 0);
        form.addButton("EMAIL", "Send email", "Send Email", ButtonStyle.ADD);
        form.addPosition(100, 0);
        form.addButton("BACKUP", "Create Backup", "Create Backup file", ButtonStyle.ADD);
        form.nextLine(20);
        form.addPosition(0, 50);
        form.addButton("FTP", "Send FTP",  "Send FTP", ButtonStyle.ADD);

        form.nextLine(20);
        form.addPosition(0, 100);
        form.addTextField("SEARCH", "Search a product", true, null, TextFieldStyle.DEFAULT, false);

        form.nextLine(20);
        form.addPosition(0, 50);
        form.addButton("ALL", "Refresh", "Refresh all data", ButtonStyle.DEFAULT);

        form.nextLine(20);
        form.addPosition(0, 100);
        form.addError();
        form.addSuccess();

        form.nextLine(20);
        form.addPosition(0, 50);
        form.addLabel("TSALES", "Total sales : " + totalSales + "€", LabelStyle.TITLE);

        form.vertical();

        form.setPosition(700, 0);
        form.addList(
                "PRODUCTS",
                "Products",
                true,
                productsList != null && !productsList.isEmpty() ? productsList : "No products found",
                800,
                350,
                false);

        form.addList(
                "ORDERS",
                "Orders",
                true,
                ordersList != null && !ordersList.isEmpty() ? ordersList : "No orders found",
                800,
                350,
                false);

        form.nextLine(20);
        form.vertical();
        form.addButton("EXIT", "Exit", "", ButtonStyle.EXIT);

        JTextField searchField = form.getComponent("SEARCH", JTextField.class);

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                updateDataList();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateDataList();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                updateDataList();
            }

            public void updateDataList() {
                String text = searchField.getText();
                Map<String, Product> produits = productsList.values().stream()
                        .filter(p -> p.getName().contains(text) || p.getDescription().contains(text) || p.getReference().contains(text))
                        .collect(Collectors.toMap(Product::getName, p -> p));
                form.setListData("PRODUCTS", produits);
            }
        });

        return form;
    }
}
