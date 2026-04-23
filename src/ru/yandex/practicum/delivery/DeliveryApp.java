package ru.yandex.practicum.delivery;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();
    private static List<Trackable> trackableItems = new ArrayList<>();
    // Коробки для разных типов посылок
    private static ParcelBox<StandardParcel> standardBox = new ParcelBox<>(50);
    private static ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(30);
    private static ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(40);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("0 — Завершить");
    }

    // реализуйте методы ниже

    private static void addParcel() {
        // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels
        System.out.println("Выберите тип посылки:");
        System.out.println("1 — Стандартная");
        System.out.println("2 — Хрупкая");
        System.out.println("3 — Скоропортящаяся");

        int typeChoice = Integer.parseInt(scanner.nextLine());
        System.out.print("Описание: ");
        String description = scanner.nextLine();
        System.out.print("Вес: ");
        int weight = Integer.parseInt(scanner.nextLine());
        System.out.print("Адрес доставки: ");
        String deliveryAddress = scanner.nextLine();
        System.out.print("День отправки: ");
        int sendDay = Integer.parseInt(scanner.nextLine());

        switch (typeChoice) {
            case 1:
                StandardParcel standard = new StandardParcel(description, weight,
                        deliveryAddress, sendDay);
                allParcels.add(standard);
                standardBox.addParcel(standard);
                break;
            case 2:
                FragileParcel fragile = new FragileParcel(description, weight,
                        deliveryAddress, sendDay);
                allParcels.add(fragile);
                fragileBox.addParcel(fragile);
                trackableItems.add(fragile);
                break;
            case 3:
                System.out.print("Срок хранения (дни): ");
                int timeToLive = Integer.parseInt(scanner.nextLine());
                PerishableParcel perishable = new PerishableParcel(description,
                        weight, deliveryAddress, sendDay, timeToLive);
                allParcels.add(perishable);
                perishableBox.addParcel(perishable);
                break;
            default:
                System.out.println("Неверный тип посылки.");
        }
    }

    private static void sendParcels() {
        // Пройти по allParcels, вызвать packageItem() и deliver()
        if (allParcels.isEmpty()) {
            System.out.println("Нет посылок для отправки.");
            return;
        }
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        // Посчитать общую стоимость всех доставок и вывести на экран
        double totalCost = 0;
        if (allParcels.isEmpty()) {
            System.out.println("Нет посылок для расчёта стоимости.");
            return;
        }
        System.out.println("\nСтоимость доставки каждой посылки:");
        for (Parcel parcel : allParcels) {
            double cost = parcel.calculateDeliveryCost();
            totalCost += cost;
            System.out.printf("Посылка '%s': %.2f руб.%n", parcel.description, cost);
        }
        System.out.printf("\nОбщая стоимость доставки: %.2f руб.%n", totalCost);
    }

}
