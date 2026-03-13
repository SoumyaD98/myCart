package com.mycart.order_inventory_service.order.repository;

import com.mycart.order_inventory_service.order.model.OrderItem;
import com.mycart.order_inventory_service.product.dto.TopProductResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.JpqlQueryBuilder;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem,Long> {
    @Query("""         
            Select new com.mycart.order_inventory_service.product.dto.TopProductResponse
            (oi.product.id,oi.product.name, sum(oi.qty)) from OrderItem oi join oi.order o
            where o.status=com.mycart.order_inventory_service.order.enums.OrderStatus.CREATED
            group by oi.product.id,oi.product.name order by sum(oi.qty) desc
            """)
    List<TopProductResponse> findTopSellingProduct(Pageable pageable);
}
//Select new com.mycart.order_inventory_service.product.dto.TopProductResponse(
//        oi.product.id,oi.product.name, sum(oi.qty)" +
//        ")from OrderItem oi join oi.order o where " +
//        "o.status=com.mycart.order_inventory_service.order.enums.OrderStatus.CREATED" +
//        "group by oi.product.id,oi.product.name order by sum(oi.qty) desc"