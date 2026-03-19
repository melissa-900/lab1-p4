package org.example;

import java.util.ArrayList;
import java.util.List;

public class Pizzeria {
    private List<Pizza> menu = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();

    public void addPizza(Pizza p) { menu.add(p); }
    public void addCustomer(Customer c) { customers.add(c); }

    public List<Pizza> getMenu() { return menu; }
    public List<Customer> getCustomers() { return customers; }

    public void setMenu(List<Pizza> menu) { this.menu = menu; }
    public void setCustomers(List<Customer> customers) { this.customers = customers; }

    public void makeOrder(Customer customer, Pizza pizza, int amount) {
        if (!menu.contains(pizza)) {
            throw new IllegalArgumentException("Такої піци немає в меню!");
        }
        double totalCost = pizza.getPrice() * amount;

        customer.pay(totalCost);
        try {
            pizza.sell(amount);
        } catch (IllegalArgumentException e) {
            customer.pay(-totalCost);
            throw e;
        }
    }

    public void removePizza(Pizza p) {
        menu.remove(p);
    }

    public void removeCustomer(Customer c) {
        customers.remove(c);
    }
}