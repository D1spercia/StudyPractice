package org.example;

import org.example.interfaces.DatabaseRepository;
import org.example.repository.JsonDatabaseRepository;

import org.example.service.*;
import org.example.service.OrderTrackingService;

import org.example.model.Order;

import java.nio.file.Path;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.setOut(new java.io.PrintStream(
                System.out,
                true,
                java.nio.charset.StandardCharsets.UTF_8
        ));

        System.setErr(new java.io.PrintStream(
                System.err,
                true,
                java.nio.charset.StandardCharsets.UTF_8
        ));

        if (args.length == 0) {
            System.out.println("Укажите путь к файлу базы данных (database.json) первым аргументом запуска.");
            return;
        }

        Path databasePath = Path.of(args[0]);

        try {
            DatabaseRepository repository = new JsonDatabaseRepository(databasePath);

            OrderRegistrationService registrationService = new OrderRegistrationService(repository);
            PriceCalculationService calculationService = new PriceCalculationService(repository);
            OrderTrackingService trackingService = new OrderTrackingService(repository);
            AssetCheckService checkService = new AssetCheckService(repository);

            showMenu(registrationService, calculationService, trackingService, checkService, repository);
        } catch (Exception e) {
            System.out.println("Ошибка запуска программы: " + e.getMessage());
        }

    }

    private static void showMenu(OrderRegistrationService registrationService,
    PriceCalculationService calculationService, OrderTrackingService trackingService,
                                 AssetCheckService checkService, DatabaseRepository repository) {
        while (true) {
            System.out.println("СИСТЕМА УПРАВЛЕНИЯ ЗАКАЗАМИ 3D-СТУДИИ");
            System.out.println("1. Регистрация заказа");
            System.out.println("2. Расчет стоимости заказа");
            System.out.println("3. Изменение этапа заказа");
            System.out.println("4. Проверка комплектности файлов");
            System.out.println("5. Просмотр заказов");
            System.out.println("0. Выход");

            System.out.println("Выберите пункт: ");

            String choice = scanner.nextLine();

            try {
                switch(choice) {
                    case "1":
                        registerOrder(registrationService);
                        break;

                    case "2":
                        calculateCost(calculationService);
                        break;

                    case "3":
                        changeState(trackingService, repository);
                        break;

                    case "4":
                        checkFiles(checkService);
                        break;

                    case "5":
                        showOrders(repository);
                        break;

                    case "0":
                        return;

                    default:
                        System.out.println("Такого пункта меню нет");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static void registerOrder(OrderRegistrationService service) throws Exception {
        System.out.print("Имя клиента: ");
        String name = scanner.nextLine();

        System.out.print("Контактные данные: ");
        String contact = scanner.nextLine();

        System.out.print("Тип актива (3D-модель / Текстура)");
        String type = scanner.nextLine();

        System.out.print("Сложность (Простая / Средняя / Сложная)");
        String complexity = scanner.nextLine();

        System.out.print("Количество объектов: ");
        int quantity = Integer.parseInt(scanner.nextLine());

        System.out.print("Срок выполнения (ГГГГ-ММ-ДД): ");
        String deadline = scanner.nextLine();

        Order order = service.registerOrder(
                name,
                contact,
                type,
                complexity,
                quantity,
                deadline
        );

        System.out.println("Заказ зарегистирован. Номер заказа: " + order.getOrderId());
    }

    private static void calculateCost(PriceCalculationService service) throws Exception {
        System.out.print("Номер заказа: ");
        int orderId = Integer.parseInt(scanner.nextLine());

        System.out.println("Стоимость заказа: " + service.calculateCost(orderId) + " руб");
    }

    private static void changeState(OrderTrackingService service, DatabaseRepository repository) throws Exception {
        var db = repository.load();

        System.out.print("Номер заказа: ");
        int orderId = Integer.parseInt(scanner.nextLine());

        System.out.println("Доступные этапы:");
        db.getOrderStages().forEach(stage -> System.out.println(stage.getStageId() + " - " + stage.getStageName()));

        System.out.print("Номер нового этапа: ");
        int stageId = Integer.parseInt(scanner.nextLine());

        service.updateOrderStage(orderId, stageId);

        System.out.println("Этап и статус заказа обновлены");
    }

    private static void checkFiles(AssetCheckService service) throws Exception {
        System.out.print("Номер заказа: ");
        int orderId = Integer.parseInt(scanner.nextLine());

        System.out.print("Название 3D-актива: ");
        String name = scanner.nextLine();

        System.out.print("Путь к папке с файлами: ");
        Path folder = Path.of(scanner.nextLine());

        System.out.println("Итог проверки: " + service.checkAsset(orderId, name, folder));
    }

    private static void showOrders(DatabaseRepository repository) throws Exception {
        var db = repository.load();

        for (Order order : db.getOrders()) {
            System.out.println(
                    "Заказ № " + order.getOrderId()
                    + " | клиент ID: " + order.getClientId()
                    + " | статус: " + order.getStatus()
                    + " | срок: " + order.getDeadline()
                    + " | сумма: " + (order.getTotalPrice() == null ? "не рассчитана" : order.getTotalPrice() + " руб")
            );
        }
    }


}