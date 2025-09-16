package com.urway.careership_android.LiveFeeds.WebServices;

import android.util.Log;

import com.google.gson.Gson;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.Utils.ApiMethod;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.IWebCallback;

import java.util.ArrayList;

import cz.msebera.android.httpclient.Header;


/**
 * Created by bilalahmed on 04/05/2018.
 * bilalahmed.cs@live.com
 */

public class Connections_WebHit_GET_getInterestedUserProfile {

    private AsyncHttpClient mClient = new AsyncHttpClient();
    public static ResponseModel responseObject = null;
    public static String strResponseFinal = null;

    public void getAllConnectedUsers(final IWebCallback iWebCallback, String _userId) {

        String myUrl = AppConfig.getInstance().getBaseUrlApi() + ApiMethod.GET.getInterestedUserProfile+"/"+_userId;
        Log.d("LOG_C", "get user profile: "+myUrl);
        mClient.addHeader(ApiMethod.HEADER.Authentication, AppConfig.getInstance().mUser.Authorization);
        mClient.setTimeout(AppConstt.LIMIT_TIMOUT_MILLIS);
        mClient.get(myUrl, new AsyncHttpResponseHandler() {
                    @Override
                    public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                        String strResponse;
                        try {
                            Gson gson = new Gson();
                            strResponse = new String(responseBody, "UTF-8");

                            strResponseFinal = strResponse;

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

            private String status;
            private float statusCode;
            private String message;
            Data data;
            private String error = null;


            // Getter Methods

            public String getStatus() {
                return status;
            }

            public float getStatusCode() {
                return statusCode;
            }

            public String getMessage() {
                return message;
            }

            public Data getData() {
                return data;
            }

            public String getError() {
                return error;
            }

            // Setter Methods

            public void setStatus(String status) {
                this.status = status;
            }

            public void setStatusCode(float statusCode) {
                this.statusCode = statusCode;
            }

            public void setMessage(String message) {
                this.message = message;
            }

            public void setData(Data dataObject) {
                this.data = dataObject;
            }

            public void setError(String error) {
                this.error = error;
            }
        }
        public class Data {
            String full_name;
            String email;
            String phone;
            String gender;
            String identify_heritage_ethnicity;
            String currently_do;
            String country_of_joining;
            String industry_experience;
            String thing_you_support;
            String nationality;
            String about;
//            String other_question_answer;
            String verification_image;
            String image;
            String interestTags;

            String role;

            public void setRole(String role) {
                this.role = role;
            }

            public String getRole() {
                return role;
            }

            public void setCurrently_do(String currently_do) {
                this.currently_do = currently_do;
            }

            public String getCurrently_do() {
                return currently_do;
            }

            public void setFull_name(String full_name) {
                this.full_name = full_name;
            }

            public String getFull_name() {
                return full_name;
            }

            public void setCountry_of_joining(String country_of_joining) {
                this.country_of_joining = country_of_joining;
            }

            public String getCountry_of_joining() {
                return country_of_joining;
            }

            public void setEmail(String email) {
                this.email = email;
            }

            public String getEmail() {
                return email;
            }

            public void setGender(String gender) {
                this.gender = gender;
            }

            public String getGender() {
                return gender;
            }

            public void setIdentify_heritage_ethnicity(String identify_heritage_ethnicity) {
                this.identify_heritage_ethnicity = identify_heritage_ethnicity;
            }

            public String getIdentify_heritage_ethnicity() {
                return identify_heritage_ethnicity;
            }

            public void setIndustry_experience(String industry_experience) {
                this.industry_experience = industry_experience;
            }

            public String getAbout() {
                return about;
            }

            public void setPhone(String phone) {
                this.phone = phone;
            }

            public String getIndustry_experience() {
                return industry_experience;
            }

            public void setImage(String image) {
                this.image = image;
            }

            public String getNationality() {
                return nationality;
            }

            public void setThing_you_support(String thing_you_support) {
                this.thing_you_support = thing_you_support;
            }

            public void setAbout(String about) {
                this.about = about;
            }

            public String getPhone() {
                return phone;
            }

            public void setInterestTags(String interestTags) {
                this.interestTags = interestTags;
            }

            public String getThing_you_support() {
                return thing_you_support;
            }

            public void setNationality(String nationality) {
                this.nationality = nationality;
            }

            public String getImage() {
                return image;
            }

//            public void setOther_question_answer(String other_question_answer) {
//                this.other_question_answer = other_question_answer;
//            }

            public String getInterestTags() {
                return interestTags;
            }

            public void setVerification_image(String verification_image) {
                this.verification_image = verification_image;
            }

//            public String getOther_question_answer() {
//                return other_question_answer;
//            }

            public String getVerification_image() {
                return verification_image;
            }
        }



}
