package fr.greta.services;

import fr.greta.models.Order;
import fr.greta.models.Product;
import fr.greta.models.Site;

import java.util.Map;

public class OrderService {

    private final Site site;

    public OrderService(Site site) {
        this.site = site;
    }

    /**
     * Creates and registers a new order, applying stock logic.
     */
    public Order createOrder(String clientName, Map<Product, Integer> products) {
        validateOrderInput(clientName, products);

        boolean delivered = products.entrySet().stream()
                .allMatch(e -> e.getValue() <= e.getKey().getQuantity());

        if (delivered) {
            for (var entry : products.entrySet()) {
                Product p = entry.getKey();
                p.setQuantity(p.getQuantity() - entry.getValue());
                site.modifyProduct(p);
            }
        }

        return site.addOrder(new Order(clientName, products, delivered));
    }

    /**
     * Modify an existing order's client name.
     */
    public void modifyCustomerName(Order order, String newName) {
        if (order == null || newName == null || newName.isBlank())
            throw new IllegalArgumentException("Client name is required.");

        order.setClientName(newName);
        site.modifyOrder(order);
    }

    /**
     * Add products to an existing, non-delivered order.
     */
    public void addProducts(Order order, Map<Product, Integer> newProducts) {
        if (order.isDelivered())
            throw new IllegalArgumentException("Delivered orders cannot be modified.");

        for (var entry : newProducts.entrySet()) {
            Product p = entry.getKey();
            int quantity = entry.getValue();
            if (quantity > p.getQuantity())
                throw new IllegalArgumentException("Not enough stock for: " + p.getName());

            p.setQuantity(p.getQuantity() - quantity);
            site.modifyProduct(p);
        }

        order.getProducts().putAll(newProducts);
        site.modifyOrder(order);
    }

    /**
     * Remove product from order.
     */
    public void removeProduct(Order order, Product product) {
        if (order.getProducts().size() == 1)
            throw new IllegalArgumentException("Cannot remove the last product from the order.");
        order.getProducts().remove(product);
        site.modifyOrder(order);
    }

    /**
     * Remove order entirely.
     */
    public void removeOrder(Order order) {
        if (order.isDelivered())
            throw new IllegalArgumentException("Delivered orders cannot be removed.");
        site.removeOrder(order);
    }

    /**
     * Deliver an order (if stock allows).
     */
    public void deliverOrder(Order order) {
        if (order.isDelivered())
            throw new IllegalArgumentException("Order is already delivered.");


        for (var entry : order.getProducts().entrySet()) {
            Product p = site.getProduct(entry.getKey().getReference());
            if (entry.getValue() > p.getQuantity())
                throw new IllegalArgumentException("Not enough stock for: " + p.getName());
        }

        for (var entry : order.getProducts().entrySet()) {
            Product p = site.getProduct(entry.getKey().getReference());
            p.setQuantity(p.getQuantity() - entry.getValue());
            site.modifyProduct(p);
        }

        order.setDelivered(true);
        site.modifyOrder(order);
    }


    private void validateOrderInput(String clientName, Map<Product, Integer> products) {
        if (clientName == null || clientName.isBlank())
            throw new IllegalArgumentException("Client name is required.");
        if (products == null || products.isEmpty())
            throw new IllegalArgumentException("At least one product is required.");
    }
}
