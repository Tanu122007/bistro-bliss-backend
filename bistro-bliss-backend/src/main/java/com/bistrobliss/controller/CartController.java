package com.bistrobliss.controller;

import com.bistrobliss.entity.Cart;
import com.bistrobliss.service.CartService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/{userId}")
    public Cart getCart(@PathVariable Long userId) {
        return cartService.getCartByUserId(userId);
    }

    @PostMapping("/{userId}/add")
    public Cart addItemToCart(@PathVariable Long userId, @RequestParam Long menuItemId, @RequestParam int quantity) {
        return cartService.addOrUpdateItemInCart(userId, menuItemId, quantity);
    }
    
    @DeleteMapping("/{userId}/remove/{cartItemId}")
    public String removeItemFromCart(@PathVariable Long userId, @PathVariable Long cartItemId) {
        cartService.removeItemFromCart(userId, cartItemId);
        return "Item removed from cart.";
    }

    @DeleteMapping("/{userId}/clear")
    public String clearCart(@PathVariable Long userId) {
        cartService.clearCart(userId);
        return "Cart cleared.";
    }
}