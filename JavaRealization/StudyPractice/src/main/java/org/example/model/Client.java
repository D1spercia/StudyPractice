package org.example.model;

import com.google.gson.annotations.SerializedName;

public class Client {

    @SerializedName("client_id")
    private int clientId;
    @SerializedName("client_name")
    private String clientName;
    @SerializedName("contact_info")
    private String contactInfo;

    public Client(int clientId, String clientName, String contactInfo) {
        this.clientId = clientId;
        this.clientName = clientName;
        this.contactInfo = contactInfo;
    }

    public int getClientId() {
        return clientId;
    }

    public String getClientName() {
        return clientName;
    }

    public String getContactInfo() {
        return contactInfo;
    }
}
