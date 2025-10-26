package fr.greta.Models;

import fr.greta.controllers.IdsGenerator;
import fr.greta.models.Product;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Product Class Unit Tests (Isolated)")
class ProductTest {

    private Product product;
    private Product emptyProduct;

    @BeforeEach
    void setUp() {
        IdsGenerator.setTestMode(true);
        IdsGenerator.resetForTests();
        product = new Product("Galaxy S10", "Samsung smartphone", 899.99, 10);
        emptyProduct = new Product();
    }

    @AfterEach
    void tearDown() {
        product = null;
        emptyProduct = null;
    }

    // ─────────────────────────────────────────────────────────────
    // GETTERS & SETTERS
    // ─────────────────────────────────────────────────────────────

    @Test
    @DisplayName("Should correctly set and get all product properties")
    void shouldSetAndGetProductProperties() {
        emptyProduct.setReference("P003");
        emptyProduct.setName("iPhone 16");
        emptyProduct.setPrice(1099.99);
        emptyProduct.setQuantity(10);
        emptyProduct.setDescription("New Apple smartphone");

        assertAll("Product property checks",
                () -> assertEquals("P003", emptyProduct.getReference()),
                () -> assertEquals("iPhone 16", emptyProduct.getName()),
                () -> assertEquals(1099.99, emptyProduct.getPrice()),
                () -> assertEquals(10, emptyProduct.getQuantity()),
                () -> assertEquals("New Apple smartphone", emptyProduct.getDescription())
        );
    }

    // ─────────────────────────────────────────────────────────────
    // SETTER VALIDATION
    // ─────────────────────────────────────────────────────────────

    @Test
    @DisplayName("Should throw when setting null or empty fields")
    void shouldThrowWhenSettingInvalidValues() {
        assertAll("Invalid setter inputs",
                () -> assertThrows(IllegalArgumentException.class, () -> emptyProduct.setName(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> emptyProduct.setName("")),
                () -> assertThrows(IllegalArgumentException.class, () -> emptyProduct.setReference(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> emptyProduct.setReference("")),
                () -> assertThrows(IllegalArgumentException.class, () -> emptyProduct.setDescription(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> emptyProduct.setDescription(""))
        );
    }

    @Test
    @DisplayName("Should throw when setting non-positive price")
    void shouldThrowWhenSettingInvalidPrice() {
        assertThrows(IllegalArgumentException.class, () -> emptyProduct.setPrice(0));
        assertThrows(IllegalArgumentException.class, () -> emptyProduct.setPrice(-1));
    }

    @Test
    @DisplayName("Should throw when setting non-positive quantity")
    void shouldThrowWhenSettingInvalidQuantity() {
        assertThrows(IllegalArgumentException.class, () -> emptyProduct.setQuantity(-3));
    }

    // ─────────────────────────────────────────────────────────────
    // CONSTRUCTOR VALIDATION
    // ─────────────────────────────────────────────────────────────

    @Test
    @DisplayName("Should throw on invalid constructor values")
    void shouldThrowOnInvalidConstructorValues() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product("P001", "Phone", "Test", -50.0, 5));

        assertThrows(IllegalArgumentException.class,
                () -> new Product("P001", "Phone", "Test", 50.0, 0));

        assertThrows(IllegalArgumentException.class,
                () -> new Product("P001", "", "Test", 10.0, 1));

        assertThrows(IllegalArgumentException.class,
                () -> new Product("P001", "ValidName", "", 10.0, 1));
    }

    // ─────────────────────────────────────────────────────────────
    // toString()
    // ─────────────────────────────────────────────────────────────

    @Test
    @DisplayName("toString() should include key product details")
    void toStringShouldContainProductDetails() {
        String html = product.toString();

        assertAll("Product toString contents",
                () -> assertTrue(html.contains("Galaxy S10")),
                () -> assertTrue(html.contains("Stock Quantity")),
                () -> assertTrue(html.contains("red") || html.contains("green")) // Color depends on stock level
        );
    }
}
