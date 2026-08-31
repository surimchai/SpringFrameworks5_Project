package mylab.order.di.xml;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig
@ContextConfiguration(locations = "classpath:mylab-order-di.xml")
public class OrderSpringTest {

    @Autowired
    private ShoppingCart shoppingCart;

    @Autowired
    private OrderService orderService;

    @Test
    public void shoppingCartTest() {

        assertNotNull(shoppingCart);

        assertEquals(2, shoppingCart.getProducts().size());

        assertEquals("노트북",
                shoppingCart.getProducts().get(0).getName());

        assertEquals("스마트폰",
                shoppingCart.getProducts().get(1).getName());
    }

    @Test
    public void orderServiceTest() {

        assertNotNull(orderService);

        assertNotNull(orderService.getShoppingCart());

        assertEquals(950000,
                orderService.calculateOrderTotal());
    }
}