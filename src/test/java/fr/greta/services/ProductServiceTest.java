package fr.greta.services;

import fr.greta.controllers.IdsGenerator;
import fr.greta.models.Product;
import fr.greta.models.Site;
import org.junit.jupiter.api.*;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ProductService Unit Tests")
class ProductServiceTest {

    private Site site;
    private ProductService service;

    @BeforeEach
    void setUp() {
        IdsGenerator.setTestMode(true);
        IdsGenerator.resetForTests();
        site = new Site(() -> {}, () ->{});
        service = new ProductService(site);
    }

    @Test
    @DisplayName("Should create and register a new product")
    void shouldAddProduct() {
        Product p = service.addProduct("iPhone", "Apple phone", 999.99, 5);

        assertNotNull(p);
        assertEquals("iPhone", p.getName());
        assertEquals(1, site.getAllProducts().size());
    }

    @Test
    @DisplayName("Should modify an existing product")
    void shouldModifyProduct() {
        Product p = service.addProduct("iPhone", "Apple phone", 999.99, 5);

        service.modifyProduct(p, "iPhone X", "Updated", 1100.0, 3);

        assertEquals("iPhone X", p.getName());
        assertEquals(1100.0, p.getPrice());
        assertEquals(3, p.getQuantity());
    }

    @Test
    @DisplayName("Should prevent removing product used in an order")
    void shouldThrowWhenRemovingUsedProduct() {
        Product p = service.addProduct("iPhone", "Apple phone", 999.99, 5);

        // Simulate being used in an order
        site.addOrder(new fr.greta.models.Order(
                "John", Map.of(p, 1), false
        ));

        assertThrows(IllegalArgumentException.class, () -> service.removeProduct(p));
    }

    @Test
    @DisplayName("Should remove product when not used")
    void shouldRemoveProduct() {
        Product p = service.addProduct("iPhone", "Apple phone", 999.99, 5);

        service.removeProduct(p);

        assertEquals(0, site.getAllProducts().size());
    }
}
