package fr.greta.models;

import fr.greta.controllers.IdsGenerator;

import java.io.Serializable;

/**
 * Represents a product in the inventory system.
 * <p>
 * A product has a unique reference, a name, a description, a price, and a quantity in stock.
 * It implements Serializable to allow saving/loading from persistent storage.
 * </p>
 */
public class Product implements Serializable {

    /**
     * Unique reference identifier for the product.
     */
    protected String reference;

    /**
     * Name of the product.
     */
    protected String name;

    /**
     * Description of the product.
     */
    protected String description;

    /**
     * Price of the product.
     */
    protected double price;

    /**
     * Quantity of the product available in stock.
     */
    protected int quantity;

    /**
     * Constructs a new product with the specified attributes.
     *
     * @param name        the name of the product
     * @param description the description of the product
     * @param price       the price of the product
     * @param quantity    the stock quantity of the product
     */
    public Product(String name, String description, double price, int quantity) {
        if (name == null || name.trim().isEmpty() || name.isBlank())
            throw new IllegalArgumentException("Product name is null or empty");
        if (description == null || description.trim().isEmpty() || description.isBlank())
            throw new IllegalArgumentException("Product name is null or empty");
        if (price <= 0)
            throw new IllegalArgumentException("Product price is negative");
        if (quantity <= 0)
            throw new IllegalArgumentException("Product quantity is negative");
        this.reference = IdsGenerator.nextProductId();
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }

    /**
     * Constructs a new product with the specified attributes.
     *
     * @param reference   the unique reference identifier
     * @param name        the name of the product
     * @param description the description of the product
     * @param price       the price of the product
     * @param quantity    the stock quantity of the product
     */
    public Product(String reference, String name, String description, double price, int quantity) {
        this(name, description, price, quantity);
        if (reference == null || reference.trim().isEmpty() || reference.isBlank())
            throw new IllegalArgumentException("Product reference is null or empty");
        this.reference = reference;
    }

    /**
     * Default constructor.
     * <p>
     * Useful for serialization or creating empty product instances.
     * </p>
     */
    public Product() {}

    /**
     * Returns the unique reference of the product.
     *
     * @return the product reference
     */
    public String getReference() {
        return reference;
    }

    /**
     * Sets the reference of the product.
     *
     * @param reference the product reference to set
     * @throws IllegalArgumentException if the {@value} is null or empty or blank
     */
    public void setReference(String reference) {
        if (reference == null || reference.trim().isEmpty() || reference.isBlank())
            throw new IllegalArgumentException("Product reference is null or empty");
        this.reference = reference;
    }

    /**
     * Returns the name of the product.
     *
     * @return the product name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the product.
     *
     * @param name the product name to set
     * @throws IllegalArgumentException if the {@value}  is null or empty or blank
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty() || name.isBlank())
            throw new IllegalArgumentException("Product name is null or empty");
        this.name = name;
    }

    /**
     * Returns the price of the product.
     *
     * @return the product price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the price of the product.
     *
     * @param price the product price to set
     * @throws IllegalArgumentException if the {@value}  is null or empty or blank
     */
    public void setPrice(double price) {
        if (price <= 0)
            throw new IllegalArgumentException("Product price must be positive");
        this.price = price;
    }

    /**
     * Returns the quantity of the product in stock.
     *
     * @return the stock quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity of the product in stock.
     *
     * @param quantity the stock quantity to set
     */
    public void setQuantity(int quantity) {
        if (quantity < 0)
            throw new IllegalArgumentException("Product quantity must be positive");
        this.quantity = quantity;
    }

    /**
     * Returns the description of the product.
     *
     * @return the product description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the product.
     *
     * @param description the product description to set
     * @throws IllegalArgumentException if the {@value}  is null or empty or blank
     */
    public void setDescription(String description) {
        if (description == null || description.trim().isEmpty() || description.isBlank())
            throw new IllegalArgumentException("Product description is null or empty");
        this.description = description;
    }

    /**
     * Returns an HTML-formatted string representing the product.
     * <p>
     * This string includes:
     * <ul>
     *     <li>Name (first letter capitalized)</li>
     *     <li>Description</li>
     *     <li>Price</li>
     *     <li>Stock quantity (color-coded: green if > 0, red if ≤ 0)</li>
     * </ul>
     * </p>
     *
     * @return HTML string representation of the product
     */
    @Override
    public String toString() {
        if (reference == null || reference.trim().isEmpty() || reference.isBlank())
            throw new IllegalArgumentException("Product reference is null or empty");
        if (name == null || name.trim().isEmpty() || name.isBlank())
            throw new IllegalArgumentException("Product name is null or empty");
        if (description == null || description.trim().isEmpty() || description.isBlank())
            throw new IllegalArgumentException("Product description is null or empty");
        if (price <= 0)
            throw new IllegalArgumentException("Product price must be positive");

        String color = quantity <= 0 ? "red" : "green";
        return "<html>" +
                "<body style='font-family: Arial, sans-serif; font-weight: bold; font-size: 9px; margin:10px 0;'>" +
                "<div style='display: inline-block;'>" +
                "<p>Reference: " + this.reference + "</p>" +
                "<p>Name : " + name.substring(0, 1).toUpperCase() + name.substring(1) + "</p>" +
                "<p>Description : " + description + "</p>" +
                "<p>Price : " + price + "</p>" +
                "<p style='color:" + color + "'> Stock Quantity : " + quantity + "</p>" +
                "</body></html>";
    }
}
