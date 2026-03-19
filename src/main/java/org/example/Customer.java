package org.example;

import java.util.Objects;

public class Customer {
    private String name;
    private double balance;

    public Customer() {}

    public Customer(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public void pay(double amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Недостатньо коштів на балансі!");
        }
        this.balance -= amount;
    }

    public void topUpBalance(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Поповнення має бути більше нуля!");
        }
        this.balance += amount;
    }

    public String getName() { return name; }
    public double getBalance() { return balance; }

    public void setName(String name) { this.name = name; }
    public void setBalance(double balance) { this.balance = balance; }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Customer customer = (Customer) o;
        return Objects.equals(name, customer.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}