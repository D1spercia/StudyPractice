package org.example.service;

import org.example.interfaces.DatabaseRepository;
import org.example.model.Database;
import org.example.model.Order;
import org.example.model.PriceItem;

import java.io.IOException;

public class PriceCalculationService {

    private final DatabaseRepository repository;

    public PriceCalculationService(DatabaseRepository repository) {
        this.repository = repository;
    }

    public double calculateCost(int orderId) throws IOException {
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

        PriceItem selectedPrice = null;

        for (PriceItem item : db.getPriceList()) {
            if (item.getPriceId() == selectedOrder.getPriceId()) {
                selectedPrice = item;
                break;
            }
        }

        if (selectedPrice == null) {
            throw new IllegalArgumentException("Позиция прайс-листа не найдена.");
        }

        double total = selectedPrice.getBasePrice() * selectedOrder.getQuantity();

        selectedOrder.setPrice(selectedPrice.getBasePrice(), total);

        repository.save(db);

        return total;
    }
}
