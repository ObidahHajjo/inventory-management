package fr.greta.controllers;

import fr.greta.Main;
import fr.greta.helpers.ShowMessage;
import fr.greta.ihm.Formulaire;
import fr.greta.ihm.GUISite;
import fr.greta.ihm.productsIHMs.GUIModifyProduct;
import fr.greta.models.Product;
import fr.greta.services.ProductService;

/**
 * UI controller responsible for handling product-related form actions.
 * Delegates business logic to {@link ProductService}.
 */
public class ProductController {

    private final ProductService service;

    /**
     * Constructs the controller and links it to the global site instance.
     */
    public ProductController() {
        this.service = new ProductService(Main.getSite());
    }

    /**
     * Handles product creation triggered from the UI form.
     *
     * @param form   the form instance providing field input
     * @param formPP the parent GUI class instance
     */
    public void add(Formulaire form, GUISite formPP) {
        try {
            String name = form.getValue("NAME");
            String description = form.getValue("DESCRIPTION");
            double price = Double.parseDouble(form.getValue("PRICE"));
            int quantity = Integer.parseInt(form.getValue("QUANTITY"));

            Product product = service.addProduct(name, description, price, quantity);
            formPP.productsList.put(product.getReference(), product);

            form.close();
            formPP.refresh();
            ShowMessage.show("Product added successfully", false, form);

        } catch (Exception e) {
            ShowMessage.show(e.getMessage(), true, form);
        }
    }

    /**
     * Opens UI to modify a selected product.
     *
     * @param form   the form instance providing field input
     * @param formPP the parent GUI class instance
     */
    public void showModifyPage(Formulaire form, GUISite formPP) {
        try {
            Product p = form.getSelectedValue("PRODUCTS");
            if (p == null)
                throw new IllegalArgumentException("Please select a product to modify.");

            new GUIModifyProduct(formPP, p);

        } catch (Exception e) {
            ShowMessage.show(e.getMessage(), true, form);
        }
    }

    /**
     * Applies changes to a product from the UI form.
     *
     * @param form   the form instance providing field input
     * @param formPP the parent GUI class instance
     * @param product the selected product to be modified
     */
    public void modify(Formulaire form, GUISite formPP, Product product) {
        try {
            String name = form.getValue("NAME");
            String description = form.getValue("DESCRIPTION");
            double price = Double.parseDouble(form.getValue("PRICE"));
            int quantity = Integer.parseInt(form.getValue("QUANTITY"));

            service.modifyProduct(product, name, description, price, quantity);
            formPP.refresh();
            form.close();

            ShowMessage.show("Product modified successfully", false, formPP.getForm());

        } catch (Exception e) {
            ShowMessage.show(e.getMessage(), true, form);
        }
    }

    /**
     * Removes a product from the site inventory if allowed.
     *
     * @param form   the form instance providing field input
     * @param formPP the parent GUI class instance
     */
    public void remove(Formulaire form, GUISite formPP) {
        try {
            Product p = form.getSelectedValue("PRODUCTS");
            service.removeProduct(p);

            formPP.productsList.remove(p.getReference());
            formPP.refresh();
            ShowMessage.show("Product removed successfully", false, form);

        } catch (Exception e) {
            ShowMessage.show(e.getMessage(), true, form);
        }
    }
}
