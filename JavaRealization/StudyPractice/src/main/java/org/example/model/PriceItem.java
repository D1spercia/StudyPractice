package org.example.model;

import com.google.gson.annotations.SerializedName;

public class PriceItem {

    @SerializedName("price_id")
    private int priceId;
    @SerializedName("asset_type")
    private String assetType;
    @SerializedName("complexity")
    private String complexity;
    @SerializedName("base_price")
    private double basePrice;

    public int getPriceId() {
        return priceId;
    }

    public String getAssetType() {
        return assetType;
    }

    public String getComplexity() {
        return complexity;
    }

    public double getBasePrice() {
        return basePrice;
    }
}
