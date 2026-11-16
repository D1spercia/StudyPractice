package org.example.model;

import com.google.gson.annotations.SerializedName;

public class Criterion {

    @SerializedName("criterion_id")
    private int criterionId;
    @SerializedName("criterion_name")
    private String criterionName;
    @SerializedName("criterion_description")
    private String criterionDescription;

    public Criterion(int criterionId, String criterionName,
                     String criterionDescription) {
        this.criterionId = criterionId;
        this.criterionName = criterionName;
        this.criterionDescription = criterionDescription;
    }

    public int getCriterionId() {
        return criterionId;
    }

    public String getCriterionName() {
        return criterionName;
    }
}
