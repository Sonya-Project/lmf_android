package com.urway.careership_android.IntroAuxiliaries.WebServices;

import android.util.Log;

import com.google.gson.Gson;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.Utils.ApiMethod;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.IWebCallback;

import cz.msebera.android.httpclient.Header;


/**
 * Created by bilalahmed on 04/05/2018.
 * bilalahmed.cs@live.com
 */

public class Intro_WebHit_Post_Signup {

    private AsyncHttpClient mClient = new AsyncHttpClient();
    public static ResponseModel responseObject = null;

    public void postRegister(final IWebCallback iWebCallback) {

        String myUrl = AppConfig.getInstance().getBaseUrlApi() + ApiMethod.POST.addUser;
        RequestParams params = new RequestParams();
        params.put("full_name", AppConfig.getInstance().mTempNewUser.Name);
        params.put("email", AppConfig.getInstance().mTempNewUser.Email);
        params.put("password", AppConfig.getInstance().mTempNewUser.Password);

        mClient.addHeader(ApiMethod.HEADER.Authentication, AppConstt.Auth.default_auth);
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

                                        AppConfig.getInstance().mUser.User_Id = responseObject.getData().getUser().getId();
                                        AppConfig.getInstance().mUser.FullName = responseObject.getData().getUser().getFull_name();
                                        AppConfig.getInstance().mUser.verificationStatus = responseObject.getData().getUser().getVerification_status();
                                        AppConfig.getInstance().mUser.Email = responseObject.getData().getUser().getEmail();
                                        AppConfig.getInstance().mUser.isLoggedIn = true;
                                        AppConfig.getInstance().mUser.Authorization = responseObject.getData().getAuthentication();
//
                                        AppConfig.getInstance().saveUserProfile();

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


        public class User {
            private String gender;

            private String nationality;

            private String image;

            private String verification_status;

            private String status;

            private int id;

            private String full_name;

            private String email;

            private String updated_at;

            private String created_at;

            public void setGender(String gender) {
                this.gender = gender;
            }

            public String getGender() {
                return this.gender;
            }

            public void setNationality(String nationality) {
                this.nationality = nationality;
            }

            public String getNationality() {
                return this.nationality;
            }

            public void setImage(String image) {
                this.image = image;
            }

            public String getImage() {
                return this.image;
            }

            public void setVerification_status(String verification_status) {
                this.verification_status = verification_status;
            }

            public String getVerification_status() {
                return this.verification_status;
            }

            public void setStatus(String status) {
                this.status = status;
            }

            public String getStatus() {
                return this.status;
            }

            public void setId(int id) {
                this.id = id;
            }

            public int getId() {
                return this.id;
            }

            public void setFull_name(String full_name) {
                this.full_name = full_name;
            }

            public String getFull_name() {
                return this.full_name;
            }

            public void setEmail(String email) {
                this.email = email;
            }

            public String getEmail() {
                return this.email;
            }

            public void setUpdated_at(String updated_at) {
                this.updated_at = updated_at;
            }

            public String getUpdated_at() {
                return this.updated_at;
            }

            public void setCreated_at(String created_at) {
                this.created_at = created_at;
            }

            public String getCreated_at() {
                return this.created_at;
            }
        }

        public class Data {
            private User user;

            private String authentication;

            public void setUser(User user) {
                this.user = user;
            }

            public User getUser() {
                return this.user;
            }

            public void setAuthentication(String authentication) {
                this.authentication = authentication;
            }

            public String getAuthentication() {
                return this.authentication;
            }
        }

        private String status;

        private int statusCode;

        private String message;

        private Data data;

        private String error;

        public void setStatus(String status) {
            this.status = status;
        }

        public String getStatus() {
            return this.status;
        }

        public void setStatusCode(int statusCode) {
            this.statusCode = statusCode;
        }

        public int getStatusCode() {
            return this.statusCode;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public String getMessage() {
            return this.message;
        }

        public void setData(Data data) {
            this.data = data;
        }

        public Data getData() {
            return this.data;
        }

        public void setError(String error) {
            this.error = error;
        }

        public String getError() {
            return this.error;
        }
    }


}
