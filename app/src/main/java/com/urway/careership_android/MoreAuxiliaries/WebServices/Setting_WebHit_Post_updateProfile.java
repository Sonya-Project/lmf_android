package com.urway.careership_android.MoreAuxiliaries.WebServices;

import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.Utils.ApiMethod;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.IWebCallback;

import org.json.JSONObject;

import java.io.File;
import java.io.FileNotFoundException;

import cz.msebera.android.httpclient.Header;


/**
 * Created by bilalahmed on 04/05/2018.
 * bilalahmed.cs@live.com
 */

public class Setting_WebHit_Post_updateProfile {

    private AsyncHttpClient mClient = new AsyncHttpClient();
    public static ResponseModel responseObject = null;

    public void updateProfile(final IWebCallback iWebCallback, String name, String phonenum, JSONObject _socialLinks,
                              JSONObject _otherQuestionAnswers, String _about, String _gender,
                              String _identify, String _currentlyDo, String _country, String _experience, String _thingsYouSupport,
                              File _file) {

        String myUrl = AppConfig.getInstance().getBaseUrlApi() + ApiMethod.POST.updateProfile;
        RequestParams params = new RequestParams();
        if (name.length() > 0)
            params.put("full_name", name);
        if (phonenum.length() > 0)
            params.put("phone", phonenum);
        if (_socialLinks != null)
            params.put("social_links", _socialLinks);
        if (_otherQuestionAnswers != null)
            params.put("other_question_answer", _otherQuestionAnswers);
        if (_about.length() > 0)
            params.put("about", _about);
        if (_gender.length() > 0) {

            String gender = "";
            if (_gender.equalsIgnoreCase("Female")) {
                gender = "female";
            } else if (_gender.equalsIgnoreCase("Male")) {
                gender = "male";
            } else if (_gender.equalsIgnoreCase("Non Binary")) {
                gender = "non_binary";
            } else if (_gender.equalsIgnoreCase("Gender Fluid")) {
                gender = "gender_fluid";
            } else if (_gender.equalsIgnoreCase("Other")) {
                gender = "other";
            } else {
                gender = "other";
            }
            params.put("gender", gender);

        }

        if (_identify.length() > 0)
            params.put("identify_heritage_ethnicity", _identify);
        if (_currentlyDo.length() > 0)
            params.put("currently_do", _currentlyDo);
        if (_country.length() > 0)
            params.put("country_of_joining", _country);
        if (_experience.length() > 0)
            params.put("industry_experience", _experience);
        if (_thingsYouSupport.length() > 0)
            params.put("thing_you_support", _thingsYouSupport);
        if (_country.length() > 0)
            params.put("nationality", _country);
        params.put("device_type", "android");
        params.put("device_id", "32131");

        if (_file != null) {
            try {
                params.put("image", _file);
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
        }

        mClient.addHeader(ApiMethod.HEADER.Authentication, AppConfig.getInstance().mUser.Authorization);
        mClient.setMaxRetriesAndTimeout(AppConstt.LIMIT_API_RETRY, AppConstt.LIMIT_TIMOUT_MILLIS);
        mClient.setTimeout(AppConstt.LIMIT_TIMOUT_MILLIS);
        mClient.put(myUrl, params, new AsyncHttpResponseHandler() {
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
                                    AppConfig.getInstance().mUser.FullName = responseObject.getData().getUser().getFull_name();
                                    AppConfig.getInstance().mUser.Image = responseObject.getData().getUser().getImage();
//                                    AppConfig.getInstance().mUser.Phone = phonenum;
                                    AppConfig.getInstance().saveUserProfile();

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

        public class User {
            private int id;

            private String full_name;

            private String email;

            private String phone;

            private String gender;

            private String identify_heritage_ethnicity;

            private String currently_do;

            private String country_of_joining;

            private String industry_experience;

            private String thing_you_support;

            private String nationality;

            private String image;

            private String password_reset_code;

            private String verification_status;

            private String status;

            private String role;

            private String created_at;

            private String updated_at;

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

            public void setPhone(String phone) {
                this.phone = phone;
            }

            public String getPhone() {
                return this.phone;
            }

            public void setGender(String gender) {
                this.gender = gender;
            }

            public String getGender() {
                return this.gender;
            }

            public void setIdentify_heritage_ethnicity(String identify_heritage_ethnicity) {
                this.identify_heritage_ethnicity = identify_heritage_ethnicity;
            }

            public String getIdentify_heritage_ethnicity() {
                return this.identify_heritage_ethnicity;
            }

            public void setCurrently_do(String currently_do) {
                this.currently_do = currently_do;
            }

            public String getCurrently_do() {
                return this.currently_do;
            }

            public void setCountry_of_joining(String country_of_joining) {
                this.country_of_joining = country_of_joining;
            }

            public String getCountry_of_joining() {
                return this.country_of_joining;
            }

            public void setIndustry_experience(String industry_experience) {
                this.industry_experience = industry_experience;
            }

            public String getIndustry_experience() {
                return this.industry_experience;
            }

            public void setThing_you_support(String thing_you_support) {
                this.thing_you_support = thing_you_support;
            }

            public String getThing_you_support() {
                return this.thing_you_support;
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

            public void setPassword_reset_code(String password_reset_code) {
                this.password_reset_code = password_reset_code;
            }

            public String getPassword_reset_code() {
                return this.password_reset_code;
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

            public void setRole(String role) {
                this.role = role;
            }

            public String getRole() {
                return this.role;
            }

            public void setCreated_at(String created_at) {
                this.created_at = created_at;
            }

            public String getCreated_at() {
                return this.created_at;
            }

            public void setUpdated_at(String updated_at) {
                this.updated_at = updated_at;
            }

            public String getUpdated_at() {
                return this.updated_at;
            }
        }

        public class Data {
            private User user;

            public void setUser(User user) {
                this.user = user;
            }

            public User getUser() {
                return this.user;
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
