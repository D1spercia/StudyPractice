package org.example.model;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;

public class Database {

    @SerializedName("CLIENT")
    private List<Client> clients = new ArrayList<>();
    @SerializedName("PRICE_LIST")
    private List<PriceItem> priceList = new ArrayList<>();
    @SerializedName("ORDER")
    private List<Order> orders = new ArrayList<>();
    @SerializedName("ORDER_STAGE")
    private List<OrderStage> orderStages = new ArrayList<>();
    @SerializedName("THREE_D_ASSET")
    private List<ThreeDAsset> assets = new ArrayList<>();
    @SerializedName("CHECK")
    private List<CheckRecord> checks = new ArrayList<>();
    @SerializedName("FILE")
    private List<StoredFile> files = new ArrayList<>();
    @SerializedName("CRITERION")
    private List<Criterion> criteria = new ArrayList<>();
    @SerializedName("CHECK_RESULT")
    private List<CheckResult> checkResults = new ArrayList<>();

    public List<Client> getClients() {
        return clients;
    }

    public List<PriceItem> getPriceList() {
        return priceList;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public List<OrderStage> getOrderStages() {
        return orderStages;
    }

    public List<ThreeDAsset> getAssets() {
        return assets;
    }

    public List<CheckRecord> getChecks() {
        return checks;
    }

    public List<StoredFile> getFiles() {
        return files;
    }

    public List<Criterion> getCriteria() {
        return criteria;
    }

    public List<CheckResult> getCheckResults() {
        return checkResults;
    }
}
