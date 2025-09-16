package com.urway.careership_android.ChatAuxiliries;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

public class RModel_MessageError {

    @SerializedName("data")
    private ArrayList<DataItem> data;

    @SerializedName("message")
    private String message;

    @SerializedName("status")
    private int status;

    public void setData(ArrayList<DataItem> data) {
        this.data = data;
    }

    public ArrayList<DataItem> getData() {
        return data;
    }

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

    public class DataItem {

        @SerializedName("msg")
        private String msg;

        @SerializedName("param")
        private String param;

        @SerializedName("location")
        private String location;

        public void setMsg(String msg) {
            this.msg = msg;
        }

        public String getMsg() {
            return msg;
        }

        public void setParam(String param) {
            this.param = param;
        }

        public String getParam() {
            return param;
        }

        public void setLocation(String location) {
            this.location = location;
        }

        public String getLocation() {
            return location;
        }
    }
}