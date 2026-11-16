package org.example.model;

import com.google.gson.annotations.SerializedName;

public class OrderStage {

    @SerializedName("stage_id")
    private int stageId;
    @SerializedName("stage_name")
    private String stageName;
    @SerializedName("stage_description")
    private String stageDescription;

    public int getStageId() {
        return stageId;
    }

    public String getStageName() {
        return stageName;
    }

    public String getStageDescription() {
        return stageDescription;
    }
}
