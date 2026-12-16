package com.devteria.demo03.service;

import com.devteria.demo03.entity.Cartitems;
import com.devteria.demo03.entity.Products;
import com.devteria.demo03.entity.Users;
import com.devteria.demo03.responsitory.CartitemReponsitory;
import com.devteria.demo03.responsitory.ProductReponsitory;
import com.devteria.demo03.responsitory.UserReponsitory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartitemService {

    private final CartitemReponsitory cartItemRepository;
    private final UserReponsitory userRepository;
    private final ProductReponsitory productRepository;

    public List<Cartitems> getCartItems(String username) {
        Users user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return cartItemRepository.findByUser(user);
    }

    public Cartitems addToCart(String username, Long productId, int quantity) {
        Users user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Products product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Cartitems existing = cartItemRepository.findByUserAndProduct(user, product).orElse(null);

        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + quantity);
            return cartItemRepository.save(existing);
        }

        Cartitems item = new Cartitems();
        item.setUser(user);
        item.setProduct(product);
        item.setQuantity(quantity);
        item.setAddedAt(LocalDateTime.now());

        return cartItemRepository.save(item);
    }

    public void removeFromCart(Long cartItemId, String username) {
        Cartitems item = cartItemRepository.findById(cartItemId).orElseThrow(() -> new RuntimeException("Cart item not found"));
        if (!item.getUser().getUsername().equals(username)) throw new org.springframework.security.access.AccessDeniedException("Not your cart item");
        cartItemRepository.delete(item);
    }

    public Cartitems updateCartItemQuantity(Long id, int quantity, String username) {
        Cartitems item = cartItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        if (!item.getUser().getUsername().equals(username)) throw new org.springframework.security.access.AccessDeniedException("Not your cart item");
        if (quantity < 1) throw new IllegalArgumentException("Quantity must be positive");
        item.setQuantity(quantity);
        return cartItemRepository.save(item);
    }


}
