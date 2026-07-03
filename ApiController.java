package com.eshop.controller;

import com.eshop.model.CartResponse;
import com.eshop.model.Product;
import com.eshop.service.CartService;
import com.eshop.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * All REST endpoints for the shop: catalog, cart, and wishlist.
 * Kept in one controller for a small project like this; split into
 * separate controllers if it grows.
 */
@RestController
@RequestMapping("/api")
public class ApiController {

    private final ProductService productService;
    private final CartService cartService;

    public ApiController(ProductService productService, CartService cartService) {
        this.productService = productService;
        this.cartService = cartService;
    }

    /* ---------- Catalog ---------- */

    @GetMapping("/products")
    public List<Product> getProducts(
            @RequestParam(defaultValue = "") String search,
            @RequestParam(defaultValue = "All") String category) {
        return productService.findAll(search, category);
    }

    @GetMapping("/categories")
    public List<String> getCategories() {
        return productService.getCategories();
    }

    /* ---------- Cart ---------- */

    @GetMapping("/cart")
    public CartResponse getCart() {
        return cartService.getCart();
    }

    @PostMapping("/cart/{id}/add")
    public CartResponse addToCart(@PathVariable long id) {
        return cartService.addToCart(id);
    }

    @PostMapping("/cart/{id}/qty")
    public CartResponse changeQty(@PathVariable long id, @RequestParam int delta) {
        return cartService.changeQty(id, delta);
    }

    /* ---------- Wishlist ---------- */

    @GetMapping("/wishlist")
    public Set<Long> getWishlist() {
        return cartService.getWishlist();
    }

    @PostMapping("/wishlist/{id}/toggle")
    public Set<Long> toggleWishlist(@PathVariable long id) {
        return cartService.toggleWishlist(id);
    }

    /* ---------- Errors ---------- */

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleBadInput(IllegalArgumentException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", ex.getMessage()));
    }
}
