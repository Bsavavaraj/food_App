package com.foodapp.service;

import com.foodapp.dto.CartAddRequest;
import com.foodapp.dto.CartUpdateRequest;
import com.foodapp.entity.Cart;
import com.foodapp.entity.CartItem;
import com.foodapp.entity.Food;
import com.foodapp.entity.User;
import com.foodapp.repository.CartItemRepository;
import com.foodapp.repository.CartRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final FoodService foodService;

    public CartService(CartRepository cartRepository, CartItemRepository cartItemRepository, FoodService foodService) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.foodService = foodService;
    }

    public Cart getOrCreateCart(User user) {
        return cartRepository.findByUser(user)
                .orElseGet(() -> cartRepository.save(Cart.builder().user(user).build()));
    }

    public CartItem addItem(User user, CartAddRequest request) {
        Cart cart = getOrCreateCart(user);
        Food food = foodService.findById(request.foodId());
        // If same food already in cart, increase quantity
        return cartItemRepository.findByCartId(cart.getId()).stream()
                .filter(ci -> ci.getFood().getId().equals(food.getId()))
                .findFirst()
                .map(ci -> {
                    ci.setQuantity(ci.getQuantity() + request.quantity());
                    return cartItemRepository.save(ci);
                })
                .orElseGet(() -> cartItemRepository.save(
                        CartItem.builder().cart(cart).food(food).quantity(request.quantity()).build()
                ));
    }

    public List<CartItem> getItems(User user) {
        return cartItemRepository.findByCartId(getOrCreateCart(user).getId());
    }

    public CartItem updateItem(User user, CartUpdateRequest request) {
        CartItem item = cartItemRepository.findById(request.cartItemId())
                .orElseThrow(() -> new IllegalArgumentException("Cart item not found"));
        item.setQuantity(request.quantity());
        return cartItemRepository.save(item);
    }

    public void removeItem(Long id) {
        cartItemRepository.deleteById(id);
    }

    public void clearCart(User user) {
        List<CartItem> items = getItems(user);
        cartItemRepository.deleteAll(items);
    }

    public Map<String, Object> getCartWithTotal(User user) {
        List<CartItem> items = getItems(user);
        double total = items.stream()
                .mapToDouble(ci -> ci.getFood().getPrice() * ci.getQuantity())
                .sum();
        return Map.of("items", items, "total", total);
    }
}
