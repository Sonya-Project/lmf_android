package com.urway.careership_android.ChatAuxiliries;

import java.util.List;

/**
 * Created by bilalahmed on 30/07/2018.
 * bilalahmed.cs@live.com
 */

public class RModel_GetMessages {

    public class Chat {
        private String to;

        private String from;

        private String user_name;

        private String user_profile_picture;

        private String rider_name;

        private String rider_profile_picture;

        private String message;

        private String date;

        public void setTo(String to) {
            this.to = to;
        }

        public String getTo() {
            return this.to;
        }

        public void setFrom(String from) {
            this.from = from;
        }

        public String getFrom() {
            return this.from;
        }

        public void setUser_name(String user_name) {
            this.user_name = user_name;
        }

        public String getUser_name() {
            return this.user_name;
        }

        public void setUser_profile_picture(String user_profile_picture) {
            this.user_profile_picture = user_profile_picture;
        }

        public String getUser_profile_picture() {
            return this.user_profile_picture;
        }

        public void setRider_name(String rider_name) {
            this.rider_name = rider_name;
        }

        public String getRider_name() {
            return this.rider_name;
        }

        public void setRider_profile_picture(String rider_profile_picture) {
            this.rider_profile_picture = rider_profile_picture;
        }

        public String getRider_profile_picture() {
            return this.rider_profile_picture;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public String getMessage() {
            return this.message;
        }

        public void setDate(String date) {
            this.date = date;
        }

        public String getDate() {
            return date;
        }
    }

    public class Data {
        private int order_id;

        private List<Chat> chat;

        public void setOrder_id(int order_id) {
            this.order_id = order_id;
        }

        public int getOrder_id() {
            return this.order_id;
        }

        public void setChat(List<Chat> chat) {
            this.chat = chat;
        }

        public List<Chat> getChat() {
            return this.chat;
        }
    }

    private Data data;

    public void setData(Data data) {
        this.data = data;
    }

    public Data getData() {
        return this.data;
    }


}