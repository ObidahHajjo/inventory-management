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
import fr.greta.models.Site;


/**
 * The {@code GUIAddOrder} class provides a graphical user interface (GUI) for creating
 * a new {@link Order} within a {@link Site}. It leverages the {@link Formulaire}
 * framework to collect and validate user input such as the order number,
 * client name, and selected products.
 * <p>
 * Upon submission, the class validates input, checks stock levels, updates
 * product quantities if applicable, and registers the order into the current site.
 * </p>
 *
 * <h3>Features:</h3>
 * <ul>
 *     <li>Dynamic input form with validation and error display</li>
 *     <li>Product selection and per-product quantity prompt</li>
 *     <li>Automatic stock update for delivered products</li>
 *     <li>Visual feedback for success and error states</li>
 * </ul>
 *
 */
public class GUIAddOrder implements FormulaireInt {

    /**
     * Parent GUI component used for refreshing or displaying feedback.
     */
    private final GUISite formPP;

    /**
     * Reference to the current working site instance.
     */
    private final Site site = Main.getSite();

    /**
     * The main form container that handles UI elements and layout.
     */
    private final Formulaire form;

    /**
     * Order controller instance
     */
    private final OrderController orderController;

    /**
     * Constructs a new GUI interface for adding an order.
     *
     * @param formPP the parent {@link GUISite} instance that manages this form
     */
    public GUIAddOrder(GUISite formPP) {
        this.orderController = Main.getOrderController();
        this.formPP = formPP;

        Formulaire form = new Formulaire("Create new order", this, 600, 600);

        form.addPosition(20, 10);
        form.addTextField("CNAME", "Client Name : ", true, null, TextFieldStyle.DEFAULT, true);

        form.addList("PRODUCTS", "Products", true, site.getAllProducts(), 550, 200, true);

        form.addPosition(20, 25);
        form.addError();

        form.addPosition(20, 100);
        form.horizontal();
        form.addButton("SUBMIT", "Submit", "", ButtonStyle.SUBMIT);
        form.addPosition(100, 0);
        form.addButton("CANCEL", "Cancel", "", ButtonStyle.CANCEL);
        form.vertical();

        this.form = form;
        form.show();
    }

    /**
     * Handles button click events triggered by the {@link Formulaire}.
     * <p>
     * Dispatches events to the corresponding private methods.
     * </p>
     *
     * @param form the current form instance
     * @param nom  the identifier of the button that was clicked
     */
    @Override
    public void submit(Formulaire form, String nom) {
        switch (nom) {
            case "SUBMIT" -> orderController.add(form, formPP);
            case "CANCEL" -> form.close();
            default -> ShowMessage.show("Selection invalid!", true, form);
        }
    }
}
