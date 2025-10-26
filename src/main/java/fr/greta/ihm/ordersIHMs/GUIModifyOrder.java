package fr.greta.ihm.ordersIHMs;

import fr.greta.Main;
import fr.greta.controllers.OrderController;
import fr.greta.helpers.ShowMessage;
import fr.greta.ihm.Formulaire;
import fr.greta.ihm.FormulaireInt;
import fr.greta.ihm.GUISite;
import fr.greta.ihm.styles.ButtonStyle;
import fr.greta.ihm.styles.TextFieldStyle;
import fr.greta.models.Order;
import fr.greta.models.Product;
import fr.greta.models.Site;

import javax.swing.*;

/**
 * The {@code GUIModifyOrder} class provides a graphical interface for editing
 * an existing {@link Order} in the system. It allows users to modify client details,
 * manage the list of ordered products, and persist the updates to the {@link Site}.
 * <p>
 * This class uses the {@link Formulaire} framework for user interface layout and
 * event handling, and provides real-time feedback via success and error messages.
 * </p>
 *
 * <h3>Main Features:</h3>
 * <ul>
 *     <li>Modify client name for an existing order</li>
 *     <li>Add or remove products from an order</li>
 *     <li>Save modifications directly to the data model</li>
 *     <li>Visual feedback for user actions</li>
 * </ul>
 *
 */
public class GUIModifyOrder implements FormulaireInt {

    /**
     * Parent GUI site form for refreshing and displaying messages.
     */
    private final GUISite formPP;

    /**
     * The current {@link Site} instance used to access and update orders.
     */
    private final Site site = Main.getSite();

    /**
     * The {@link Order} object currently being modified.
     */
    private Order order;

    /**
     * The local form interface used for layout and user interaction.
     */
    private final Formulaire form;

    /**
     * Order controller instance
     */
    private final OrderController orderController;

    /**
     * Constructs a new modification form for an existing order.
     *
     * @param formPP the parent {@link GUISite} instance used to refresh and show feedback
     * @param order  the {@link Order} to be modified
     */
    public GUIModifyOrder(GUISite formPP, Order order) {
        this.formPP = formPP;
        this.order = order;
        this.orderController = Main.getOrderController();

        Formulaire form = new Formulaire("Modify order", this, 600, 600);

        form.addPosition(20, 10);
        form.addTextField("NUMBER", "Number : ", false, order.getNumber(), TextFieldStyle.RED, true);
        form.addTextField("CNAME", "Client Name : ", true, order.getClientName(), TextFieldStyle.DEFAULT, true);
        form.addList("PRODUCTS", "Products", true, order.getProducts().keySet(), 550, 200, true);

        form.addPosition(50, 0);
        form.horizontal();
        form.addButton("ADD_PRODUCTS", "Add Products", "Add products", ButtonStyle.ADD);
        form.addPosition(100, 0);
        form.addButton("REMOVE_PRODUCT", "Remove Product", "Remove product", ButtonStyle.REMOVE);

        form.nextLine(0);
        form.vertical();
        form.addPosition(20, 25);
        form.addError();

        form.addPosition(50, 100);
        form.horizontal();
        form.addButton("SUBMIT", "Submit", "", ButtonStyle.SUBMIT);
        form.addPosition(100, 0);
        form.addButton("CANCEL", "Cancel", "", ButtonStyle.CANCEL);

        form.vertical();
        this.form = form;
        form.show();
    }

    /**
     * Handles user interactions and button events triggered from the form.
     * Dispatches actions based on button identifiers such as SUBMIT, ADD_PRODUCTS, etc.
     *
     * @param form the current {@link Formulaire} instance
     * @param nom  the name of the triggered button
     */
    @Override
    public void submit(Formulaire form, String nom) {
        switch (nom) {
            case "SUBMIT" -> orderController.modifiy(order, form, formPP);
            case "ADD_PRODUCTS" -> new GUIModifyOrderAddProducts(this, order);
            case "REMOVE_PRODUCT" -> orderController.removeProductFromOrder(order, form);
            case "CANCEL" -> form.close();
            default -> ShowMessage.show("Selection invalid!", true,form);
        }
    }

    /**
     * Returns the current {@link Formulaire} instance used by this GUI.
     *
     * @return the {@link Formulaire} instance
     */
    public Formulaire getForm() {
        return form;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}
