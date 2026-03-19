package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Pizzeria pizzeria = new Pizzeria();
        StorageService storage = new StorageService(new ObjectMapper());
        Scanner scanner = new Scanner(System.in);

        pizzeria.addPizza(new Pizza("Маргарита", 150.0, 10));
        pizzeria.addPizza(new Pizza("Пепероні", 200.0, 5));
        pizzeria.addCustomer(new Customer("Мелісса", 1000.0));
        pizzeria.addCustomer(new Customer("Олександр", 400.0));

        System.out.println("===== Система Піцерії =====");

        while (true) {
            System.out.println("\n--- Головне меню ---");
            System.out.println("1. Переглянути меню піц (Read)");
            System.out.println("2. Переглянути список клієнтів (Read)");
            System.out.println("3. Додати нову піцу (Create)");
            System.out.println("4. Зареєструвати клієнта (Create)");
            System.out.println("5. Поповнити запаси піци (Update)");
            System.out.println("6. Поповнити баланс клієнта (Update)");
            System.out.println("7. Видалити піцу (Delete)");
            System.out.println("8. Видалити клієнта (Delete)");
            System.out.println("9. Зробити замовлення");
            System.out.println("10. Експортувати меню у JSON");
            System.out.println("0. Вийти");
            System.out.print("Оберіть дію: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        System.out.println("\n--- Меню ---");
                        List<Pizza> menu = pizzeria.getMenu();
                        if (menu.isEmpty())
                            System.out.println("Меню порожнє.");
                        for (int i = 0; i < menu.size(); i++) {
                            System.out.println((i + 1) + ". " + menu.get(i));
                        }
                        break;

                    case "2":
                        System.out.println("\n--- Список клієнтів ---");
                        List<Customer> customers = pizzeria.getCustomers();
                        if (customers.isEmpty())
                            System.out.println("Клієнтів ще немає.");
                        for (int i = 0; i < customers.size(); i++) {
                            Customer c = customers.get(i);
                            System.out.println((i + 1) + ". " + c.getName() + " (Баланс: " + c.getBalance() + " грн)");
                        }
                        break;

                    case "3":
                        System.out.println("\n--- Додати нову піцу (Create) ---");
                        System.out.print("Введіть назву піци: ");
                        String pName = scanner.nextLine();
                        System.out.print("Введіть ціну: ");
                        double pPrice = Double.parseDouble(scanner.nextLine());
                        System.out.print("Введіть початкову кількість: ");
                        int pQty = Integer.parseInt(scanner.nextLine());

                        pizzeria.addPizza(new Pizza(pName, pPrice, pQty));
                        System.out.println("Піцу успішно додано!");
                        break;

                    case "4":
                        System.out.println("\n--- Зареєструвати клієнта (Create) ---");
                        System.out.print("Введіть ім'я клієнта: ");
                        String cName = scanner.nextLine();
                        System.out.print("Введіть початковий баланс: ");
                        double cBalance = Double.parseDouble(scanner.nextLine());

                        pizzeria.addCustomer(new Customer(cName, cBalance));
                        System.out.println("Клієнта успішно зареєстровано!");
                        break;

                    case "5":
                        System.out.println("\n--- Поповнення запасів (Update) ---");
                        List<Pizza> menuToUpdate = pizzeria.getMenu();
                        if (menuToUpdate.isEmpty()) {
                            System.out.println("Меню порожнє. Додайте піцу спочатку.");
                            break;
                        }
                        for (int i = 0; i < menuToUpdate.size(); i++) {
                            System.out.println((i + 1) + ". " + menuToUpdate.get(i));
                        }
                        System.out.print("Оберіть номер піци для поповнення: ");
                        int updateIndex = Integer.parseInt(scanner.nextLine()) - 1;
                        Pizza pizzaToUpdate = menuToUpdate.get(updateIndex);

                        System.out.print("Скільки піц додати?: ");
                        int addedQty = Integer.parseInt(scanner.nextLine());

                        pizzaToUpdate.addQuantity(addedQty);
                        System.out.println("Тепер в наявності: " + pizzaToUpdate.getQuantity() + " шт.");
                        break;

                    case "6":
                        System.out.println("\n--- Поповнення балансу (Update) ---");
                        List<Customer> clientsToUpdate = pizzeria.getCustomers();
                        if (clientsToUpdate.isEmpty()) {
                            System.out.println("Клієнтів немає.");
                            break;
                        }
                        for (int i = 0; i < clientsToUpdate.size(); i++) {
                            System.out.println((i + 1) + ". " + clientsToUpdate.get(i).getName() + " (Баланс: " + clientsToUpdate.get(i).getBalance() + ")");
                        }
                        System.out.print("Оберіть номер клієнта: ");
                        int cUpdateIndex = Integer.parseInt(scanner.nextLine()) - 1;
                        Customer customerToUpdate = clientsToUpdate.get(cUpdateIndex);

                        System.out.print("Введіть суму поповнення: ");
                        double addAmount = Double.parseDouble(scanner.nextLine());
                        customerToUpdate.topUpBalance(addAmount);
                        System.out.println("Новий баланс: " + customerToUpdate.getBalance());
                        break;

                    case "7":
                        System.out.println("\n--- Видалення піци (Delete) ---");
                        List<Pizza> menuToRemove = pizzeria.getMenu();
                        if (menuToRemove.isEmpty()) {
                            System.out.println("Меню порожнє, нічого видаляти.");
                            break;
                        }
                        for (int i = 0; i < menuToRemove.size(); i++) {
                            System.out.println((i + 1) + ". " + menuToRemove.get(i));
                        }
                        System.out.print("Введіть номер піци для видалення: ");
                        int removeIndex = Integer.parseInt(scanner.nextLine()) - 1;
                        Pizza pizzaToRemove = menuToRemove.get(removeIndex);

                        pizzeria.removePizza(pizzaToRemove);
                        System.out.println("Піцу '" + pizzaToRemove.getName() + "' видалено з меню!");
                        break;

                    case "8":
                        System.out.println("\n--- Видалення клієнта (Delete) ---");
                        List<Customer> clientsToRemove = pizzeria.getCustomers();
                        if (clientsToRemove.isEmpty()) {
                            System.out.println("Клієнтів немає.");
                            break;
                        }
                        for (int i = 0; i < clientsToRemove.size(); i++) {
                            System.out.println((i + 1) + ". " + clientsToRemove.get(i).getName());
                        }
                        System.out.print("Оберіть номер клієнта для видалення: ");
                        int cRemoveIndex = Integer.parseInt(scanner.nextLine()) - 1;
                        Customer customerToRemove = clientsToRemove.get(cRemoveIndex);

                        pizzeria.removeCustomer(customerToRemove);
                        System.out.println("Клієнта '" + customerToRemove.getName() + "' видалено!");
                        break;

                    case "9":
                        System.out.println("\n--- Оформлення замовлення ---");
                        List<Customer> currentCustomers = pizzeria.getCustomers();
                        List<Pizza> currentMenu = pizzeria.getMenu();

                        if (currentCustomers.isEmpty()) {
                            System.out.println("Помилка: Немає зареєстрованих клієнтів.");
                            break;
                        }
                        if (currentMenu.isEmpty()) {
                            System.out.println("Помилка: Меню порожнє.");
                            break;
                        }

                        System.out.println("Оберіть клієнта, що замовляє:");
                        for (int i = 0; i < currentCustomers.size(); i++) {
                            System.out.println((i + 1) + ". " + currentCustomers.get(i).getName() + " (Баланс: " + currentCustomers.get(i).getBalance() + ")");
                        }
                        System.out.print("Введіть номер клієнта: ");
                        int cIndex = Integer.parseInt(scanner.nextLine()) - 1;
                        Customer selectedCustomer = currentCustomers.get(cIndex);

                        System.out.println("\nОберіть піцу:");
                        for (int i = 0; i < currentMenu.size(); i++) {
                            System.out.println((i + 1) + ". " + currentMenu.get(i));
                        }
                        System.out.print("Введіть номер піци: ");
                        int pIndex = Integer.parseInt(scanner.nextLine()) - 1;
                        Pizza selectedPizza = currentMenu.get(pIndex);

                        System.out.print("Введіть кількість: ");
                        int amount = Integer.parseInt(scanner.nextLine());

                        pizzeria.makeOrder(selectedCustomer, selectedPizza, amount);

                        System.out.println("\nЗамовлення оформлено!");
                        System.out.println("Витрачено коштів: " + (selectedPizza.getPrice() * amount) + " грн");
                        System.out.println("Новий баланс клієнта " + selectedCustomer.getName() + ": " + selectedCustomer.getBalance() + " грн");
                        break;

                    case "10":
                        storage.exportPizzas(pizzeria.getMenu(), "menu.json");
                        System.out.println("\nДані збережено у menu.json!");
                        break;

                    case "0":
                        return;

                    default:
                        System.out.println("Помилка: Невідома команда.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Неправильний формат вводу.");
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Помилка: Неіснуючий номер зі списку.");
            } catch (IllegalArgumentException e) {
                System.out.println("Відмова: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }
}