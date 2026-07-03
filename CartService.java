package com.eshop.service;

import com.eshop.model.CartResponse;
import com.eshop.model.CartResponse.Line;
import com.eshop.model.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * One instance of this bean is created per HTTP session, so each shopper
 * gets their own cart and wishlist without needing a database.
 */
@Service
@Scope(value = WebApplicationContext.SCOPE_SESSION, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class CartService {

    private final Map<Long, Integer> cart = new LinkedHashMap<>();
    private final Set<Long> wishlist = new LinkedHashSet<>();

    private final ProductService productService;

    public CartService(ProductService productService) {
        this.productService = productService;
    }

    public synchronized CartResponse addToCart(long productId) {
        Product product = productService.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Unknown product: " + productId));

        int current = cart.getOrDefault(productId, 0);
        int next = Math.min(current + 1, product.getStock());
        cart.put(productId, next);
        return buildResponse();
    }

    public synchronized CartResponse changeQty(long productId, int delta) {
        Product product = productService.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Unknown product: " + productId));

        int current = cart.getOrDefault(productId, 0);
        int next = Math.max(0, Math.min(current + delta, product.getStock()));
        if (next == 0) {
            cart.remove(productId);
        } else {
            cart.put(productId, next);
        }
        return buildResponse();
    }

    public synchronized CartResponse getCart() {
        return buildResponse();
    }

    public synchronized Set<Long> toggleWishlist(long productId) {
        if (wishlist.contains(productId)) {
            wishlist.remove(productId);
        } else {
            wishlist.add(productId);
        }
        return Set.copyOf(wishlist);
    }

    public synchronized Set<Long> getWishlist() {
        return Set.copyOf(wishlist);
    }

    private CartResponse buildResponse() {
        List<Line> lines = cart.entrySet().stream()
                .map(e -> productService.findById(e.getKey())
                        .map(p -> new Line(p, e.getValue()))
                        .orElse(null))
                .filter(java.util.Objects::nonNull)
                .toList();

        int subtotal = lines.stream().mapToInt(l -> l.getQty() * l.getProduct().getPrice()).sum();
        int count = lines.stream().mapToInt(Line::getQty).sum();

        return new CartResponse(lines, subtotal, count);
    }
}
