package com.urway.careership_android.ConnectAuxiliries.WebServices;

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

public class Connect_WebHit_Get_viewMyMentee {

    private AsyncHttpClient mClient = new AsyncHttpClient();
    public static ResponseModel responseObject = null;

    public void getMentorRequests(final IWebCallback iWebCallback) {

        String myUrl = AppConfig.getInstance().getBaseUrlApi() + ApiMethod.GET.viewMyMentee;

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

                            Log.d("LOG_CT", "onSuccess view mentors: " + strResponse);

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

            private String email;

            private String gender;



            private String image;

            private String role;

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
            public void setGender(String gender){
                this.gender = gender;
            }
            public String getGender(){
                return this.gender;
            }

            public void setImage(String image){
                this.image = image;
            }
            public String getImage(){
                return this.image;
            }
            public void setRole(String role){
                this.role = role;
            }
            public String getRole(){
                return this.role;
            }
        }

        public class Mentee_connect_requests
        {
            private int id;

            private int mentee_request_id;

            private int mentee_user_id;

            private int mentor_request_id;

            private int mentor_user_id;

            private String message;

            private String status;

            private String created_at;

            private String updated_at;

            public void setId(int id){
                this.id = id;
            }
            public int getId(){
                return this.id;
            }
            public void setMentee_request_id(int mentee_request_id){
                this.mentee_request_id = mentee_request_id;
            }
            public int getMentee_request_id(){
                return this.mentee_request_id;
            }
            public void setMentee_user_id(int mentee_user_id){
                this.mentee_user_id = mentee_user_id;
            }
            public int getMentee_user_id(){
                return this.mentee_user_id;
            }
            public void setMentor_request_id(int mentor_request_id){
                this.mentor_request_id = mentor_request_id;
            }
            public int getMentor_request_id(){
                return this.mentor_request_id;
            }
            public void setMentor_user_id(int mentor_user_id){
                this.mentor_user_id = mentor_user_id;
            }
            public int getMentor_user_id(){
                return this.mentor_user_id;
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


        public class MenteeDetails
        {
            private int id;

            private String full_name;

            private String email;

            private String ethnicity;

            private String identify;

            private String currently_do;

            private String country;

            private String linked_url;

            private String industry;

            private String support;

            private String currently_working;

            private String programme;

            private String minimum_contribution;

            private String status;

            private int mentor_request_id;

            private int user_id;

            private String created_at;

            private String updated_at;

            private User user;

            private List<Mentee_connect_requests> mentee_connect_requests;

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
            public void setEthnicity(String ethnicity){
                this.ethnicity = ethnicity;
            }
            public String getEthnicity(){
                return this.ethnicity;
            }
            public void setIdentify(String identify){
                this.identify = identify;
            }
            public String getIdentify(){
                return this.identify;
            }
            public void setCurrently_do(String currently_do){
                this.currently_do = currently_do;
            }
            public String getCurrently_do(){
                return this.currently_do;
            }
            public void setCountry(String country){
                this.country = country;
            }
            public String getCountry(){
                return this.country;
            }
            public void setLinked_url(String linked_url){
                this.linked_url = linked_url;
            }
            public String getLinked_url(){
                return this.linked_url;
            }
            public void setIndustry(String industry){
                this.industry = industry;
            }
            public String getIndustry(){
                return this.industry;
            }
            public void setSupport(String support){
                this.support = support;
            }
            public String getSupport(){
                return this.support;
            }
            public void setCurrently_working(String currently_working){
                this.currently_working = currently_working;
            }
            public String getCurrently_working(){
                return this.currently_working;
            }
            public void setProgramme(String programme){
                this.programme = programme;
            }
            public String getProgramme(){
                return this.programme;
            }
            public void setMinimum_contribution(String minimum_contribution){
                this.minimum_contribution = minimum_contribution;
            }
            public String getMinimum_contribution(){
                return this.minimum_contribution;
            }
            public void setStatus(String status){
                this.status = status;
            }
            public String getStatus(){
                return this.status;
            }
            public void setMentor_request_id(int mentor_request_id){
                this.mentor_request_id = mentor_request_id;
            }
            public int getMentor_request_id(){
                return this.mentor_request_id;
            }
            public void setUser_id(int user_id){
                this.user_id = user_id;
            }
            public int getUser_id(){
                return this.user_id;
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
            public void setMentee_connect_requests(List<Mentee_connect_requests> mentee_connect_requests){
                this.mentee_connect_requests = mentee_connect_requests;
            }
            public List<Mentee_connect_requests> getMentee_connect_requests(){
                return this.mentee_connect_requests;
            }
        }

        public class Data
        {
            private MenteeDetails menteeDetails;

            public void setMenteeDetails(MenteeDetails menteeDetails){
                this.menteeDetails = menteeDetails;
            }
            public MenteeDetails getMenteeDetails(){
                return this.menteeDetails;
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
