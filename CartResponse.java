package com.eshop.model;

import java.util.List;

/**
 * A full snapshot of a shopper's cart: line items, subtotal, and total count.
 */
public class CartResponse {

    private List<Line> items;
    private int subtotal;
    private int count;

    public CartResponse(List<Line> items, int subtotal, int count) {
        this.items = items;
        this.subtotal = subtotal;
        this.count = count;
    }

    public List<Line> getItems() {
        return items;
    }

    public void setItems(List<Line> items) {
        this.items = items;
    }

    public int getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(int subtotal) {
        this.subtotal = subtotal;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    /** One product + quantity pair inside the cart. */
    public static class Line {
        private Product product;
        private int qty;

        public Line(Product product, int qty) {
            this.product = product;
            this.qty = qty;
        }

        public Product getProduct() {
            return product;
        }

        public void setProduct(Product product) {
            this.product = product;
        }

        public int getQty() {
            return qty;
        }

        public void setQty(int qty) {
            this.qty = qty;
        }
    }
}
