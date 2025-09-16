package com.urway.careership_android.ChatAuxiliries;

import com.google.gson.annotations.SerializedName;

public class RModel_MessageSuccess {

    @SerializedName("message")
    private String message;

    @SerializedName("status")
    private int status;

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getStatus() {
        return status;
    }

}