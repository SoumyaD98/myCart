package com.mycart.order_inventory_service.order.util;

import com.mycart.order_inventory_service.order.model.OrderItem;

import java.util.List;

public final class OrderCalculator {
    private OrderCalculator(){}

    public static double calculateTotalAmount(List<OrderItem> items){
        return items.stream()
                .mapToDouble(i->i.getQty()*i.getPriceAtPurchase())
                .sum();

    }
}
