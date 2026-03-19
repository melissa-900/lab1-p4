package org.example;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.io.File;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class Lab1Test {

    private Pizza pizza;
    private Customer customer;
    private Pizzeria pizzeria;

    @BeforeEach
    void setUp() {
        pizza = new Pizza("Margarita", 200.0, 5);
        customer = new Customer("Мelissa", 500.0);
        pizzeria = new Pizzeria();
        pizzeria.addPizza(pizza);
        pizzeria.addCustomer(customer);
    }

    // Тест 1: Успішне списання кількості піци
    @Test
    void testPizzaSellSuccess() {
        pizza.sell(2);
        assertEquals(3, pizza.getQuantity());
    }

    // Тест 2: Виняток, якщо піци недостатньо
    @Test
    void testPizzaSellThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> pizza.sell(10));
    }

    // Тест 3: Успішне списання коштів клієнта
    @Test
    void testCustomerPaySuccess() {
        customer.pay(100);
        assertEquals(400.0, customer.getBalance());
    }

    // Тест 4: Виняток при нестачі коштів
    @Test
    void testCustomerPayThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> customer.pay(1000));
    }

    // Тест 5: Успішне комплексне замовлення у піцерії
    @Test
    void testMakeOrderSuccess() {
        pizzeria.makeOrder(customer, pizza, 2);
        assertEquals(100.0, customer.getBalance());
        assertEquals(3, pizza.getQuantity());
    }

    // Тест 6: Спроба замовити піцу, якої немає в меню
    @Test
    void testMakeOrderPizzaNotInMenu() {
        Pizza unknownPizza = new Pizza("Hawaii", 150.0, 10);
        assertThrows(IllegalArgumentException.class, () -> pizzeria.makeOrder(customer, unknownPizza, 1));
    }

    // Тест 7: Перевірка equals та hashCode
    @Test
    void testPizzaEqualsAndHashCode() {
        Pizza p1 = new Pizza("4 Cheese", 250.0, 1);
        Pizza p2 = new Pizza("4 Cheese", 250.0, 5);
        assertEquals(p1, p2);
        assertEquals(p1.hashCode(), p2.hashCode());
    }

    // Тест 8: Поповнення запасів піци та перевірка на некоректні дані
    @Test
    void testPizzaAddQuantity() {
        pizza.addQuantity(10);
        assertEquals(15, pizza.getQuantity());

        assertThrows(IllegalArgumentException.class, () -> pizza.addQuantity(-5));
    }

    // Тест 9: Видалення піци з меню
    @Test
    void testRemovePizza() {
        assertTrue(pizzeria.getMenu().contains(pizza));
        assertEquals(1, pizzeria.getMenu().size());

        pizzeria.removePizza(pizza);

        assertFalse(pizzeria.getMenu().contains(pizza));
        assertEquals(0, pizzeria.getMenu().size());
    }

    // Тест 10: Експорт даних (з використанням Mockito)
    @Test
    void testExportPizzasWithMock() throws Exception {
        ObjectMapper mockMapper = mock(ObjectMapper.class);
        StorageService storage = new StorageService(mockMapper);

        Pizza p1 = new Pizza("A", 300.0, 1);
        Pizza p2 = new Pizza("B", 100.0, 1);
        List<Pizza> listToExport = Arrays.asList(p1, p2);

        storage.exportPizzas(listToExport, "dummy.json");

        ArgumentCaptor<List> captor = ArgumentCaptor.forClass(List.class);
        verify(mockMapper).writeValue(any(File.class), captor.capture());

        List<Pizza> capturedList = captor.getValue();
        assertEquals(100.0, capturedList.get(0).getPrice());
    }

    // Тест 11: Імпорт даних (з використанням Mockito)
    @Test
    void testImportPizzasWithMock() throws Exception {
        ObjectMapper mockMapper = mock(ObjectMapper.class);
        StorageService storage = new StorageService(mockMapper);

        List<Pizza> expected = Arrays.asList(new Pizza("Test", 10.0, 1));
        when(mockMapper.readValue(any(File.class), any(TypeReference.class))).thenReturn(expected);

        List<Pizza> result = storage.importPizzas("dummy.json");

        assertEquals(1, result.size());
        assertEquals("Test", result.get(0).getName());
    }
}