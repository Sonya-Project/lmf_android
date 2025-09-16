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

public class Home_WebHit_Post_viewAllInterestBaseCourseList {

    private AsyncHttpClient mClient = new AsyncHttpClient();
    public static ResponseModel responseObject = null;

    public void getCourses(final IWebCallback iWebCallback,String search) {

        String myUrl = AppConfig.getInstance().getBaseUrlApi() + ApiMethod.GET.getAllCourseList+"?search="+search;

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
            private List<InterestBaseCourseList> interestBaseCourseList;

            private Pagination pagination;

            public void setInterestBaseCourseList(List<InterestBaseCourseList> interestBaseCourseList){
                this.interestBaseCourseList = interestBaseCourseList;
            }
            public List<InterestBaseCourseList> getInterestBaseCourseList(){
                return this.interestBaseCourseList;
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
