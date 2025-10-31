package com.jobportal.ecomapp.service;

import com.jobportal.ecomapp.Model.DTO.OrderItemRequest;
import com.jobportal.ecomapp.Model.DTO.OrderRequest;
import com.jobportal.ecomapp.Model.DTO.OrderResponse;
import com.jobportal.ecomapp.Model.Order;
import com.jobportal.ecomapp.Model.OrderItems;
import com.jobportal.ecomapp.Model.Product;
import com.jobportal.ecomapp.repo.OrderRepo;
import com.jobportal.ecomapp.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    @Autowired
    private static ProductRepo productRepo;
    private OrderRepo orderRepo;

    public static OrderResponse placeOrder(OrderRequest orderRequest) {
        Order order = new Order();
        String orderId = "ORD" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
        order.setOrderId(orderId);
        order.setCustomerName(orderRequest.customerName());
        order.setEmail(orderRequest.email());
        order.setStatus("Placed");
        order.setOrderDate(LocalDate.now());

        List<OrderItems> orderItems = new ArrayList<>();
        for(OrderItemRequest itemRequest : orderRequest.items()){
            Product product = productRepo.findById(itemRequest.productId()).orElseThrow(()-> new RuntimeException("Product not Found"));
            product.setStockQuantity(product.getStockQuantity()- itemRequest.quantity());
            productRepo.save(product);

            OrderItems orderItems1 = orderItems.builder().product(product).totalPrice(product.getPrice().multiply(BigDecimal.valueOf(itemRequest.quantity()))).order(order).build();
            orderItems.add(orderItems1);
        }
        order.setOrderItems(orderItems);
        Order savedOrder = orderRepo.save(order);
        OrderResponse orderResponse = new OrderResponse(
                savedOrder.getOrderId(),
                savedOrder.getCustomerName(),
                savedOrder.getEmail(),
                savedOrder.getEmail(),
                savedOrder.getStatus(),
                savedOrder.getOrderDate(),
        );
    }

    public static List<OrderResponse> getAllOrderResponses() {
        return null;
    }
}
