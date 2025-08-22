package com.digidinos.shopping.service;

import java.util.*;
import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Service;
import com.digidinos.shopping.model.CartItem;
import com.digidinos.shopping.model.ProductInfo;

@Service
public class CartService {

    private static final String CART_SESSION_KEY = "CART_ITEMS";

    @SuppressWarnings("unchecked")
    private Map<Integer, CartItem> getCart(HttpSession session) {
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute(CART_SESSION_KEY);
        if (cart == null) {
            cart = new HashMap<>();
            session.setAttribute(CART_SESSION_KEY, cart);
        }
        return cart;
    }

    public void addToCart(HttpSession session, ProductInfo productInfo, int quantity) {
        Map<Integer, CartItem> cart = getCart(session);
        System.out.println("Cart before adding: " + cart);
        CartItem item = cart.get(productInfo.getId());
        if (item == null) {
            cart.put(productInfo.getId(), new CartItem(productInfo, quantity));
            System.out.println("Added new productInfo: " + productInfo.getName() + ", qty: " + quantity);
        } else {
            item.setQuantity(item.getQuantity() + quantity);
            System.out.println("Updated productInfo: " + productInfo.getName() + ", new qty: " + item.getQuantity());
        }

        System.out.println("Cart after adding: " + cart);
    
    }

    public void removeFromCart(HttpSession session, int productId) {
        getCart(session).remove(productId);
    }

    public Collection<CartItem> getCartItems(HttpSession session) {
        return getCart(session).values();
    }

    public double getTotalAmount(HttpSession session) {
        double total = 0;
        for (CartItem item : getCart(session).values()) {
            total += item.getAmount();
        }
        return total;
    }

    public void clearCart(HttpSession session) {
        getCart(session).clear();
    }
}
