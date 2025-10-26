package fr.greta.models;

import fr.greta.Main;
import fr.greta.controllers.IdsGenerator;
import fr.greta.helpers.ParseLocalDateToString;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * Represents an order placed by a client.
 * <p>
 * An order contains a unique number, the client name, a list of ordered products with their quantities,
 * the creation date, and a flag indicating whether the order was delivered.
 * </p>
 */
public class Order implements Serializable {

    /**
     * Unique order number.
     */
    private String number;

    /**
     * Date and time when the order was created.
     */
    private LocalDateTime creationDate;

    /**
     * Name of the client who placed the order.
     */
    private String clientName;

    /**
     * Map of products and their ordered quantities.
     */
    private Map<Product, Integer> products;

    /**
     * Indicates whether the order has been delivered.
     */
    private boolean isDelivered;

    /**
     * Constructs a new order with specified details.
     *
     * @param clientName  name of the client
     * @param products    map of products and quantities
     * @param isDelivered true if the order is delivered, false otherwise
     */
    public Order(String clientName, Map<Product, Integer> products, boolean isDelivered) {
        if (clientName == null || clientName.trim().isEmpty() || clientName.isBlank())
            throw new IllegalArgumentException("Client name is null or empty");
        if (products == null || products.isEmpty())
            throw new IllegalArgumentException("Products is null or empty");
        this.clientName = clientName;
        this.creationDate = LocalDateTime.now();
        this.products = products;
        this.isDelivered = isDelivered;
        this.number = IdsGenerator.nextOrderId();
    }

    /**
     * Constructs a new order with specified details.
     *
     * @param number      order of order
     * @param clientName  name of the client
     * @param products    map of products and quantities
     * @param isDelivered true if the order is delivered, false otherwise
     */
    public Order(String number, String clientName, Map<Product, Integer> products, boolean isDelivered) {
        this(clientName, products, isDelivered);
        if (number == null || number.trim().isEmpty() || number.isBlank())
            throw new IllegalArgumentException("Order number is null or empty");
        this.number = number;
    }

    /**
     * @return the order number
     */
    public String getNumber() {
        return number;
    }

    /**
     * @param number the order number to set
     */
    public void setNumber(String number) {
        if (number == null || number.trim().isEmpty() || number.isBlank())
            throw new IllegalArgumentException("Order number is null or empty");
        this.number = number;
    }

    /**
     * @return the creation date of the order
     */
    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    /**
     * @param creationDate the creation date to set
     */
    public void setCreationDate(LocalDateTime creationDate) {
        if (creationDate == null)
            throw new IllegalArgumentException("Creation Date is null");
        if (creationDate.isBefore(LocalDateTime.now()))
            throw new IllegalArgumentException("Creation Date is before Now");
        this.creationDate = creationDate;
    }

    /**
     * @return the client name
     */
    public String getClientName() {
        return clientName;
    }

    /**
     * @param clientName the client name to set
     */
    public void setClientName(String clientName) {
        if (clientName == null || clientName.trim().isEmpty() || clientName.isBlank())
            throw new IllegalArgumentException("Client name is null or empty");
        this.clientName = clientName;
    }

    /**
     * @return map of products and quantities in the order
     */
    public Map<Product, Integer> getProducts() {
        return products;
    }

    /**
     * @param products map of products and quantities to set
     */
    public void setProducts(Map<Product, Integer> products) {
        if (products == null || products.isEmpty())
            throw new IllegalArgumentException("Products is null or empty");
        this.products = products;
    }

    /**
     * @return true if the order has been delivered
     */
    public boolean isDelivered() {
        return isDelivered;
    }

    /**
     * @param isDelivered flag indicating delivery status
     */
    public void setDelivered(boolean isDelivered) {
        this.isDelivered = isDelivered;
    }

    public boolean isProductUsed(Product p) {
        for (Map.Entry<Product, Integer> entry : products.entrySet()) {
            if (entry.getKey().equals(p)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns an HTML-formatted string representing the order.
     * <p>
     * Includes order number, client name, creation date, list of products with their quantities and prices,
     * and the total amount. Uses color coding to indicate delivery status and stock issues.
     * </p>
     *
     * @return HTML string representing the order
     */
    @Override
    public String toString() {
        if (number == null || number.trim().isEmpty() || number.isBlank())
            throw new IllegalArgumentException("Order number is null or empty");
        if (clientName == null || clientName.trim().isEmpty() || clientName.isBlank())
            throw new IllegalArgumentException("Client name is null or empty");
        if (products == null || products.isEmpty())
            throw new IllegalArgumentException("Products is null or empty");
        if (creationDate == null)
            throw new IllegalArgumentException("Creation Date is null or empty");

        double total = 0;
        StringBuilder sb = new StringBuilder();
        String color = "color:red;";
        String delivery = "Not delivered";
        if (isDelivered) {
            color = "color:green;";
            delivery = "Delivered";
        }

        sb.append("<html>")
                .append("<body style='font-family: Arial, sans-serif; font-weight: bold; font-size: 9px; margin:10px 0;")
                .append(color)
                .append("'>");

        // Order info
        sb.append("<div>")
                .append("<strong>Order number:</strong> ").append(number).append("<br>")
                .append("<strong>Client Name:</strong> ").append(clientName).append("<br>")
                .append("<strong>Creation Date:</strong> ").append(ParseLocalDateToString.parse(creationDate))
                .append("</div>");

        // Products header
        sb.append("<div style='margin-bottom: 5px;'><strong>Products:</strong></div>");

        // Products list
        sb.append("<ul style='list-style-type: none; padding-left: 0;'>");
        for (Map.Entry<Product, Integer> entry : products.entrySet()) {
            Product product = null;
            try{
                product = Main.getSite().getProduct(entry.getKey().getReference());

            }catch (IllegalArgumentException e) {
                product = entry.getKey();
            }
            color = "color:green;";
            double sum = entry.getKey().getPrice() * entry.getValue();
            total += sum;

            if (entry.getValue() > product.getQuantity() && !isDelivered) {
                color = "color:red;";
                sb.append("<li><strong>").append("Missed : ").append(entry.getValue() - entry.getKey().getQuantity()).append("</strong></li>");
            } else if (entry.getValue() <= product.getQuantity() && !isDelivered) {
                color = "color:blue;";
            }

            sb.append("<li style='margin-bottom: 10px; padding-left: 8px; border-left: 3px solid #ccc;")
                    .append(color)
                    .append("'>")
                    .append("<strong>Reference:</strong> ").append(entry.getKey().getReference()).append("<br>")
                    .append("<strong>Nom:</strong> ").append(entry.getKey().getName()).append("<br>")
                    .append("<strong>Description:</strong> ").append(entry.getKey().getDescription()).append("<br>")
                    .append("<strong>Quantity:</strong> ").append(entry.getValue()).append("<br>")
                    .append("<strong>Total Price:</strong> ").append(sum)
                    .append("</li>");
        }
        sb.append("</ul>");

        // Order total
        sb.append("<div style='margin-top: 10px; font-size: 14px; font-weight: bold;'>")
                .append("Order Total: ").append(total)
                .append("</div>");
        sb.append("<div style='margin-top:6px; font-size:10px; font-weight:bold;' >").append(delivery).append("</div>");
        sb.append("------------------------------------------------------------------------------------------------------");
        sb.append("</body></html>");

        return sb.toString();
    }
}
