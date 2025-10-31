package com.jobportal.ecomapp.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
public class OrderItems {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;

        @ManyToOne
        private Product product;

        private  int quantity;

        private BigDecimal totalPrice;

        @ManyToOne(fetch = FetchType.LAZY)
        private Order order;
}
