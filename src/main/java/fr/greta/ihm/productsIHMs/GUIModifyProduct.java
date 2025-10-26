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
 * The {@code GUIModifyProduct} class provides a graphical interface for modifying
 * an existing {@link Product} in the site's inventory. It allows editing fields such as
 * name, description, price, and quantity, while keeping the product reference immutable.
 *
 * <p>
 * This class uses the {@link Formulaire} component to build a structured user interface
 * for data entry and validation, and interacts with the {@link Site} to persist
 * the modifications. It is typically launched from the {@link GUISite} main interface.
 * </p>
 *
 * <h3>Main Features:</h3>
 * <ul>
 *     <li>Displays all product information with editable fields (except reference)</li>
 *     <li>Performs validation on user inputs</li>
 *     <li>Ensures numeric and positive values for price and quantity</li>
 *     <li>Updates product information in the central {@link Site} repository</li>
 * </ul>
 *
 * @see Product
 * @see Site
 * @see Formulaire
 * @see GUISite
 */
public class GUIModifyProduct implements FormulaireInt {

    /**
     * Reference to the parent {@link GUISite} interface for refreshing and displaying messages.
     */
    private final GUISite formPP;

    /**
     * The {@link Site} instance that contains all products.
     */
    private final Site site = Main.getSite();

    /**
     * The {@link Formulaire} used to display and manage the modification form.
     */
    private final Product product;

    /**
     * The {@link ProductController} instance
     */
    private final ProductController productController;

    /**
     * Constructs and displays the product modification form for a given product.
     * <p>
     * The form pre-fills existing product data and allows modification of all fields
     * except the reference, which is marked as read-only.
     * </p>
     *
     * @param formPP  the parent {@link GUISite} interface used for updates
     * @param product the {@link Product} instance to be modified
     */
    public GUIModifyProduct(GUISite formPP, Product product) {
        this.formPP = formPP;
        this.product = product;
        this.productController = Main.getProductController();

        Formulaire form = new Formulaire("Modify Product", this, 600, 550);

        form.addPosition(20, 10);
        form.addTextField("REFERENCE", "Reference : ", false, product.getReference(), TextFieldStyle.RED, true);
        form.addTextField("NAME", "Name : ", true, product.getName(), TextFieldStyle.DEFAULT, true);
        form.addTextField("PRICE", "Price : ", true, String.valueOf(product.getPrice()), TextFieldStyle.DEFAULT, true);
        form.addTextField("QUANTITY", "Quantity : ", true, String.valueOf(product.getQuantity()), TextFieldStyle.DEFAULT, true);
        form.addTextZone("DESCRIPTION", "Description", TextZoneStyle.DEFAULT, 400, 200);
        form.setValue("DESCRIPTION", product.getDescription());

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
     * Handles button click actions from the form.
     * <ul>
     *     <li>{@code SUBMIT} — Validates and applies product modifications</li>
     *     <li>{@code CANCEL} — Closes the form without saving</li>
     * </ul>
     *
     * @param form the current {@link Formulaire} instance
     * @param nom  the identifier of the triggered button
     */
    @Override
    public void submit(Formulaire form, String nom) {
        switch (nom) {
            case "SUBMIT" -> productController.modify(form,formPP,product);
            case "CANCEL" -> form.close();
            default -> ShowMessage.show("Selection invalid!", true, form);
        }
    }
}
