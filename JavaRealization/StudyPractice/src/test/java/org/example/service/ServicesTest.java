package org.example.service;

import org.example.interfaces.DatabaseRepository;
import org.example.model.*;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ServicesTest {

    //Хранилище в памяти вместо JSON-файла.
    static class MemoryRepository implements DatabaseRepository {
        final Database db = new Database();
        int saves = 0;

        public Database load() { return db; }
        public void save(Database database) { saves++; }
    }

    private final MemoryRepository repository = new MemoryRepository();
    private final Database db = repository.db;

    //Клиент, прайс-лист, этапы и заказ № 1 (средняя 3D-модель, 3 шт.).
    ServicesTest() {
        db.getClients().add(new Client(1, "Иван Иванов", "ivan@example.com"));
        db.getPriceList().add(new PriceItem(1, "3D-модель", "Простая", 5000.0));
        db.getPriceList().add(new PriceItem(2, "3D-модель", "Средняя", 10000.0));
        db.getOrderStages().add(new OrderStage(1, "Новый заказ", null));
        db.getOrderStages().add(new OrderStage(2, "Моделирование", null));
        db.getOrderStages().add(new OrderStage(3, "Завершён", null));
        db.getOrders().add(order(1, 10));
    }

    private Order order(int id, int deadlineInDays) {
        return new Order(id, 1, 2, 2, 3,
                LocalDateTime.now().withNano(0).toString(),
                LocalDate.now().plusDays(deadlineInDays).atStartOfDay().toString(),
                "В работе");
    }

    private Path folder(String... files) throws Exception {
        Path dir = Files.createTempDirectory("studio-test");
        for (String name : files) {
            Files.write(dir.resolve(name), new byte[]{1, 2, 3});
        }
        return dir;
    }

    //регистрация заказа

    @Test
    void newClientOrder_isCreatedOnFirstStage() throws Exception {
        Order order = new OrderRegistrationService(repository).registerOrder(
                "Пётр Петров", "petr@example.com", "3D-модель", "Простая", 2,
                LocalDate.now().plusDays(5).toString());

        assertEquals(2, order.getOrderId());
        assertEquals(1, order.getStageId());
        assertEquals("Новый", order.getStatus());
        assertEquals(2, db.getClients().size());
    }

    @Test
    void deadlineInThePast_isRejected() {
        assertThrows(IllegalArgumentException.class, () ->
                new OrderRegistrationService(repository).registerOrder(
                        "Пётр", "petr@example.com", "3D-модель", "Простая", 1,
                        LocalDate.now().minusDays(1).toString()));
    }

    //расчёт стоимости

    @Test
    void cost_isBasePriceTimesQuantity() throws Exception {
        double cost = new PriceCalculationService(repository).calculateCost(1);

        assertEquals(30000.0, cost, 0.001);
        assertEquals(1, repository.saves);
    }

    //этапы заказа

    @Test
    void finalStage_setsFinishedStatus() throws Exception {
        new OrderTrackingService(repository).updateOrderStage(1, 3);

        assertEquals("Завершён", db.getOrders().get(0).getStatus());
    }

    @Test
    void finishedOrder_cannotChangeStage() throws Exception {
        OrderTrackingService service = new OrderTrackingService(repository);
        service.updateOrderStage(1, 3);

        assertThrows(IllegalArgumentException.class, () -> service.updateOrderStage(1, 2));
    }

    @Test
    void deadlineToday_isNotOverdue() throws Exception {
        db.getOrders().add(order(2, 0));

        new OrderTrackingService(repository).updateOrderStage(2, 2);

        assertEquals("В работе", db.getOrders().get(1).getStatus());
    }

    @Test
    void deadlineYesterday_isOverdue() throws Exception {
        db.getOrders().add(order(2, -1));

        new OrderTrackingService(repository).updateOrderStage(2, 2);

        assertEquals("Просрочен", db.getOrders().get(1).getStatus());
    }

    //проверка комплектности

    @Test
    void completeSet_passes() throws Exception {
        Path dir = folder("lamp.fbx", "lamp_albedo.png", "readme.txt");

        assertEquals("Успешно", new AssetCheckService(repository).checkAsset(1, "lamp", dir));
        assertEquals(5, db.getCheckResults().size());
    }

    @Test
    void missingModel_fails() throws Exception {
        Path dir = folder("lamp_albedo.png", "readme.txt");

        assertEquals("Не пройдена", new AssetCheckService(repository).checkAsset(1, "lamp", dir));
    }

    @Test
    void repeatedCheck_doesNotDuplicateAsset() throws Exception {
        Path dir = folder("lamp.fbx", "lamp_albedo.png", "readme.txt");
        AssetCheckService service = new AssetCheckService(repository);

        service.checkAsset(1, "lamp", dir);
        service.checkAsset(1, "lamp", dir);

        assertEquals(1, db.getAssets().size());
        assertEquals(2, db.getChecks().size());
    }
}
