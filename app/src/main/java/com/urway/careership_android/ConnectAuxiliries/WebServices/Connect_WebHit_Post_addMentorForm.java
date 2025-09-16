package com.urway.careership_android.ConnectAuxiliries.WebServices;

import android.util.Log;

import com.google.gson.Gson;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;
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

public class Connect_WebHit_Post_addMentorForm {

    private AsyncHttpClient mClient = new AsyncHttpClient();
    public static ResponseModel responseObject = null;

    public void addMentorForm(final IWebCallback iWebCallback) {

        String myUrl = AppConfig.getInstance().getBaseUrlApi() + ApiMethod.POST.addMentorForm;
        RequestParams params = new RequestParams();
        params.put("full_name", AppConfig.getInstance().mTempMentorForm.getName());
        params.put("email", AppConfig.getInstance().mTempMentorForm.getEmail());
        params.put("ethnicity", AppConfig.getInstance().mTempMentorForm.getEthnicity());
        params.put("identify", AppConfig.getInstance().mTempMentorForm.getIdentity());
        params.put("currently_do", AppConfig.getInstance().mTempMentorForm.getCurrentlyDo());
        params.put("country", AppConfig.getInstance().mTempMentorForm.getCoountry());
        params.put("linked_url", AppConfig.getInstance().mTempMentorForm.getLinkedinUrl());
        params.put("industry", AppConfig.getInstance().mTempMentorForm.getIndustory());
        params.put("support", AppConfig.getInstance().mTempMentorForm.getSupport());
        params.put("currently_work", AppConfig.getInstance().mTempMentorForm.getCurrentlyWork());
        params.put("programme", AppConfig.getInstance().mTempMentorForm.getProgramm());
        params.put("minimum_contribution", "");

        Log.d("LOG_C", "addMentorForm: "+params.toString());

        mClient.addHeader(ApiMethod.HEADER.Authentication, AppConfig.getInstance().mUser.Authorization);
        mClient.setMaxRetriesAndTimeout(AppConstt.LIMIT_API_RETRY, AppConstt.LIMIT_TIMOUT_MILLIS);
        mClient.setTimeout(AppConstt.LIMIT_TIMOUT_MILLIS);
        mClient.post(myUrl, params, new AsyncHttpResponseHandler() {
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

        public class Data
        {
            private String industry;

            private String university;

            private String instructor;

            private String last_date;

            private String duration;

            private String bio;

            private String mentoring_guide;

            private String terms_condition;

            private String image;

            private String status;

            private int id;

            private String full_name;

            private String email;

            private String ethnicity;

            private String identify;

            private String currently_do;

            private String country;

            private String linked_url;

            private String support;

            private String currently_work;

            private String programme;

            private String minimum_contribution;

            private int user_id;

            private String updated_at;

            private String created_at;

            public void setIndustry(String industry){
                this.industry = industry;
            }
            public String getIndustry(){
                return this.industry;
            }
            public void setUniversity(String university){
                this.university = university;
            }
            public String getUniversity(){
                return this.university;
            }
            public void setInstructor(String instructor){
                this.instructor = instructor;
            }
            public String getInstructor(){
                return this.instructor;
            }
            public void setLast_date(String last_date){
                this.last_date = last_date;
            }
            public String getLast_date(){
                return this.last_date;
            }
            public void setDuration(String duration){
                this.duration = duration;
            }
            public String getDuration(){
                return this.duration;
            }
            public void setBio(String bio){
                this.bio = bio;
            }
            public String getBio(){
                return this.bio;
            }
            public void setMentoring_guide(String mentoring_guide){
                this.mentoring_guide = mentoring_guide;
            }
            public String getMentoring_guide(){
                return this.mentoring_guide;
            }
            public void setTerms_condition(String terms_condition){
                this.terms_condition = terms_condition;
            }
            public String getTerms_condition(){
                return this.terms_condition;
            }
            public void setImage(String image){
                this.image = image;
            }
            public String getImage(){
                return this.image;
            }
            public void setStatus(String status){
                this.status = status;
            }
            public String getStatus(){
                return this.status;
            }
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
            public void setSupport(String support){
                this.support = support;
            }
            public String getSupport(){
                return this.support;
            }
            public void setCurrently_work(String currently_work){
                this.currently_work = currently_work;
            }
            public String getCurrently_work(){
                return this.currently_work;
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
            public void setUser_id(int user_id){
                this.user_id = user_id;
            }
            public int getUser_id(){
                return this.user_id;
            }
            public void setUpdated_at(String updated_at){
                this.updated_at = updated_at;
            }
            public String getUpdated_at(){
                return this.updated_at;
            }
            public void setCreated_at(String created_at){
                this.created_at = created_at;
            }
            public String getCreated_at(){
                return this.created_at;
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
