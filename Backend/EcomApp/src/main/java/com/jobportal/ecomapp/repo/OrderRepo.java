package com.jobportal.ecomapp.repo;

import com.jobportal.ecomapp.Model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrderRepo extends JpaRepository<Order,Integer> {
    Optional<Order> findbyOrderId(String OrderId);
}
