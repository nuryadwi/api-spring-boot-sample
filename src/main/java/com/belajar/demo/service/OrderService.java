package com.belajar.demo.service;

import com.belajar.demo.entity.Order;
import com.belajar.demo.entity.OrderItem;
import com.belajar.demo.entity.Product;
import com.belajar.demo.repository.OrderRepository;
import com.belajar.demo.repository.ProductRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Slf4j

public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Transactional
    public Order createOrder(CreateOrderRequest request, String username) {
        if (request == null || request.getItems() == null || request.getItems().isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }
        // Buat order header
        Order order = new Order();
        order.setUsername(username);
        double totalAmount = 0.0;

        // Buat order items
        for (OrderItemRequest itemRequest : request.getItems()) {
            if (itemRequest == null || itemRequest.getProductId() == null) {
                throw new IllegalArgumentException("productId wajib diisi");
            }
            if (itemRequest.getQuantity() == null || itemRequest.getQuantity() <= 0) {
                throw new IllegalArgumentException("Quantity minimal 1 productId=" + itemRequest.getProductId());
            }

            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new NoSuchElementException("Product not found: " + itemRequest.getProductId()));

            int currentStock = product.getStock() != null ? product.getStock() : 0;
            if (currentStock < itemRequest.getQuantity()) {
                throw new IllegalArgumentException(
                        "Stok tidak cukup untuk produk '" + product.getName() +
                                "' (tersedia: " + currentStock + ", diminta: " + itemRequest.getQuantity() + ")");
            }

            product.setStock(currentStock - itemRequest.getQuantity());
            productRepository.save(product);

            double subtotal = product.getPrice() * itemRequest.getQuantity();
            totalAmount += subtotal;

            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setUnitPrice(product.getPrice());
            orderItem.setSubtotal(subtotal);

            order.addItem(orderItem);
        }

        order.setTotalAmount(totalAmount);
        Order savedOrder = orderRepository.save(order);

        log.info("[ORDER CREATED] orderId={} user={} totalAmount={} itemsCount={}",
                savedOrder.getId(), username, savedOrder.getTotalAmount(), savedOrder.getItems().size());
        return savedOrder;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAllWithItems();
    }

    @Data
    public static class CreateOrderRequest {
        private List<OrderItemRequest> items;
    }

    @Data
    public static class OrderItemRequest {
        private Long productId;
        private Integer quantity;
    }
}
