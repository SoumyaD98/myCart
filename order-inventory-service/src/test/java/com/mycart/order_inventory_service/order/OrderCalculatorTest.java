package com.mycart.order_inventory_service.order;

import com.mycart.order_inventory_service.order.model.OrderItem;
import com.mycart.order_inventory_service.order.util.OrderCalculator;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

public class OrderCalculatorTest {

    @Test
    void calculateTotalAmount_returnsCorrectSum(){
        OrderItem a = new OrderItem();
        a.setQty(2);
        a.setPriceAtPurchase(100.0);

        OrderItem b = new OrderItem();
        b.setQty(1);
        b.setPriceAtPurchase(50.0);

        double total =
                OrderCalculator.calculateTotalAmount(List.of(a,b));
        assertThat(total).isEqualTo(250.0);
    }
}
