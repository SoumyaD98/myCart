package com.mycart.order_service.order.repository;

import com.mycart.order_service.order.dto.TopProductResponse;
import com.mycart.order_service.order.model.OrderItem;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem,Long> {
    @Query("""
            Select new com.mycart.order_service.order.dto.TopProductResponse
            (oi.productId, sum(oi.qty)) from OrderItem oi join oi.order o
            where o.status=com.mycart.order_service.order.enums.OrderStatus.CREATED
            group by oi.productId order by sum(oi.qty) desc
            """)
    List<TopProductResponse> findTopSellingProduct(Pageable pageable);
}