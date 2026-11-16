package org.example.model;

import com.google.gson.annotations.SerializedName;

public class StoredFile {

    @SerializedName("file_id")
    private int fileId;
    @SerializedName("check_id")
    private int checkId;
    @SerializedName("file_name")
    private String fileName;
    @SerializedName("extension")
    private String extension;
    @SerializedName("size_bytes")
    private long sizeBytes;

    public StoredFile(int fileId, int checkId,
                      String fileName, String extension,
                      long sizeBytes) {
        this.fileId = fileId;
        this.checkId = checkId;
        this.fileName = fileName;
        this.extension = extension;
        this.sizeBytes = sizeBytes;
    }
}
