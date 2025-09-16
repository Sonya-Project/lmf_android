package com.urway.careership_android.ChatAuxiliries.WebServices;

import android.util.Log;

import com.google.gson.Gson;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.Utils.ApiMethod;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.IWebCallback;

import java.util.ArrayList;
import java.util.List;

import cz.msebera.android.httpclient.Header;


/**
 * Created by bilalahmed on 04/05/2018.
 * bilalahmed.cs@live.com
 */

public class Chat_WebHit_GET_chatHomePage {

    private AsyncHttpClient mClient = new AsyncHttpClient();
    public static ResponseModel responseObject = null;

    public void getChatAllMessages(final IWebCallback iWebCallback) {

        String myUrl = AppConfig.getInstance().getBaseUrlApi() + ApiMethod.GET.chatHomePage;

        mClient.addHeader(ApiMethod.HEADER.Authentication, AppConfig.getInstance().mUser.Authorization);
        mClient.setTimeout(AppConstt.LIMIT_TIMOUT_MILLIS);
        mClient.get(myUrl, new AsyncHttpResponseHandler() {
                    @Override
                    public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                        String strResponse;
                        try {
                            Gson gson = new Gson();
                            strResponse = new String(responseBody, "UTF-8");

                            responseObject = gson.fromJson(strResponse, ResponseModel.class);

                            Log.d("LOG_CT", "onSuccess: " + strResponse);

                            switch (statusCode) {

                                case AppConstt.ServerStatus.OK:
                                case AppConstt.ServerStatus.CREATED:

                                    if (responseObject.getStatus().equalsIgnoreCase("success")) {
                                        //Save user signup data
                                        Log.d("LOG_C", "success called: ");

                                        iWebCallback.onWebResult(true, responseObject.getMessage());
                                    } else {
                                        Log.d("LOG_C", "error called: ");
                                        iWebCallback.onWebResult(false, responseObject.getMessage());
                                    }
                                    break;

                                default:
                                    AppConfig.getInstance().parsErrorMessage(iWebCallback, responseBody);
                                    break;
                            }

                        } catch (Exception ex) {
                            ex.printStackTrace();
                            Log.d("LOG_C", "exception called: ");
                            iWebCallback.onWebException(ex);
                        }
                    }

                    @Override
                    public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable
                            error) {

                        switch (statusCode) {
                            case AppConstt.ServerStatus.NETWORK_ERROR:
                                iWebCallback.onWebResult(false, AppConfig.getInstance().getNetworkErrorMessage());
                                break;

                            case AppConstt.ServerStatus.FORBIDDEN:
                            case AppConstt.ServerStatus.UNAUTHORIZED:
                            default:
                                AppConfig.getInstance().parsErrorMessage(iWebCallback, responseBody);
                                break;
                        }
                    }
                }

        );
    }


    public final class ResponseModel {

        public class ParticipantsToUsers
        {
            private int id;

            private String full_name;

            private String email;

            private String image;

            private String nationality;

            private String currently_do;

            private String latitude;

            private String longitude;

            public void setId(int id){
                this.id = id;
            }
            public int getId(){
                return this.id;
            }
            public void setFull_name(String full_name){
                this.full_name = full_name;
            }
            public String getFull_name(){
                return this.full_name;
            }
            public void setEmail(String email){
                this.email = email;
            }
            public String getEmail(){
                return this.email;
            }
            public void setImage(String image){
                this.image = image;
            }
            public String getImage(){
                return this.image;
            }
            public void setNationality(String nationality){
                this.nationality = nationality;
            }
            public String getNationality(){
                return this.nationality;
            }
            public void setCurrently_do(String currently_do){
                this.currently_do = currently_do;
            }
            public String getCurrently_do(){
                return this.currently_do;
            }
            public void setLatitude(String latitude){
                this.latitude = latitude;
            }
            public String getLatitude(){
                return this.latitude;
            }
            public void setLongitude(String longitude){
                this.longitude = longitude;
            }
            public String getLongitude(){
                return this.longitude;
            }
        }

        public class ParticipantsFromUsers
        {
            private int id;

            private String full_name;

            private String email;

            private String image;

            private String nationality;

            private String currently_do;

            private String latitude;

            private String longitude;

            public void setId(int id){
                this.id = id;
            }
            public int getId(){
                return this.id;
            }
            public void setFull_name(String full_name){
                this.full_name = full_name;
            }
            public String getFull_name(){
                return this.full_name;
            }
            public void setEmail(String email){
                this.email = email;
            }
            public String getEmail(){
                return this.email;
            }
            public void setImage(String image){
                this.image = image;
            }
            public String getImage(){
                return this.image;
            }
            public void setNationality(String nationality){
                this.nationality = nationality;
            }
            public String getNationality(){
                return this.nationality;
            }
            public void setCurrently_do(String currently_do){
                this.currently_do = currently_do;
            }
            public String getCurrently_do(){
                return this.currently_do;
            }
            public void setLatitude(String latitude){
                this.latitude = latitude;
            }
            public String getLatitude(){
                return this.latitude;
            }
            public void setLongitude(String longitude){
                this.longitude = longitude;
            }
            public String getLongitude(){
                return this.longitude;
            }
        }

        public class Last_message
        {
            private int id;

            private String type;

            private String message;

            private String status;

            private int from_user_id;

            private int to_user_id;

            private int chat_participant_id;

            private String created_at;

            private String updated_at;

            public void setId(int id){
                this.id = id;
            }
            public int getId(){
                return this.id;
            }
            public void setType(String type){
                this.type = type;
            }
            public String getType(){
                return this.type;
            }
            public void setMessage(String message){
                this.message = message;
            }
            public String getMessage(){
                return this.message;
            }
            public void setStatus(String status){
                this.status = status;
            }
            public String getStatus(){
                return this.status;
            }
            public void setFrom_user_id(int from_user_id){
                this.from_user_id = from_user_id;
            }
            public int getFrom_user_id(){
                return this.from_user_id;
            }
            public void setTo_user_id(int to_user_id){
                this.to_user_id = to_user_id;
            }
            public int getTo_user_id(){
                return this.to_user_id;
            }
            public void setChat_participant_id(int chat_participant_id){
                this.chat_participant_id = chat_participant_id;
            }
            public int getChat_participant_id(){
                return this.chat_participant_id;
            }
            public void setCreated_at(String created_at){
                this.created_at = created_at;
            }
            public String getCreated_at(){
                return this.created_at;
            }
            public void setUpdated_at(String updated_at){
                this.updated_at = updated_at;
            }
            public String getUpdated_at(){
                return this.updated_at;
            }
        }

        public class Messages
        {
            private int id;

            private int from_user_id;

            private int to_user_id;

            private String created_at;

            private String updated_at;

            private ParticipantsFromUsers participantsFromUsers;

            private ParticipantsToUsers participantsToUsers;

            private int unread_messages;

            private Last_message last_message;

            public void setId(int id){
                this.id = id;
            }
            public int getId(){
                return this.id;
            }
            public void setFrom_user_id(int from_user_id){
                this.from_user_id = from_user_id;
            }
            public int getFrom_user_id(){
                return this.from_user_id;
            }
            public void setTo_user_id(int to_user_id){
                this.to_user_id = to_user_id;
            }
            public int getTo_user_id(){
                return this.to_user_id;
            }
            public void setCreated_at(String created_at){
                this.created_at = created_at;
            }
            public String getCreated_at(){
                return this.created_at;
            }
            public void setUpdated_at(String updated_at){
                this.updated_at = updated_at;
            }
            public String getUpdated_at(){
                return this.updated_at;
            }
            public void setParticipantsFromUsers(ParticipantsFromUsers participantsFromUsers){
                this.participantsFromUsers = participantsFromUsers;
            }
            public ParticipantsFromUsers getParticipantsFromUsers(){
                return this.participantsFromUsers;
            }
            public void setParticipantsToUsers(ParticipantsToUsers participantsToUsers){
                this.participantsToUsers = participantsToUsers;
            }
            public ParticipantsToUsers getParticipantsToUsers(){
                return this.participantsToUsers;
            }
            public void setUnread_messages(int unread_messages){
                this.unread_messages = unread_messages;
            }
            public int getUnread_messages(){
                return this.unread_messages;
            }
            public void setLast_message(Last_message last_message){
                this.last_message = last_message;
            }
            public Last_message getLast_message(){
                return this.last_message;
            }
        }

        public class Pagination
        {
            private int page;

            private int pages;

            private int count;

            private int per_page;

            private String sort_by;

            private String sort_order;

            public void setPage(int page){
                this.page = page;
            }
            public int getPage(){
                return this.page;
            }
            public void setPages(int pages){
                this.pages = pages;
            }
            public int getPages(){
                return this.pages;
            }
            public void setCount(int count){
                this.count = count;
            }
            public int getCount(){
                return this.count;
            }
            public void setPer_page(int per_page){
                this.per_page = per_page;
            }
            public int getPer_page(){
                return this.per_page;
            }
            public void setSort_by(String sort_by){
                this.sort_by = sort_by;
            }
            public String getSort_by(){
                return this.sort_by;
            }
            public void setSort_order(String sort_order){
                this.sort_order = sort_order;
            }
            public String getSort_order(){
                return this.sort_order;
            }
        }

        public class Data
        {
            private List<Messages> messages;

            private Pagination pagination;

            public void setMessages(List<Messages> messages){
                this.messages = messages;
            }
            public List<Messages> getMessages(){
                return this.messages;
            }
            public void setPagination(Pagination pagination){
                this.pagination = pagination;
            }
            public Pagination getPagination(){
                return this.pagination;
            }
        }

            private String status;

            private int statusCode;

            private String message;

            private Data data;

            private String error;

            public void setStatus(String status){
                this.status = status;
            }
            public String getStatus(){
                return this.status;
            }
            public void setStatusCode(int statusCode){
                this.statusCode = statusCode;
            }
            public int getStatusCode(){
                return this.statusCode;
            }
            public void setMessage(String message){
                this.message = message;
            }
            public String getMessage(){
                return this.message;
            }
            public void setData(Data data){
                this.data = data;
            }
            public Data getData(){
                return this.data;
            }
            public void setError(String error){
                this.error = error;
            }
            public String getError(){
                return this.error;
            }
    }

}
