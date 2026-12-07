package org.example.service;

import org.example.interfaces.DatabaseRepository;
import org.example.model.Database;
import org.example.model.Order;
import org.example.model.OrderStage;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class OrderTrackingService {

    private final DatabaseRepository repository;

    public OrderTrackingService(DatabaseRepository repository) {
        this.repository = repository;
    }

    public void updateOrderStage(int orderId, int newStageId) throws IOException {
        Database db = repository.load();

        Order selectedOrder = null;

        for (Order order : db.getOrders()) {
            if (order.getOrderId() == orderId) {
                selectedOrder = order;
                break;
            }
        }

        if (selectedOrder == null) {
            throw new IllegalArgumentException("Заказ не найден.");
        }

        for (OrderStage stage : db.getOrderStages()) {
            if (stage.getStageId() == selectedOrder.getStageId()
                    && stage.getStageName().equals("Завершён")) {
                throw new IllegalArgumentException("Заказ уже завершён, изменить этап нельзя.");
            }
        }

        OrderStage selectedStage = null;

        for (OrderStage stage : db.getOrderStages()) {
            if (stage.getStageId() == newStageId) {
                selectedStage = stage;
                break;
            }
        }

        if (selectedStage == null) {
            throw new IllegalArgumentException("Этап не найден.");
        }

        selectedOrder.setStageId(newStageId);

        if (selectedStage.getStageName().equals("Завершён")) {
            selectedOrder.setStatus("Завершён");
        } else if (LocalDate.now().isAfter(
                LocalDateTime.parse(selectedOrder.getDeadline()).toLocalDate())) {
            selectedOrder.setStatus("Просрочен");
        } else {
            selectedOrder.setStatus("В работе");
        }

        repository.save(db);
    }
}
