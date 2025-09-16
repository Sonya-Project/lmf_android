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



public class Home_WebHit_GET_defaults {

    private AsyncHttpClient mClient = new AsyncHttpClient();
    public static ResponseModel responseObject = null;

    public void getHome(final IWebCallback iWebCallback) {

        String myUrl = AppConfig.getInstance().getBaseUrlApi() + ApiMethod.GET.getDefaults;
        String auth = AppConfig.getInstance().mUser.Authorization;

        Log.d("LOG_C", "getHome: "+myUrl);
        Log.d("LOG_C", "user defaults called: "+myUrl);
        Log.d("LOG_C", "auth: "+auth);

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

                            Log.d("LOG_C", "onSuccess: user defaults " + strResponse);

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
            private String role;

            private String isRequestedForm;

            private String mentorRequestId;

            private String mentorRequestStatus;

            private String menteeRequestId;

            private String menteeRequestStatus;
            private boolean subscriptionStatus;

            public void setSubscriptionStatus(boolean subscriptionStatus) {
                this.subscriptionStatus = subscriptionStatus;
            }

            public boolean isSubscriptionStatus() {
                return subscriptionStatus;
            }

            public void setRole(String role){
                this.role = role;
            }
            public String getRole(){
                return this.role;
            }
            public void setIsRequestedForm(String isRequestedForm){
                this.isRequestedForm = isRequestedForm;
            }
            public String getIsRequestedForm(){
                return this.isRequestedForm;
            }
            public void setMentorRequestId(String mentorRequestId){
                this.mentorRequestId = mentorRequestId;
            }
            public String getMentorRequestId(){
                return this.mentorRequestId;
            }
            public void setMentorRequestStatus(String mentorRequestStatus){
                this.mentorRequestStatus = mentorRequestStatus;
            }
            public String getMentorRequestStatus(){
                return this.mentorRequestStatus;
            }
            public void setMenteeRequestId(String menteeRequestId){
                this.menteeRequestId = menteeRequestId;
            }
            public String getMenteeRequestId(){
                return this.menteeRequestId;
            }
            public void setMenteeRequestStatus(String menteeRequestStatus){
                this.menteeRequestStatus = menteeRequestStatus;
            }
            public String getMenteeRequestStatus(){
                return this.menteeRequestStatus;
            }
        }

        public class Data
        {
            private User user;

            public void setUser(User user){
                this.user = user;
            }
            public User getUser(){
                return this.user;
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
