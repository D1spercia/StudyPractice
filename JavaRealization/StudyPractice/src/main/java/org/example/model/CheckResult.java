package org.example.model;

import com.google.gson.annotations.SerializedName;

public class CheckResult {

    @SerializedName("result_id")
    private int resultId;
    @SerializedName("check_id")
    private int checkId;
    @SerializedName("criterion_id")
    private int criterionId;
    @SerializedName("result_status")
    private boolean resultStatus;
    @SerializedName("comment")
    private String comment;

    public CheckResult(int resultId, int checkId, int criterionId,
                       boolean resultStatus, String comment) {
        this.resultId = resultId;
        this.checkId = checkId;
        this.criterionId = criterionId;
        this.resultStatus = resultStatus;
        this.comment = comment;
    }
}
