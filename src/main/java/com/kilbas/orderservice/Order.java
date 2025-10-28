package com.kilbas.orderservice;

public record Order(
        String orderId,
        String product,
        Integer quantity
) { }
