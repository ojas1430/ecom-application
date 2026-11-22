package com.app.ecom.controller;

import com.app.ecom.dto.CartItemRequest;
import com.app.ecom.model.CartItem;
import com.app.ecom.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cart")
public class CartController {
    private final CartService cartService;

    public ResponseEntity<CartItem> addToCart(
            @RequestHeader("X-User-Id") String userId,
            @RequestBody CartItemRequest request
    ) {
        if (!cartService.addToCart(userId,request)) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        cartService.addToCart(userId,request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
