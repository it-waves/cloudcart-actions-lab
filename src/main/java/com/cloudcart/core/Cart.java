package com.cloudcart.core;

public class Cart {
    private int cents;
    public void add(int priceCents, int quantity) { cents += priceCents * quantity; }
    public int totalCents() { return cents; }
}
