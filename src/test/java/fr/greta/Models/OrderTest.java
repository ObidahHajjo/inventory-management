package fr.greta.Models;

import fr.greta.controllers.IdsGenerator;
import fr.greta.models.Order;
import fr.greta.models.Product;
import org.junit.jupiter.api.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Order Class Unit Tests (Isolated, No File I/O)")
class OrderTest {

    private Product product1;
    private Order order;
    private Map<Product, Integer> products;

    @BeforeEach
    void setUp() {
        // Ensure deterministic ID generation and no disk writes
        IdsGenerator.setTestMode(true);
        IdsGenerator.resetForTests();


        // product1 → PRD-0001, product2 → PRD-0002
        product1 = new Product("iPhone XS", "Apple smartphone", 999.99, 5);
        Product product2 = new Product("Galaxy S10", "Samsung smartphone", 899.99, 2);


        products = new HashMap<>();
        products.put(product1, 2);
        products.put(product2, 1);

        // order → ORD-00001
        order = new Order("John Doe", products, false);
    }

    // ──────────────────────────────────────────────────────────────────────────────
    // VALID DATA TESTS
    // ──────────────────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("Should correctly set and get order properties")
    void shouldUpdateAndRetrieveOrderProperties() {
        LocalDateTime now = LocalDateTime.now();

        order.setClientName("Jane Doe");
        order.setDelivered(true);
        order.setCreationDate(now);

        assertAll("Order getters/setters",
                () -> assertEquals("Jane Doe", order.getClientName()),
                () -> assertTrue(order.isDelivered()),
                () -> assertEquals(now, order.getCreationDate())
        );
    }

    @Test
    @DisplayName("Should detect if a product is included in the order")
    void shouldDetectUsedProduct() {
        assertTrue(order.isProductUsed(product1));

        Product unknown = new Product("Pixel", "Google phone", 799.99, 5);
        assertFalse(order.isProductUsed(unknown));
    }

    @Test
    @DisplayName("toString() should contain key order information")
    void toStringShouldContainOrderDetails() {
        String result = order.toString();
        assertAll("Order toString contents",
                () -> assertTrue(result.contains("Order number")),
                () -> assertTrue(result.contains("Client Name")),
                () -> assertTrue(result.contains("Products")),
                () -> assertTrue(result.contains("Order Total"))
        );
    }

    // ──────────────────────────────────────────────────────────────────────────────
    // VALIDATION TESTS
    // ──────────────────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("Should throw when client name is empty or null")
    void shouldThrowWhenClientNameInvalid() {
        assertThrows(IllegalArgumentException.class, () -> new Order(null, products, false));
        assertThrows(IllegalArgumentException.class, () -> new Order("", products, false));
    }

    @Test
    @DisplayName("Should throw when products map is null or empty")
    void shouldThrowWhenProductsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> new Order("John Doe", null, false));
        assertThrows(IllegalArgumentException.class, () -> new Order("John Doe", new HashMap<>(), false));
    }

    @Test
    @DisplayName("Should throw when setting invalid values on existing order")
    void shouldThrowWhenSettingInvalidValues() {
        assertAll("Invalid setter inputs",
                () -> assertThrows(IllegalArgumentException.class, () -> order.setClientName("")),
                () -> assertThrows(IllegalArgumentException.class, () -> order.setClientName(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> order.setProducts(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> order.setProducts(new HashMap<>())),
                () -> assertThrows(IllegalArgumentException.class, () -> order.setCreationDate(null)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> order.setCreationDate(LocalDateTime.of(2025, 10, 10, 10, 10)))
        );
    }
}
