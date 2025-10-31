package com.jobportal.ecomapp.Model.DTO;

public record OrderItemRequest(
        int productId,
        int quantity
) {
}
