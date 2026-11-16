package org.example.model;

import com.google.gson.annotations.SerializedName;

public class CheckRecord {

    @SerializedName("check_id")
    private int checkId;
    @SerializedName("asset_id")
    private int assetId;
    @SerializedName("check_date")
    private String checkDate;
    @SerializedName("overall_status")
    private String overallStatus;

    public CheckRecord(int checkId, int assetId,
                       String checkDate, String overallStatus) {
        this.checkId = checkId;
        this.assetId = assetId;
        this.checkDate = checkDate;
        this.overallStatus = overallStatus;
    }

    public int getCheckId() {
        return checkId;
    }
}
