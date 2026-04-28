package unit;

import service.OrderService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderServiceTest {

    OrderService service = new OrderService();

    @Test
    void testTotal() {
        assertEquals(90, service.calculateTotal(100, 10));
    }
}
