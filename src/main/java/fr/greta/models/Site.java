package fr.greta.models;

import fr.greta.controllers.IdsGenerator;
import fr.greta.helpers.ShowMessage;
import fr.greta.tasks.WriteFilesTask;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The {@code Site} class represents the core storage and management layer for
 * the application’s business data. It maintains in-memory collections of
 * {@link Product} and {@link Order} objects and exposes methods for adding,
 * modifying, retrieving, and deleting these entities.
 * <p>
 * Persistence is not performed directly in this class. Instead, the class
 * delegates saving operations to injected {@link Runnable} actions
 * ({@code saveProductsAction} and {@code saveOrdersAction}), allowing greater
 * flexibility, testability, and support for non-blocking write operations.
 * </p>
 *
 * <h2>Responsibilities:</h2>
 * <ul>
 *     <li>Store and manage all products and orders in memory.</li>
 *     <li>Ensure referential integrity and validation on updates.</li>
 *     <li>Generate unique identifiers using {@link IdsGenerator} when adding new items.</li>
 *     <li>Trigger background persistence tasks after changes.</li>
 * </ul>
 *
 * <h2>Design Notes:</h2>
 * <ul>
 *     <li>Persistence actions are injected, making this class independent of I/O.</li>
 *     <li>The class behaves similarly to a lightweight in-memory database.</li>
 * </ul>
 */
public class Site {

    /**
     * Stores products by their unique reference codes.
     */
    private Map<String, Product> products = new HashMap<>();

    /**
     * Stores orders by their unique order numbers.
     */
    private Map<String, Order> orders = new HashMap<>();

    /**
     * Callback executed whenever product data must be persisted.
     */
    private final Runnable saveProductsAction;

    /**
     * Callback executed whenever order data must be persisted.
     */
    private final Runnable saveOrdersAction;

    /**
     * Constructs a new {@code Site} instance with custom persistence actions.
     *
     * @param saveProductsAction action invoked after product modifications
     * @param saveOrdersAction   action invoked after order modifications
     */
    public Site(Runnable saveProductsAction, Runnable saveOrdersAction) {
        this.products = new HashMap<>();
        this.orders = new HashMap<>();
        this.saveProductsAction = saveProductsAction;
        this.saveOrdersAction = saveOrdersAction;
    }

    /* ========================= PRODUCTS ========================= */

    /**
     * Returns all registered products.
     *
     * @return a non-null map of products
     */
    public Map<String, Product> getAllProducts() {
        return products != null ? products : new HashMap<>();
    }

    /**
     * Retrieves a product by its reference.
     *
     * @param reference the reference of the product
     * @return the matching product
     * @throws IllegalArgumentException if the reference is invalid or the product does not exist
     */
    public Product getProduct(String reference) {
        validateReference(reference);
        ensureProductExists(reference);
        return products.get(reference);
    }

    /**
     * Adds a new product to the system. A new reference is generated automatically.
     *
     * @param product the product to add
     * @throws IllegalArgumentException if the product is invalid or already exists
     */
    public void addProduct(Product product) {
        Objects.requireNonNull(product, "Product cannot be null");

        validate(product);

        if (checkProduct(product.getReference())) {
            throw new IllegalArgumentException("Product with reference already exists: " + product.getReference());
        }

        product.setReference(IdsGenerator.nextProductId());
        products.put(product.getReference(), product);

        saveProducts();
    }

    /**
     * Removes a product by its reference.
     *
     * @param reference product reference
     * @throws IllegalArgumentException if the reference is invalid or does not match an existing product
     */
    public void removeProduct(String reference) {
        validateReference(reference);
        ensureProductExists(reference);

        products.remove(reference);
        saveProducts();
    }

    /**
     * Removes the specified product.
     *
     * @param product product instance to remove
     * @throws IllegalArgumentException if the product does not exist
     */
    public void removeProduct(Product product) {
        validateReference(product.getReference());
        ensureProductExists(product.getReference());
        products.remove(product.getReference());
        saveProducts();
    }

    /**
     * Updates an existing product with new data.
     *
     * @param product product to modify
     * @throws IllegalArgumentException if the product does not exist or contains invalid values
     */
    public void modifyProduct(Product product) {
        Objects.requireNonNull(product, "Product cannot be null");
        validate(product);
        ensureProductExists(product.getReference());

        products.put(product.getReference(), product);
        saveProducts();
    }

    /**
     * Checks whether a product exists in the system based on its reference.
     *
     * @param reference the unique reference identifier of the product
     * @return {@code true} if a product with the given reference exists, {@code false} otherwise
     */
    private boolean checkProduct(String reference) {
        return products.containsKey(reference);
    }

    /**
     * Ensures that a product with the given reference exists in the system.
     * <p>
     * This method is typically used before performing operations such as
     * modifying or removing a product. If the product does not exist,
     * an exception is thrown to prevent illegal operations.
     * </p>
     *
     * @param reference the reference of the product to check
     * @throws IllegalArgumentException if no product is associated with the given reference
     */
    private void ensureProductExists(String reference) {
        if (!checkProduct(reference))
            throw new IllegalArgumentException("Product does not exist: " + reference);
    }

