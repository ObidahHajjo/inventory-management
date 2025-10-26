package fr.greta.services;

import fr.greta.models.Order;
import fr.greta.models.Product;
import fr.greta.models.Site;

import java.util.Map;

/**
 * Service responsible for handling business logic related to {@link Product} operations.
 * This class contains no UI logic and can be safely unit tested.
 */
public class ProductService {

    private final Site site;

    /**
     * Constructs the ProductService using the current {@link Site}.
     *
     * @param site the site instance where products and orders are stored.
     */
    public ProductService(Site site) {
        this.site = site;
    }

    /**
     * Creates and registers a new {@link Product} in the system.
     *
     * @param name        product name (non-empty)
     * @param description product description (non-empty)
     * @param price       product price (> 0)
     * @param quantity    product stock (>= 0)
     * @return the newly created product
     * @throws IllegalArgumentException if any validation rule fails
     */
    public Product addProduct(String name, String description, double price, int quantity) {
        validateProductFields(name, description, price, quantity);

        Product product = new Product(name, description, price, quantity);
        site.addProduct(product);
        return product;
    }

    /**
     * Applies modifications to an existing product.
     *
     * @param product     the product to modify
     * @param name        new product name
     * @param description new description
     * @param price       new price (> 0)
     * @param quantity    new quantity (>= 0)
     * @throws IllegalArgumentException if product is null or fields invalid
     */
    public void modifyProduct(Product product, String name, String description, double price, int quantity) {
        if (product == null)
            throw new IllegalArgumentException("Product is required.");

        validateProductFields(name, description, price, quantity);

        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setQuantity(quantity);

        site.modifyProduct(product);
    }

    /**
     * Deletes a product if it is not currently used in any existing orders.
     *
     * @param product the product to remove
     * @throws IllegalArgumentException if the product is null or used in an order
     */
    public void removeProduct(Product product) {
        if (product == null)
            throw new IllegalArgumentException("Product is required.");

        for (Map.Entry<String, Order> entry : site.getAllOrders().entrySet()) {
            if (entry.getValue().isProductUsed(product))
                throw new IllegalArgumentException("Product is used in an order and cannot be removed.");
        }

        site.removeProduct(product);
    }

    private void validateProductFields(String name, String description, double price, int quantity) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Product name is required.");
        if (description == null || description.isBlank())
            throw new IllegalArgumentException("Product description is required.");
        if (price <= 0)
            throw new IllegalArgumentException("Product price must be greater than zero.");
        if (quantity < 0)
            throw new IllegalArgumentException("Product quantity cannot be negative.");
    }
}
