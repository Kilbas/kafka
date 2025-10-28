package com.kilbas.orderservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);

    private final OrderService orderService;

    private final AtomicInteger orderIDCounter;


    public OrderController(OrderService orderService) {
        this.orderService = orderService;
        orderIDCounter = new AtomicInteger();

    }


    @PostMapping
    public void createOrder(@RequestBody Order order) {
        logger.info("Creating new order {}", order);
        int orderID = orderIDCounter.incrementAndGet();


        var productNme = order.product() + ThreadLocalRandom.current().nextInt(100);

        var orderToSave = new Order(

                Integer.toString(orderID),
                productNme,
                order.quantity()
        );
        orderService.saveOrder(orderToSave);

    }


}
