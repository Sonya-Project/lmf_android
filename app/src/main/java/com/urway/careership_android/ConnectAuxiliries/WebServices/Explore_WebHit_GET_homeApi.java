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

public class Explore_WebHit_GET_homeApi {

    private AsyncHttpClient mClient = new AsyncHttpClient();
    public static ResponseModel responseObject = null;

    public void getHome(final IWebCallback iWebCallback) {

        String myUrl = AppConfig.getInstance().getBaseUrlApi() + ApiMethod.GET.exploreHomeApi;
        String auth = AppConfig.getInstance().mUser.Authorization;

        Log.d("LOG_C", "getHome: "+myUrl);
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
                            case AppConstt.ServerStatus.UNAUTHORIZED:
                                AppConfig.getInstance().navtoLogin();
                                break;
                            case AppConstt.ServerStatus.FORBIDDEN:
                            default:
                                AppConfig.getInstance().parsErrorMessage(iWebCallback, responseBody);
                                break;
                        }
                    }
                }

        );
    }


    public final class ResponseModel {



        public class Quotes
        {
            private int id;

            private String image;

            private String status;

            private String created_at;

            private String updated_at;

            public void setId(int id){
                this.id = id;
            }
            public int getId(){
                return this.id;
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

        public class Resources_attachments
        {
            private int id;

            private String attachment;

            private int resources_id;

            private String created_at;

            private String updated_at;

            public void setId(int id){
                this.id = id;
            }
            public int getId(){
                return this.id;
            }
            public void setAttachment(String attachment){
                this.attachment = attachment;
            }
            public String getAttachment(){
                return this.attachment;
            }
            public void setResources_id(int resources_id){
                this.resources_id = resources_id;
            }
            public int getResources_id(){
                return this.resources_id;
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

        public class Resources
        {
            private int id;

            private String title;

            private String description;

            private String image;

            private String status;

            private int admin_id;

            private String created_at;

            private String updated_at;

            private String deleted_at;

            private List<Resources_attachments> resources_attachments;

            public void setId(int id){
                this.id = id;
            }
            public int getId(){
                return this.id;
            }
            public void setTitle(String title){
                this.title = title;
            }
            public String getTitle(){
                return this.title;
            }
            public void setDescription(String description){
                this.description = description;
            }
            public String getDescription(){
                return this.description;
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
            public void setDeleted_at(String deleted_at){
                this.deleted_at = deleted_at;
            }
            public String getDeleted_at(){
                return this.deleted_at;
            }
            public void setResources_attachments(List<Resources_attachments> resources_attachments){
                this.resources_attachments = resources_attachments;
            }
            public List<Resources_attachments> getResources_attachments(){
                return this.resources_attachments;
            }
        }


        public class UpcomingEvents
        {
            private int id;

            private String name;

            private String description;

            private String start_date;

            private String end_date;

            private String tag_category;

            private String image;

            private int admin_id;

            private String created_at;

            private String updated_at;

            private String deleted_at;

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
            public void setDeleted_at(String deleted_at){
                this.deleted_at = deleted_at;
            }
            public String getDeleted_at(){
                return this.deleted_at;
            }
        }


        public class User
        {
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
            public void setPhone(String phone){
                this.phone = phone;
            }
            public String getPhone(){
                return this.phone;
            }
            public void setGender(String gender){
                this.gender = gender;
            }
            public String getGender(){
                return this.gender;
            }
            public void setIdentify_heritage_ethnicity(String identify_heritage_ethnicity){
                this.identify_heritage_ethnicity = identify_heritage_ethnicity;
            }
            public String getIdentify_heritage_ethnicity(){
                return this.identify_heritage_ethnicity;
            }
            public void setCurrently_do(String currently_do){
                this.currently_do = currently_do;
            }
            public String getCurrently_do(){
                return this.currently_do;
            }
            public void setCountry_of_joining(String country_of_joining){
                this.country_of_joining = country_of_joining;
            }
            public String getCountry_of_joining(){
                return this.country_of_joining;
            }
            public void setIndustry_experience(String industry_experience){
                this.industry_experience = industry_experience;
            }
            public String getIndustry_experience(){
                return this.industry_experience;
            }
            public void setThing_you_support(String thing_you_support){
                this.thing_you_support = thing_you_support;
            }
            public String getThing_you_support(){
                return this.thing_you_support;
            }
            public void setNationality(String nationality){
                this.nationality = nationality;
            }
            public String getNationality(){
                return this.nationality;
            }
            public void setImage(String image){
                this.image = image;
            }
            public String getImage(){
                return this.image;
            }
            public void setPassword_reset_code(String password_reset_code){
                this.password_reset_code = password_reset_code;
            }
            public String getPassword_reset_code(){
                return this.password_reset_code;
            }
            public void setVerification_status(String verification_status){
                this.verification_status = verification_status;
            }
            public String getVerification_status(){
                return this.verification_status;
            }
            public void setStatus(String status){
                this.status = status;
            }
            public String getStatus(){
                return this.status;
            }
            public void setRole(String role){
                this.role = role;
            }
            public String getRole(){
                return this.role;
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




        public class InterestBaseCourseList
        {
            private int interest_tag_id;

            private int course_id;

            private String course_name;

            private String course_rating;

            private String course_image;

            private int category_id;

            private String category_name;

            private String category_image;

            public void setInterest_tag_id(int interest_tag_id){
                this.interest_tag_id = interest_tag_id;
            }
            public int getInterest_tag_id(){
                return this.interest_tag_id;
            }
            public void setCourse_id(int course_id){
                this.course_id = course_id;
            }
            public int getCourse_id(){
                return this.course_id;
            }
            public void setCourse_name(String course_name){
                this.course_name = course_name;
            }
            public String getCourse_name(){
                return this.course_name;
            }
            public void setCourse_rating(String course_rating){
                this.course_rating = course_rating;
            }
            public String getCourse_rating(){
                return this.course_rating;
            }
            public void setCourse_image(String course_image){
                this.course_image = course_image;
            }
            public String getCourse_image(){
                return this.course_image;
            }
            public void setCategory_id(int category_id){
                this.category_id = category_id;
            }
            public int getCategory_id(){
                return this.category_id;
            }
            public void setCategory_name(String category_name){
                this.category_name = category_name;
            }
            public String getCategory_name(){
                return this.category_name;
            }
            public void setCategory_image(String category_image){
                this.category_image = category_image;
            }
            public String getCategory_image(){
                return this.category_image;
            }
        }
        public class Data
        {

            private List<Quotes> quotes;

            private List<Resources> resources;

            private List<InterestBaseCourseList> interestBaseCourseList;

            public void setInterestBaseCourseList(List<InterestBaseCourseList> interestBaseCourseList){
                this.interestBaseCourseList = interestBaseCourseList;
            }
            public List<InterestBaseCourseList> getInterestBaseCourseList(){
                return this.interestBaseCourseList;
            }



//            private List<String> interestBaseCourseList;

            public void setResources(List<Resources> resources){
                this.resources = resources;
            }
            public List<Resources> getResources(){
                return this.resources;
            }



            private List<UpcomingEvents> upcomingEvents;




            public void setQuotes(List<Quotes> quotes) {
                this.quotes = quotes;
            }

            public List<Quotes> getQuotes() {
                return quotes;
            }





            public void setUpcomingEvents(List<UpcomingEvents> upcomingEvents){
                this.upcomingEvents = upcomingEvents;
            }
            public List<UpcomingEvents> getUpcomingEvents(){
                return this.upcomingEvents;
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
