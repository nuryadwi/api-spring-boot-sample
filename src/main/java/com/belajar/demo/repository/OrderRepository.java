package com.belajar.demo.repository;

import com.belajar.demo.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    @Query("""
            select distinct o from Order o
            left join fetch o.items i
            left join fetch i.product
            order by o.createdAt desc
            """)
    List<Order> findAllWithItems();
}
