package org.example.model;

import com.google.gson.annotations.SerializedName;

public class Order {

    @SerializedName("order_id")
    private int orderId;
    @SerializedName("client_id")
    private int clientId;
    @SerializedName("price_id")
    private int priceId;
    @SerializedName("stage_id")
    private int stageId;
    @SerializedName("quantity")
    private int quantity;
    @SerializedName("unit_price")
    private Double unitPrice;
    @SerializedName("total_price")
    private Double totalPrice;
    @SerializedName("order_date")
    private String orderDate;
    @SerializedName("deadline")
    private String deadline;
    @SerializedName("status")
    private String status;

    public Order(int orderId, int clientId, int priceId, int stageId,
                 int quantity, String orderDate, String deadline, String status) {
        this.orderId = orderId;
        this.clientId = clientId;
        this.priceId = priceId;
        this.stageId = stageId;
        this.quantity = quantity;
        this.orderDate = orderDate;
        this.deadline = deadline;
        this.status = status;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getClientId() {
        return clientId;
    }

    public int getPriceId() {
        return priceId;
    }

    public int getStageId() {
        return stageId;
    }

    public int getQuantity() {
        return quantity;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public String getOrderDate() {
        return  orderDate;
    }

    public String getDeadline() {
        return deadline;
    }

    public String getStatus() {
        return status;
    }

    public void setStageId(int stageId) {
        this.stageId = stageId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setPrice(double unitPrice, double totalPrice) {
        this.unitPrice = unitPrice;
        this.totalPrice = totalPrice;
    }
}