    /* ========================= ORDERS ========================= */

    /**
     * Returns all registered orders.
     *
     * @return a non-null map of orders
     */
    public Map<String, Order> getAllOrders() {
        return orders != null ? orders : new HashMap<>();
    }

    /**
     * Retrieves an order by its order number.
     *
     * @param number the unique order identifier
     * @return the matching order
     * @throws IllegalArgumentException if the number is invalid or the order does not exist
     */
    public Order getOrder(String number) {
        validateReference(number);
        ensureOrderExists(number);
        return orders.get(number);
    }

    /**
     * Adds a new order to the system. A new order number is generated automatically.
     *
     * @param order the order to add
     * @return the stored order instance
     * @throws IllegalArgumentException if the order is invalid or already exists
     */
    public Order addOrder(Order order) {
        Objects.requireNonNull(order, "Order cannot be null");

        order.setNumber(IdsGenerator.nextOrderId());
        validate(order);

        if (checkOrder(order.getNumber()))
            throw new IllegalArgumentException("Order already exists: " + order.getNumber());

        orders.put(order.getNumber(), order);
        saveOrders();
        return order;
    }

    /**
     * Removes an order by its unique number.
     *
     * @param number the order number
     * @throws IllegalArgumentException if the order does not exist
     */
    public void removeOrder(String number) {
        validateReference(number);
        ensureOrderExists(number);

        orders.remove(number);
        saveOrders();
    }

    /**
     * Removes the specified order.
     *
     * @param order the order to remove
     * @throws IllegalArgumentException if the order is null or does not exist
     */
    public void removeOrder(Order order) {
        Objects.requireNonNull(order, "Order cannot be null");
        validateReference(order.getNumber());
        ensureOrderExists(order.getNumber());
        orders.remove(order.getNumber());
        saveOrders();
    }

    /**
     * Updates an existing order.
     *
     * @param order the updated order instance
     */
    public void modifyOrder(Order order) {
        Objects.requireNonNull(order, "Order cannot be null");
        validate(order);
        ensureOrderExists(order.getNumber());

        orders.put(order.getNumber(), order);
        saveOrders();
    }

    /**
     * Checks whether an order exists in the system based on its order number.
     *
     * @param number the unique order number
     * @return {@code true} if an order with the given number exists, {@code false} otherwise
     */
    private boolean checkOrder(String number) {
        return orders.containsKey(number);
    }

    /**
     * Ensures that an order with the given number exists in the system.
     * <p>
     * This method is called before modifying or removing an order to avoid
     * performing operations on non-existent data.
     * </p>
     *
     * @param number the number of the order to check
     * @throws IllegalArgumentException if no order with the given number exists
     */
    private void ensureOrderExists(String number) {
        if (!checkOrder(number))
            throw new IllegalArgumentException("Order does not exist: " + number);
    }

    /* ========================= VALIDATION ========================= */

    private void validateReference(String ref) {
        if (ref == null || ref.isBlank())
            throw new IllegalArgumentException("Reference cannot be null or empty");
    }

    private void validate(Order order) {
        validateReference(order.getNumber());
        if (order.getClientName() == null || order.getClientName().isBlank())
            throw new IllegalArgumentException("Client name cannot be empty");
        if (order.getProducts() == null || order.getProducts().isEmpty())
            throw new IllegalArgumentException("Order must contain products");
    }

    private void validate(Product product) {
        validateReference(product.getReference());
        if (product.getName() == null || product.getName().isBlank())
            throw new IllegalArgumentException("Product name cannot be empty");
        if (product.getDescription() == null || product.getDescription().isBlank())
            throw new IllegalArgumentException("Product description cannot be empty");
        if (product.getPrice() < 0)
            throw new IllegalArgumentException("Product price cannot be negative");
    }

    /* ========================= PERSISTENCE ========================= */

    /**
     * Triggers product persistence.
     */
    private void saveProducts() {
        saveProductsAction.run();
    }

    /**
     * Triggers order persistence.
     */
    private void saveOrders() {
        saveOrdersAction.run();
    }

    /**
     * Legacy persistence helper for writing product data to file.
     */
    public static void runProductsTask() {
        try {
            WriteFilesTask.writeProductsFileTask t = new WriteFilesTask.writeProductsFileTask();
            t.start();
            t.join();
        } catch (InterruptedException e) {
            ShowMessage.alert("Error saving products", true);
        }
    }

    /**
     * Legacy persistence helper for writing order data to file.
     */
    public static void runOrdersTask() {
        try {
            WriteFilesTask.writeOrderFileTask t = new WriteFilesTask.writeOrderFileTask();
            t.start();
            t.join();
        } catch (InterruptedException e) {
            ShowMessage.alert("Error saving orders", true);
        }
    }
}
