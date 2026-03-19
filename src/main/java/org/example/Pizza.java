package org.example;

import java.util.Objects;

public class Pizza {
    private String name;
    private double price;
    private int quantity;

    public Pizza() {}

    public Pizza(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public void sell(int amount) {
        if (amount > quantity) {
            throw new IllegalArgumentException("Недостатньо піц!");
        }
        this.quantity -= amount;
    }

    public void addQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Поповнення має бути більше нуля!");
        }
        this.quantity += amount;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Pizza pizza = (Pizza) o;
        return Double.compare(pizza.price, price) == 0 && Objects.equals(name, pizza.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price);
    }

    @Override
    public String toString() {
        return name + " (Ціна: " + price + ", Залишок: " + quantity + ")";
    }
}