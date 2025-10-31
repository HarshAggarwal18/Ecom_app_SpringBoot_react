package com.jobportal.ecomapp.Controller;

import com.jobportal.ecomapp.Model.DTO.OrderRequest;
import com.jobportal.ecomapp.Model.DTO.OrderResponse;
import com.jobportal.ecomapp.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("orders/place")
    public ResponseEntity<OrderRequest> placeOrder(@RequestBody OrderRequest orderRequest){
        OrderResponse orderResponse = OrderService.placeOrder(orderRequest);
        return  new ResponseEntity<>(orderRequest, HttpStatus.valueOf(201));
    }

    @GetMapping("/orders")
    public ResponseEntity<List<OrderResponse>> getAllOrder(){
        List<OrderResponse> responses = OrderService.getAllOrderResponses();
        return new ResponseEntity<>(responses,HttpStatus.OK);
    }
}
