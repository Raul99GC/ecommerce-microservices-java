package com.app.rcg.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;

import com.app.rcg.dto.CartItemRequest;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    @PostMapping
    public ResponseEntity<Void> addToCart(
        @RequestHeader("X-User-Id") Long userId,
        @RequestBody CartItemRequest request) {

        return null;
    }

}
