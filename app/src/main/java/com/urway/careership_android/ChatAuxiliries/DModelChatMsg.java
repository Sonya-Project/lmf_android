package com.urway.careership_android.ChatAuxiliries;



/**
 * Created by indus on 4/19/2018.
 */

public class DModelChatMsg {
    private String name;
    private String from;
    private String msgType;
    private String msg;
    private String picture;
    private String latlngAddress;
    private String createdAt;

    public DModelChatMsg() {
        this.name = "";
        this.from = "";
        this.msgType = "";
        this.msg = "";
        this.picture = "";
        this.latlngAddress = null;
        this.createdAt = "";
    }


    public DModelChatMsg(String name, String from, String msgType, String msg, String picture,
                         String latlngAddress, String createdAt) {
        this.name = name;
        this.from = from;
        this.msgType = msgType;
        this.msg = msg;
        this.picture = picture;
        this.latlngAddress = latlngAddress;
        this.createdAt = createdAt;
    }

    public String getName() {
        return name;
    }

    public String getFrom() {
        return from;
    }

    public String getMsgType() {
        return msgType;
    }

    public String getMsg() {
        return msg;
    }

    public String getPicture() {
        return picture;
    }

    public String getLatlngAddress() {
        return latlngAddress;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    //
//    public String getMsgType() {
//        return this.msgType;
//    }
//
//    public void setMsgType(String msgType) {
//        this.msgType = msgType;
//    }
//
//    public DModelChatMsg() {
//        msg = "";
//        name = "";
//        from = "";
//        msgType = "";
//    }
//
//
//    public ArrayList<Double> getLoc() {
//        return this.loc;
//    }
//
//    public void setLoc(ArrayList<Double> loc) {
//        this.loc = loc;
//    }
//
//    public String getMsg() {
//        return msg;
//    }
//
//    public void setMsg(String msg) {
//        this.msg = msg;
//    }
//
//    public String getFrom() {
//        return from;
//    }
//
//    public void setFrom(String from) {
//        this.from = from;
//    }
//
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//
//    public String getCreatedAt() {
//        return createdAt;
//    }
//
//    public void setCreatedAt(String createdAt) {
//        this.createdAt = createdAt;
//    }

}
