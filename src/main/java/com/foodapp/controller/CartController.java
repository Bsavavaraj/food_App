package com.foodapp.controller;

import com.foodapp.dto.CartAddRequest;
import com.foodapp.dto.CartUpdateRequest;
import com.foodapp.entity.CartItem;
import com.foodapp.entity.User;
import com.foodapp.service.CartService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> viewCart(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(cartService.getCartWithTotal(user));
    }

    @PostMapping("/add")
    public CartItem add(@AuthenticationPrincipal User user, @Valid @RequestBody CartAddRequest request) {
        return cartService.addItem(user, request);
    }

    @PutMapping("/update")
    public CartItem update(@AuthenticationPrincipal User user, @Valid @RequestBody CartUpdateRequest request) {
        return cartService.updateItem(user, request);
    }

    @DeleteMapping("/remove/{id}")
    public ResponseEntity<Void> remove(@PathVariable Long id) {
        cartService.removeItem(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/clear")
    public ResponseEntity<Map<String, String>> clear(@AuthenticationPrincipal User user) {
        cartService.clearCart(user);
        return ResponseEntity.ok(Map.of("message", "Cart cleared"));
    }
}
