package com.urway.careership_android.HomeAuxiliries.WebServices;

import android.util.Log;

import com.google.gson.Gson;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.Utils.ApiMethod;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.IWebCallback;

import java.util.List;

import cz.msebera.android.httpclient.Header;


/**
 * Created by bilalahmed on 04/05/2018.
 * bilalahmed.cs@live.com
 */

public class Home_WebHit_GET_eventDetail {

    private AsyncHttpClient mClient = new AsyncHttpClient();
    public static ResponseModel responseObject = null;

    public void getAllEvents(final IWebCallback iWebCallback, String _id) {

        String myUrl = AppConfig.getInstance().getBaseUrlApi() + ApiMethod.GET.viewAllEvents+"?id="+_id;

        mClient.addHeader(ApiMethod.HEADER.Authentication, AppConfig.getInstance().mUser.Authorization);
        mClient.setMaxRetriesAndTimeout(AppConstt.LIMIT_API_RETRY, AppConstt.LIMIT_TIMOUT_MILLIS);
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

                                        iWebCallback.onWebResult(true, responseObject.getMessage());
                                    } else {
                                        iWebCallback.onWebResult(false, responseObject.getMessage());
                                    }
                                    break;

                                default:
                                    AppConfig.getInstance().parsErrorMessage(iWebCallback, responseBody);
                                    break;
                            }

                        } catch (Exception ex) {
                            ex.printStackTrace();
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

        public class User
        {
            private int id;

            private String full_name;

            private String image;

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
            public void setImage(String image){
                this.image = image;
            }
            public String getImage(){
                return this.image;
            }
        }

        public class User_rsvp
        {
            private int id;

            private int user_id;

            private int event_id;

            private String attending;

            private String created_at;

            private String updated_at;

            private User user;

            public void setId(int id){
                this.id = id;
            }
            public int getId(){
                return this.id;
            }
            public void setUser_id(int user_id){
                this.user_id = user_id;
            }
            public int getUser_id(){
                return this.user_id;
            }
            public void setEvent_id(int event_id){
                this.event_id = event_id;
            }
            public int getEvent_id(){
                return this.event_id;
            }
            public void setAttending(String attending){
                this.attending = attending;
            }
            public String getAttending(){
                return this.attending;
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
            public void setUser(User user){
                this.user = user;
            }
            public User getUser(){
                return this.user;
            }
        }

        public class Events
        {
            private int id;

            private String name;

            private String description;

            private String start_date;

            private String end_date;

            private String meeting_link;

            private String tag_category;

            private String image;

            private int admin_id;

            private String created_at;

            private String updated_at;

            private List<User_rsvp> user_rsvp;

            private String myRSVP;

            public void setId(int id){
                this.id = id;
            }
            public int getId(){
                return this.id;
            }
            public void setName(String name){
                this.name = name;
            }
            public String getName(){
                return this.name;
            }
            public void setDescription(String description){
                this.description = description;
            }
            public String getDescription(){
                return this.description;
            }
            public void setStart_date(String start_date){
                this.start_date = start_date;
            }
            public String getStart_date(){
                return this.start_date;
            }
            public void setEnd_date(String end_date){
                this.end_date = end_date;
            }
            public String getEnd_date(){
                return this.end_date;
            }
            public void setMeeting_link(String meeting_link){
                this.meeting_link = meeting_link;
            }
            public String getMeeting_link(){
                return this.meeting_link;
            }
            public void setTag_category(String tag_category){
                this.tag_category = tag_category;
            }
            public String getTag_category(){
                return this.tag_category;
            }
            public void setImage(String image){
                this.image = image;
            }
            public String getImage(){
                return this.image;
            }
            public void setAdmin_id(int admin_id){
                this.admin_id = admin_id;
            }
            public int getAdmin_id(){
                return this.admin_id;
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
            public void setUser_rsvp(List<User_rsvp> user_rsvp){
                this.user_rsvp = user_rsvp;
            }
            public List<User_rsvp> getUser_rsvp(){
                return this.user_rsvp;
            }
            public void setMyRSVP(String myRSVP){
                this.myRSVP = myRSVP;
            }
            public String getMyRSVP(){
                return this.myRSVP;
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
            private List<Events> events;

            private Pagination pagination;

            public void setEvents(List<Events> events){
                this.events = events;
            }
            public List<Events> getEvents(){
                return this.events;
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
