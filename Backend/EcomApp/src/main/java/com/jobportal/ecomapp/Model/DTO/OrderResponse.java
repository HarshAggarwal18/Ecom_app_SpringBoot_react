package com.jobportal.ecomapp.Model.DTO;

import java.util.List;

public record OrderResponse(
        String orderId,
        String customerName,
        String email,
        String status,
        String orderDate,
        List<OrderItemResponse> items
) {
}
