package fr.greta.ihm.productsIHMs;

import fr.greta.Main;
import fr.greta.controllers.ProductController;
import fr.greta.helpers.ShowMessage;
import fr.greta.ihm.Formulaire;
import fr.greta.ihm.FormulaireInt;
import fr.greta.ihm.GUISite;
import fr.greta.ihm.styles.ButtonStyle;
import fr.greta.ihm.styles.TextFieldStyle;
import fr.greta.ihm.styles.TextZoneStyle;
import fr.greta.models.Product;
import fr.greta.models.Site;

/**
 * The {@code GUIAddProduct} class provides a graphical interface that allows users to add
 * a new {@link Product} to the {@link Site}'s inventory. It uses the {@link Formulaire} system
 * to generate a structured form with fields for all product attributes such as reference,
 * name, description, price, and quantity.
 *
 * <p>
 * The form validates all user input before creating a {@link Product} object and registering
 * it in the current site’s inventory. It also ensures that product references to remain unique
 * and provides real-time error feedback for invalid input.
 * </p>
 *
 * <h3>Main Features:</h3>
 * <ul>
 *     <li>Displays an input form for all product details</li>
 *     <li>Performs input validation (non-empty, numeric, and positive values)</li>
 *     <li>Prevents duplicate product references</li>
 *     <li>Integrates seamlessly with {@link GUISite} for UI refresh and success display</li>
 * </ul>
 *
 * @see Product
 * @see Site
 * @see Formulaire
 * @see GUISite
 *
 */
public class GUIAddProduct implements FormulaireInt {

    /**
     * Reference to the parent {@link GUISite} interface for UI updates and notifications.
     */
    private final GUISite formPP;

    /**
     * Reference to the {@link Site} singleton instance containing all products.
     */
    private final Site site = Main.getSite();

    /**
     * The {@link ProductController} instance
     */
    private final ProductController productController;

    /**
     * Constructs and displays the product creation form.
     * <p>
     * The form includes text fields for product reference, name, price, quantity,
     * and a text zone for the description. It also provides Submit and Cancel buttons.
     * </p>
     *
     * @param formPP the parent {@link GUISite} interface used to refresh product listings
     *               and display status messages upon form submission
     */
    public GUIAddProduct(GUISite formPP) {
        this.formPP = formPP;
        this.productController = Main.getProductController();

        Formulaire form = new Formulaire("Add new Product", this, 600, 550);

        form.addPosition(20, 10);
        form.addTextField("NAME", "Name : ", true, null, TextFieldStyle.DEFAULT, true);
        form.addTextField("PRICE", "Price : ", true, null, TextFieldStyle.DEFAULT, true);
        form.addTextField("QUANTITY", "Quantity : ", true, null, TextFieldStyle.DEFAULT, true);
        form.addTextZone("DESCRIPTION", "Description", TextZoneStyle.DEFAULT, 400, 200);

        form.addPosition(20, 25);
        form.addError();

        form.addPosition(20, 100);
        form.horizontal();
        form.addButton("SUBMIT", "Submit", "", ButtonStyle.SUBMIT);
        form.addPosition(100, 0);
        form.addButton("CANCEL", "Cancel", "", ButtonStyle.CANCEL);

        form.vertical();
        form.show();
    }

    /**
     * Handles form events triggered by button actions.
     * <ul>
     *     <li>{@code SUBMIT} — validates and submits the form to create a new product</li>
     *     <li>{@code CANCEL} — closes the form without saving</li>
     * </ul>
     *
     * @param form the {@link Formulaire} instance on which the action occurred
     * @param nom  the identifier of the clicked button
     */
    @Override
    public void submit(Formulaire form, String nom) {
        switch (nom) {
            case "SUBMIT" -> productController.add(form, formPP);
            case "CANCEL" -> form.close();
            default -> ShowMessage.show("Selection invalid!", true, form);
        }
    }

}
