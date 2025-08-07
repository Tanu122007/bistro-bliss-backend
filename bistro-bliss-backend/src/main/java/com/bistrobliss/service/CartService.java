package com.bistrobliss.service;

import com.bistrobliss.entity.Cart;

public interface CartService {
    Cart getCartByUserId(Long userId);
    Cart addOrUpdateItemInCart(Long userId, Long menuItemId, int quantity);
    void removeItemFromCart(Long userId, Long cartItemId);
    void clearCart(Long userId);
}
