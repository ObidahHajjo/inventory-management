package fr.greta.Models;

import fr.greta.controllers.IdsGenerator;
import fr.greta.models.Order;
import fr.greta.models.Product;
import fr.greta.models.Site;
import org.junit.jupiter.api.*;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Site Class - Isolated Unit Tests (No File I/O)")
class SiteTest {

    private Site site;
    private Product product1;
    private Product product2;
    private Order order;

    @BeforeEach
    void setUp() {
        // Disable file writing and reset counters so tests are deterministic
        IdsGenerator.setTestMode(true);
        IdsGenerator.resetForTests();

        site = new Site(() -> {}, () -> {});

        // IDs generated will now be:
        // product1 -> PRD-0001
        // product2 -> PRD-0002
        product1 = new Product("iPhone XS", "Apple smartphone", 999.99, 5);
        product2 = new Product("Galaxy S10", "Samsung smartphone", 899.99, 2);

        site.addProduct(product1);
        site.addProduct(product2);

        Map<Product, Integer> products = new HashMap<>();
        products.put(product1, 2);

        // order -> ORD-00001
        order = new Order("John Doe", products, false);
        site.addOrder(order);
    }

    // ──────────────────────────── PRODUCTS ────────────────────────────

    @Test
    @DisplayName("Should add and remove a product successfully")
    void shouldAddAndRemoveProduct() {
        Product newProduct = new Product("Pixel", "Google phone", 799.99, 3);
        site.addProduct(newProduct);

        Product found = site.getProduct(newProduct.getReference());
        assertNotNull(found);

        site.removeProduct(newProduct.getReference());
        assertThrows(IllegalArgumentException.class, () -> site.getProduct(newProduct.getReference()));
    }

    @Test
    @DisplayName("Should modify an existing product successfully")
    void shouldModifyProduct() {
        product1.setPrice(1100.0);
        site.modifyProduct(product1);
        assertEquals(1100.0, site.getProduct(product1.getReference()).getPrice());
    }

    @Test
    @DisplayName("Should throw when adding duplicate product")
    void shouldThrowWhenAddingDuplicateProduct() {
        assertThrows(IllegalArgumentException.class, () -> site.addProduct(product1));
    }

    @Test
    @DisplayName("Should throw when removing non-existing product")
    void shouldThrowWhenRemovingNonExistingProduct() {
        assertThrows(IllegalArgumentException.class, () -> site.removeProduct("PRD-9999"));
    }

    // ──────────────────────────── ORDERS ────────────────────────────

    @Test
    @DisplayName("Should add and remove an order successfully")
    void shouldAddAndRemoveOrder() {
        Map<Product, Integer> products = new HashMap<>();
        products.put(product2, 1);

        Order newOrder = new Order("Jane Doe", products, false);
        site.addOrder(newOrder);

        Order found = site.getOrder(newOrder.getNumber());
        assertNotNull(found);

        site.removeOrder(newOrder.getNumber());
        assertThrows(IllegalArgumentException.class, () -> site.getOrder(newOrder.getNumber()));
    }

    @Test
    @DisplayName("Should modify an existing order successfully")
    void shouldModifyOrder() {
        order.setDelivered(true);
        site.modifyOrder(order);
        assertTrue(site.getOrder(order.getNumber()).isDelivered());
    }

    @Test
    @DisplayName("Should throw when removing non-existing order")
    void shouldThrowWhenRemovingNonExistingOrder() {
        assertThrows(IllegalArgumentException.class, () -> site.removeOrder("ORD-99999"));
    }

    @Test
    @DisplayName("Should throw when modifying non-existing order")
    void shouldThrowWhenModifyingNonExistingOrder() {
        Map<Product, Integer> products = new HashMap<>();
        products.put(product1, 1);
        Order nonExistent = new Order("Someone", products, false);

        assertThrows(IllegalArgumentException.class, () -> site.modifyOrder(nonExistent));
    }
}
