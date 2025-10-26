package fr.greta.ihm.ordersIHMs;

import fr.greta.Main;
import fr.greta.controllers.OrderController;
import fr.greta.helpers.ShowMessage;
import fr.greta.ihm.Formulaire;
import fr.greta.ihm.FormulaireInt;
import fr.greta.ihm.styles.ButtonStyle;
import fr.greta.models.Order;
import fr.greta.models.Product;
import fr.greta.models.Site;

import javax.swing.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * The {@code GUIModifyOrderAddProducts} class provides a graphical interface for adding
 * new {@link Product} items to an existing {@link Order}. It extends the functionality of
 * {@link GUIModifyOrder} by allowing the user to select additional products from the
 * site inventory, specify quantities, and update the order accordingly.
 *
 * <p>
 * This class uses the {@link Formulaire} UI framework for rendering interactive forms
 * and managing user actions, ensuring a consistent user experience across all IHM modules.
 * </p>
 *
 * <h3>Main Features:</h3>
 * <ul>
 *     <li>Displays all available products not already included in the order</li>
 *     <li>Allows multi-selection and quantity entry for each product</li>
 *     <li>Automatically updates product stock levels and order content</li>
 *     <li>Provides error handling and visual feedback</li>
 * </ul>
 *
 * @see GUIModifyOrder
 * @see Formulaire
 * @see Product
 * @see Order
 * @see Site
 *
 */
public class GUIModifyOrderAddProducts implements FormulaireInt {

    /**
     * The parent modification form responsible for managing the main order interface.
     */
    private final GUIModifyOrder formPP;

    /**
     * Reference to the current {@link Site}, used to access and update inventory data.
     */
    private final Site site = Main.getSite();

    /**
     * The order currently being modified.
     */
    private final Order order;

    /**
     * The {@link Formulaire} instance representing the current GUI form.
     */
    private final Formulaire form;

    /**
     * Order controller instance
     */
    private final OrderController orderController;

    /**
     * Constructs and displays a new form for adding products to an existing order.
     * <p>
     * The interface filters out products already present in the order, allowing
     * only new products to be added. Each selected product will prompt for a quantity.
     * </p>
     *
     * @param formPP the parent {@link GUIModifyOrder} form used for refreshing and status display
     * @param order  the {@link Order} instance to which new products will be added
     */
    public GUIModifyOrderAddProducts(GUIModifyOrder formPP, Order order) {
        this.formPP = formPP;
        this.order = order;
        this.orderController = Main.getOrderController();

        Map<String, Product> products = site.getProducts().values().stream()
                .filter(product -> order.getProducts().entrySet().stream()
                        .noneMatch(p -> p.getKey().getReference().equals(product.getReference())))
                .collect(Collectors.toMap(Product::getReference, product -> product));

        Formulaire form = new Formulaire(
                "Add products to order : " + order.getNumber().toUpperCase(),
                this, 600, 600
        );

        form.addPosition(20, 10);
        form.addList("PRODUCTS", "Products", true, products, 550, 200, true);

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
     * Handles user input and dispatches actions based on which button is clicked.
     * <p>
     * Supported actions:
     * <ul>
     *     <li>{@code SUBMIT} — validate and add selected products to the order</li>
     *     <li>{@code CANCEL} — close the form without saving</li>
     * </ul>
     * </p>
     *
     * @param form the {@link Formulaire} instance that triggered the action
     * @param nom  the name or identifier of the button clicked
     */
    @Override
    public void submit(Formulaire form, String nom) {
        switch (nom) {
            case "SUBMIT" -> orderController.addProductsToOrder(order, form, formPP);
            case "CANCEL" -> form.close();
            default -> ShowMessage.show("Selection invalid!", true, form);
        }
    }
}
