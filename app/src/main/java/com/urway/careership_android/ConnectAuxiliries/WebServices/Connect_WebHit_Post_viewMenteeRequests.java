package com.urway.careership_android.ConnectAuxiliries.WebServices;

import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.Utils.ApiMethod;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.IWebCallback;

import java.util.List;

import cz.msebera.android.httpclient.Header;

public class Connect_WebHit_Post_viewMenteeRequests {

    private AsyncHttpClient mClient = new AsyncHttpClient();
    public static ResponseModel responseObject = null;

    public void getMenteeRequests(final IWebCallback iWebCallback) {

        String myUrl = AppConfig.getInstance().getBaseUrlApi() + ApiMethod.GET.getMenteeRequests;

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

    public class ResponseModel {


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

            private String social_links;

            private String about;

            private String other_question_answer;

            private String verification_image;

            private String image;

            private String password_reset_code;

            private String verification_status;

            private String profile_verification_status;

            private String status;

            private String role;

            private String device_type;

            private String device_id;

            private String device_info;

            private String app_version;

            private int profile_image_pose_id;

            private String pose_image_verification_status;

            private String is_active;

            private String socket_id;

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

            public void setSocial_links(String social_links) {
                this.social_links = social_links;
            }

            public String getSocial_links() {
                return this.social_links;
            }

            public void setAbout(String about) {
                this.about = about;
            }

            public String getAbout() {
                return this.about;
            }

            public void setOther_question_answer(String other_question_answer) {
                this.other_question_answer = other_question_answer;
            }

            public String getOther_question_answer() {
                return this.other_question_answer;
            }

            public void setVerification_image(String verification_image) {
                this.verification_image = verification_image;
            }

            public String getVerification_image() {
                return this.verification_image;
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

            public void setProfile_verification_status(String profile_verification_status) {
                this.profile_verification_status = profile_verification_status;
            }

            public String getProfile_verification_status() {
                return this.profile_verification_status;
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

            public void setDevice_type(String device_type) {
                this.device_type = device_type;
            }

            public String getDevice_type() {
                return this.device_type;
            }

            public void setDevice_id(String device_id) {
                this.device_id = device_id;
            }

            public String getDevice_id() {
                return this.device_id;
            }

            public void setDevice_info(String device_info) {
                this.device_info = device_info;
            }

            public String getDevice_info() {
                return this.device_info;
            }

            public void setApp_version(String app_version) {
                this.app_version = app_version;
            }

            public String getApp_version() {
                return this.app_version;
            }

            public void setProfile_image_pose_id(int profile_image_pose_id) {
                this.profile_image_pose_id = profile_image_pose_id;
            }

            public int getProfile_image_pose_id() {
                return this.profile_image_pose_id;
            }

            public void setPose_image_verification_status(String pose_image_verification_status) {
                this.pose_image_verification_status = pose_image_verification_status;
            }

            public String getPose_image_verification_status() {
                return this.pose_image_verification_status;
            }

            public void setIs_active(String is_active) {
                this.is_active = is_active;
            }

            public String getIs_active() {
                return this.is_active;
            }

            public void setSocket_id(String socket_id) {
                this.socket_id = socket_id;
            }

            public String getSocket_id() {
                return this.socket_id;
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

        public class Mentee_request_form {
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

            private String mentor_request_id;

            private int user_id;

            private String created_at;

            private String updated_at;

            private User user;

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

            public void setEthnicity(String ethnicity) {
                this.ethnicity = ethnicity;
            }

            public String getEthnicity() {
                return this.ethnicity;
            }

            public void setIdentify(String identify) {
                this.identify = identify;
            }

            public String getIdentify() {
                return this.identify;
            }

            public void setCurrently_do(String currently_do) {
                this.currently_do = currently_do;
            }

            public String getCurrently_do() {
                return this.currently_do;
            }

            public void setCountry(String country) {
                this.country = country;
            }

            public String getCountry() {
                return this.country;
            }

            public void setLinked_url(String linked_url) {
                this.linked_url = linked_url;
            }

            public String getLinked_url() {
                return this.linked_url;
            }

            public void setIndustry(String industry) {
                this.industry = industry;
            }

            public String getIndustry() {
                return this.industry;
            }

            public void setSupport(String support) {
                this.support = support;
            }

            public String getSupport() {
                return this.support;
            }

            public void setCurrently_working(String currently_working) {
                this.currently_working = currently_working;
            }

            public String getCurrently_working() {
                return this.currently_working;
            }

            public void setProgramme(String programme) {
                this.programme = programme;
            }

            public String getProgramme() {
                return this.programme;
            }

            public void setMinimum_contribution(String minimum_contribution) {
                this.minimum_contribution = minimum_contribution;
            }

            public String getMinimum_contribution() {
                return this.minimum_contribution;
            }

            public void setStatus(String status) {
                this.status = status;
            }

            public String getStatus() {
                return this.status;
            }

            public void setMentor_request_id(String mentor_request_id) {
                this.mentor_request_id = mentor_request_id;
            }

            public String getMentor_request_id() {
                return this.mentor_request_id;
            }

            public void setUser_id(int user_id) {
                this.user_id = user_id;
            }

            public int getUser_id() {
                return this.user_id;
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

            public void setUser(User user) {
                this.user = user;
            }

            public User getUser() {
                return this.user;
            }
        }

        public class Data1 {
            private int id;

            private int mentee_request_id;

            private int mentee_user_id;

            private int mentor_request_id;

            private int mentor_user_id;

            private String message;

            private String status;

            private String created_at;

            private String updated_at;

            private Mentee_request_form mentee_request_form;

            public void setId(int id) {
                this.id = id;
            }

            public int getId() {
                return this.id;
            }

            public void setMentee_request_id(int mentee_request_id) {
                this.mentee_request_id = mentee_request_id;
            }

            public int getMentee_request_id() {
                return this.mentee_request_id;
            }

            public void setMentee_user_id(int mentee_user_id) {
                this.mentee_user_id = mentee_user_id;
            }

            public int getMentee_user_id() {
                return this.mentee_user_id;
            }

            public void setMentor_request_id(int mentor_request_id) {
                this.mentor_request_id = mentor_request_id;
            }

            public int getMentor_request_id() {
                return this.mentor_request_id;
            }

            public void setMentor_user_id(int mentor_user_id) {
                this.mentor_user_id = mentor_user_id;
            }

            public int getMentor_user_id() {
                return this.mentor_user_id;
            }

            public void setMessage(String message) {
                this.message = message;
            }

            public String getMessage() {
                return this.message;
            }

            public void setStatus(String status) {
                this.status = status;
            }

            public String getStatus() {
                return this.status;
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

            public void setMentee_request_form(Mentee_request_form mentee_request_form) {
                this.mentee_request_form = mentee_request_form;
            }

            public Mentee_request_form getMentee_request_form() {
                return this.mentee_request_form;
            }
        }

        public class Pagination {
            private int page;

            private int pages;

            private int count;

            private int per_page;

            private String sort_by;

            private String sort_order;

            public void setPage(int page) {
                this.page = page;
            }

            public int getPage() {
                return this.page;
            }

            public void setPages(int pages) {
                this.pages = pages;
            }

            public int getPages() {
                return this.pages;
            }

            public void setCount(int count) {
                this.count = count;
            }

            public int getCount() {
                return this.count;
            }

            public void setPer_page(int per_page) {
                this.per_page = per_page;
            }

            public int getPer_page() {
                return this.per_page;
            }

            public void setSort_by(String sort_by) {
                this.sort_by = sort_by;
            }

            public String getSort_by() {
                return this.sort_by;
            }

            public void setSort_order(String sort_order) {
                this.sort_order = sort_order;
            }

            public String getSort_order() {
                return this.sort_order;
            }
        }

        public class Data {
            private List<Data1> data;

            private Pagination pagination;

            public void setData(List<Data1> data) {
                this.data = data;
            }

            public List<Data1> getData() {
                return this.data;
            }

            public void setPagination(Pagination pagination) {
                this.pagination = pagination;
            }

            public Pagination getPagination() {
                return this.pagination;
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
