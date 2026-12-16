package com.devteria.demo03.controller;

import com.devteria.demo03.dto.request.AddToCartRequest;
import com.devteria.demo03.dto.request.ApiResponse;
import com.devteria.demo03.dto.request.UpdateCartItemRequest;
import com.devteria.demo03.entity.Cartitems;
import com.devteria.demo03.service.CartitemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/cartitem")
@RequiredArgsConstructor
public class CartitemController {

    private final CartitemService cartService;

    @GetMapping
    public ResponseEntity<List<Cartitems>> getCart(Principal principal) {
        return ResponseEntity.ok(cartService.getCartItems(principal.getName()));
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<Cartitems>> addToCart(@RequestBody AddToCartRequest request, Principal principal) {
        Cartitems cartItem = cartService.addToCart(principal.getName(), request.getProductId(), request.getQuantity());
        return ResponseEntity.ok(new ApiResponse<>(1000, "Added successfully", cartItem));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> removeFromCart(@PathVariable Long id, Principal principal) {
        cartService.removeFromCart(id, principal.getName());
        return ResponseEntity.ok(Map.of("message", "Item removed from cart"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCartItemQuantity(@PathVariable Long id,
                                                    @RequestBody UpdateCartItemRequest request, Principal principal) {
        Cartitems cartItem = cartService.updateCartItemQuantity(id, request.getQuantity(), principal.getName());
        return ResponseEntity.ok(new ApiResponse<>(1000, "Updated successfully", cartItem));
    }


}
