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

public class Quiz_WebHit_GET_viewQuiz {

    private AsyncHttpClient mClient = new AsyncHttpClient();
    public static ResponseModel responseObject = null;

    public void getHome(final IWebCallback iWebCallback,String _id) {

        String myUrl = AppConfig.getInstance().getBaseUrlApi() + ApiMethod.GET.viewQuiz+"?video_detail_id="+_id;

        Log.d("LOG_C", "getHome: "+myUrl);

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

        public class Quiz_mcqs
        {
            private int id;

            private String choices;

            private String type;

            private String is_correct;

            private int quiz_id;

            private int video_id;

            private int course_id;

            private String created_at;

            private String updated_at;

            public void setId(int id){
                this.id = id;
            }
            public int getId(){
                return this.id;
            }
            public void setChoices(String choices){
                this.choices = choices;
            }
            public String getChoices(){
                return this.choices;
            }
            public void setType(String type){
                this.type = type;
            }
            public String getType(){
                return this.type;
            }
            public void setIs_correct(String is_correct){
                this.is_correct = is_correct;
            }
            public String getIs_correct(){
                return this.is_correct;
            }
            public void setQuiz_id(int quiz_id){
                this.quiz_id = quiz_id;
            }
            public int getQuiz_id(){
                return this.quiz_id;
            }
            public void setVideo_id(int video_id){
                this.video_id = video_id;
            }
            public int getVideo_id(){
                return this.video_id;
            }
            public void setCourse_id(int course_id){
                this.course_id = course_id;
            }
            public int getCourse_id(){
                return this.course_id;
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

        public class Quiz
        {
            private int id;

            private String title;

            private String main_title;

            private String passing_marks;

            private String per_mcqs_marks;

            private String total_marks;

            private String question;

            private int video_id;

            private int video_detail_id;

            private int course_id;

            private int admin_id;

            private String created_at;

            private String updated_at;

            private List<Quiz_mcqs> quiz_mcqs;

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
            public void setMain_title(String main_title){
                this.main_title = main_title;
            }
            public String getMain_title(){
                return this.main_title;
            }
            public void setPassing_marks(String passing_marks){
                this.passing_marks = passing_marks;
            }
            public String getPassing_marks(){
                return this.passing_marks;
            }
            public void setPer_mcqs_marks(String per_mcqs_marks){
                this.per_mcqs_marks = per_mcqs_marks;
            }
            public String getPer_mcqs_marks(){
                return this.per_mcqs_marks;
            }
            public void setTotal_marks(String total_marks){
                this.total_marks = total_marks;
            }
            public String getTotal_marks(){
                return this.total_marks;
            }
            public void setQuestion(String question){
                this.question = question;
            }
            public String getQuestion(){
                return this.question;
            }
            public void setVideo_id(int video_id){
                this.video_id = video_id;
            }
            public int getVideo_id(){
                return this.video_id;
            }
            public void setVideo_detail_id(int video_detail_id){
                this.video_detail_id = video_detail_id;
            }
            public int getVideo_detail_id(){
                return this.video_detail_id;
            }
            public void setCourse_id(int course_id){
                this.course_id = course_id;
            }
            public int getCourse_id(){
                return this.course_id;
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
            public void setQuiz_mcqs(List<Quiz_mcqs> quiz_mcqs){
                this.quiz_mcqs = quiz_mcqs;
            }
            public List<Quiz_mcqs> getQuiz_mcqs(){
                return this.quiz_mcqs;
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
            private List<Quiz> quiz;

            private Pagination pagination;

            public void setQuiz(List<Quiz> quiz){
                this.quiz = quiz;
            }
            public List<Quiz> getQuiz(){
                return this.quiz;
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
