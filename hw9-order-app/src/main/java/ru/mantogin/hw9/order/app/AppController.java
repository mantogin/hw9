package ru.mantogin.hw9.order.app;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;

@RestController
public class AppController {

    private record Order(Integer accountNumber, Integer сost) {}

    private HashSet<String> orderRequests = new HashSet<>();

    @PostMapping(value = "/orders", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> createOrder(@RequestHeader(name = "X-Request-Id") String xRequestId, @RequestBody Order order) {

        System.out.println("Order creation.");

        if (orderRequests.contains(xRequestId)) {

            System.out.println("Order already created.");

            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        orderRequests.add(xRequestId);

        System.out.println("Order created.");

        return new ResponseEntity<>(HttpStatus.CREATED);
    }
}
