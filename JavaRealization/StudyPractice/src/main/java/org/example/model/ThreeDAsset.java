package org.example.model;

import com.google.gson.annotations.SerializedName;

public class ThreeDAsset {

    @SerializedName("asset_id")
    private int assetId;
    @SerializedName("order_id")
    private int orderId;
    @SerializedName("asset_name")
    private String assetName;
    @SerializedName("directory_path")
    private String directoryPath;

    public ThreeDAsset(int assetId, int orderId,
                       String assetName, String directoryPath) {
        this.assetId = assetId;
        this.orderId = orderId;
        this.assetName = assetName;
        this.directoryPath = directoryPath;
    }

    public int getAssetId() {
        return assetId;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getAssetName() {
        return assetName;
    }

    public String getDirectoryPath() {
        return directoryPath;
    }
}
