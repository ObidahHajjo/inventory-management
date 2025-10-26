package fr.greta.services;

import fr.greta.controllers.IdsGenerator;
import fr.greta.models.Order;
import fr.greta.models.Product;
import fr.greta.models.Site;
import org.junit.jupiter.api.*;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("OrderService Unit Tests")
class OrderServiceTest {

    private Site site;
    private OrderService service;
    private Product p1, p2;

    @BeforeEach
    void setUp() {
        IdsGenerator.setTestMode(true);
        IdsGenerator.resetForTests();

        site = new Site(() -> {
        }, () -> {
        });
        service = new OrderService(site);

        p1 = new Product("iPhone", "Apple phone", 1000, 5);
        p2 = new Product("Galaxy", "Samsung phone", 800, 2);

        site.addProduct(p1);
        site.addProduct(p2);
    }

    @Test
    @DisplayName("Should create an order and reduce stock when in-stock")
    void shouldCreateDeliveredOrder() {
        Order o = service.createOrder("John", Map.of(p1, 2));

        assertTrue(o.isDelivered());
        assertEquals(3, p1.getQuantity());
        assertEquals(1, site.getAllOrders().size());
    }

    @Test
    @DisplayName("Should create non-delivered order when stock insufficient")
    void shouldCreatePendingOrder() {
        Order o = service.createOrder("John", Map.of(p2, 5));

        assertFalse(o.isDelivered());
        assertEquals(2, p2.getQuantity()); // No stock deducted
    }

    @Test
    @DisplayName("Should modify client name")
    void shouldModifyClientName() {
        Order o = service.createOrder("John", Map.of(p1, 1));
        service.modifyCustomerName(o, "Jane");

        assertEquals("Jane", o.getClientName());
    }

    @Test
    @DisplayName("Should throw when adding products to delivered order")
    void shouldNotAllowModificationWhenDelivered() {
        Order o = service.createOrder("John", Map.of(p1, 1));
        assertThrows(IllegalArgumentException.class, () -> service.deliverOrder(o));

        assertThrows(IllegalArgumentException.class,
                () -> service.addProducts(o, Map.of(p2, 1)));
    }

    @Test
    @DisplayName("Should deliver order and update stock")
    void shouldDeliverOrder() {
        Order o = service.createOrder("John", Map.of(p1, 1, p2, 1));

        assertThrows(IllegalArgumentException.class, () -> service.deliverOrder(o));

        assertTrue(o.isDelivered());
        assertEquals(4, p1.getQuantity());
        assertEquals(1, p2.getQuantity());
    }

    @Test
    @DisplayName("Should remove order when not delivered")
    void shouldRemoveOrder() {
        Order o = service.createOrder("John", Map.of(p1, 6));

        service.removeOrder(o);

        assertEquals(0, site.getAllOrders().size());
    }

    @Test
    @DisplayName("Should prevent removing delivered order")
    void shouldNotRemoveDeliveredOrder() {
        Order o = service.createOrder("John", Map.of(p1, 1));

        assertThrows(IllegalArgumentException.class, () -> service.deliverOrder(o));
        assertThrows(IllegalArgumentException.class, () -> service.removeOrder(o));
    }
}
