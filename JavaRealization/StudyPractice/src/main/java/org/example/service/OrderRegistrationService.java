package org.example.service;

import org.example.interfaces.DatabaseRepository;
import org.example.model.*;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class OrderRegistrationService {

    private final DatabaseRepository repository;

    public OrderRegistrationService(DatabaseRepository repository) {
        this.repository = repository;
    }

    public Order registerOrder(String clientName, String contactInfo,
                               String assetType, String complexity,
                               int quantity, String deadlineText) throws IOException {

        if (clientName == null || clientName.isBlank()
                || contactInfo == null || contactInfo.isBlank()) {
            throw new IllegalArgumentException("Заполните имя клиента и контактные данные.");
        }


        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество должно быть больше нуля.");
        }

        LocalDate deadline = LocalDate.parse(deadlineText);

        if (deadline.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Срок выполнения не может быть в прошлом.");
        }

        Database db = repository.load();

        PriceItem selectedPrice = null;

        for (PriceItem item : db.getPriceList()) {
            if (item.getAssetType().equalsIgnoreCase(assetType) && item.getComplexity().equalsIgnoreCase(complexity)) {
                selectedPrice = item;
                break;
            }
        }

        if (selectedPrice == null) {
            throw new IllegalArgumentException("Подходящая позиция прайс-листа не найдена.");
        }

        Client selectedClient = null;

        for (Client client : db.getClients()) {
            if (client.getContactInfo().equalsIgnoreCase(contactInfo)) {
                selectedClient = client;
                break;
            }
        }

        if (selectedClient == null) {
            int clientId = 1;

            for (Client client : db.getClients()) {
                if (client.getClientId() >= clientId) {
                    clientId = client.getClientId() + 1;
                }
            }

            selectedClient = new Client(
                    clientId,
                    clientName,
                    contactInfo
            );

            db.getClients().add(selectedClient);
        }

        OrderStage firstStage = null;

        for (OrderStage stage : db.getOrderStages()) {
            if (stage.getStageName().equals("Новый заказ")) {
                firstStage = stage;
                break;
            }
        }

        if (firstStage == null) {
            throw new IllegalArgumentException("В базе данных не найден этап \"Новый Заказ\".");
        }

        int orderId = 1;

        for (Order order : db.getOrders()) {
            if (order.getOrderId() >= orderId) {
                orderId = order.getOrderId() + 1;
            }
        }

        Order newOrder = new Order(
                orderId,
                selectedClient.getClientId(),
                selectedPrice.getPriceId(),
                firstStage.getStageId(),
                quantity,
                LocalDateTime.now().withNano(0).toString(),
                deadline.atStartOfDay().toString(),
                "Новый"
        );

        db.getOrders().add(newOrder);

        repository.save(db);

        return newOrder;
    }

}
