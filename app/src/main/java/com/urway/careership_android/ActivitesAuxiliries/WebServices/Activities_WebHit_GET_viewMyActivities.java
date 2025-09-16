package com.urway.careership_android.ActivitesAuxiliries.WebServices;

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

public class Activities_WebHit_GET_viewMyActivities {

    private AsyncHttpClient mClient = new AsyncHttpClient();
    public static ResponseModel responseObject = null;

    public void getMentors(final IWebCallback iWebCallback) {

        String myUrl = AppConfig.getInstance().getBaseUrlApi() + ApiMethod.GET.viewMyActivities;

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

        public class Category_courses
        {
            private int id;

            private int category_id;

            private int course_id;

            private String created_at;

            private String updated_at;

            private String deleted_at;

            public void setId(int id){
                this.id = id;
            }
            public int getId(){
                return this.id;
            }
            public void setCategory_id(int category_id){
                this.category_id = category_id;
            }
            public int getCategory_id(){
                return this.category_id;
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
            public void setDeleted_at(String deleted_at){
                this.deleted_at = deleted_at;
            }
            public String getDeleted_at(){
                return this.deleted_at;
            }
        }

        public class Categories
        {
            private int id;

            private String name;

            private String image;

            private String status;

            private int admin_id;

            private String created_at;

            private String updated_at;

            private Category_courses category_courses;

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
            public void setCategory_courses(Category_courses category_courses){
                this.category_courses = category_courses;
            }
            public Category_courses getCategory_courses(){
                return this.category_courses;
            }
        }

        public class Course
        {
            private int id;

            private String name;

            private String image;

            private String status;

            private String rating;

            private int admin_id;

            private String created_at;

            private String updated_at;

            private List<Categories> categories;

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
            public void setRating(String rating){
                this.rating = rating;
            }
            public String getRating(){
                return this.rating;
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
            public void setCategories(List<Categories> categories){
                this.categories = categories;
            }
            public List<Categories> getCategories(){
                return this.categories;
            }
        }

        public class Course_progress
        {
            private int total_videos;

            private int total_watched_video;

            private int total_pass_video;

            public void setTotal_videos(int total_videos){
                this.total_videos = total_videos;
            }
            public int getTotal_videos(){
                return this.total_videos;
            }
            public void setTotal_watched_video(int total_watched_video){
                this.total_watched_video = total_watched_video;
            }
            public int getTotal_watched_video(){
                return this.total_watched_video;
            }
            public void setTotal_pass_video(int total_pass_video){
                this.total_pass_video = total_pass_video;
            }
            public int getTotal_pass_video(){
                return this.total_pass_video;
            }
        }

        public class Courses
        {
            private int id;

            private int category_id;

            private int course_id;

            private int video_id;

            private int video_detail_id;

            private int quiz_id;

            private int user_id;

            private String result;

            private String created_at;

            private String updated_at;

            private Course course;

            private Course_progress course_progress;

            public void setId(int id){
                this.id = id;
            }
            public int getId(){
                return this.id;
            }
            public void setCategory_id(int category_id){
                this.category_id = category_id;
            }
            public int getCategory_id(){
                return this.category_id;
            }
            public void setCourse_id(int course_id){
                this.course_id = course_id;
            }
            public int getCourse_id(){
                return this.course_id;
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
            public void setQuiz_id(int quiz_id){
                this.quiz_id = quiz_id;
            }
            public int getQuiz_id(){
                return this.quiz_id;
            }
            public void setUser_id(int user_id){
                this.user_id = user_id;
            }
            public int getUser_id(){
                return this.user_id;
            }
            public void setResult(String result){
                this.result = result;
            }
            public String getResult(){
                return this.result;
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
            public void setCourse(Course course){
                this.course = course;
            }
            public Course getCourse(){
                return this.course;
            }
            public void setCourse_progress(Course_progress course_progress){
                this.course_progress = course_progress;
            }
            public Course_progress getCourse_progress(){
                return this.course_progress;
            }
        }

        public class Event
        {
            private int id;

            private String name;

            private String description;

            private String start_date;

            private String end_date;

            private String meeting_link;

            private String tag_category;

            private String image;

            private int admin_id;

            private String created_at;

            private String updated_at;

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
            public void setMeeting_link(String meeting_link){
                this.meeting_link = meeting_link;
            }
            public String getMeeting_link(){
                return this.meeting_link;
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
        }

        public class User
        {
            private int id;

            private String full_name;

            private String image;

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
            public void setImage(String image){
                this.image = image;
            }
            public String getImage(){
                return this.image;
            }
        }

        public class User_rsvp
        {
            private int id;

            private int user_id;

            private int event_id;

            private String attending;

            private String created_at;

            private String updated_at;

            private User user;

            public void setId(int id){
                this.id = id;
            }
            public int getId(){
                return this.id;
            }
            public void setUser_id(int user_id){
                this.user_id = user_id;
            }
            public int getUser_id(){
                return this.user_id;
            }
            public void setEvent_id(int event_id){
                this.event_id = event_id;
            }
            public int getEvent_id(){
                return this.event_id;
            }
            public void setAttending(String attending){
                this.attending = attending;
            }
            public String getAttending(){
                return this.attending;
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
        }

        public class MyEvents
        {
            private int id;

            private int user_id;

            private int event_id;

            private String attending;

            private String created_at;

            private String updated_at;

            private Event event;

            private List<User_rsvp> user_rsvp;

            public void setId(int id){
                this.id = id;
            }
            public int getId(){
                return this.id;
            }
            public void setUser_id(int user_id){
                this.user_id = user_id;
            }
            public int getUser_id(){
                return this.user_id;
            }
            public void setEvent_id(int event_id){
                this.event_id = event_id;
            }
            public int getEvent_id(){
                return this.event_id;
            }
            public void setAttending(String attending){
                this.attending = attending;
            }
            public String getAttending(){
                return this.attending;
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
            public void setEvent(Event event){
                this.event = event;
            }
            public Event getEvent(){
                return this.event;
            }
            public void setUser_rsvp(List<User_rsvp> user_rsvp){
                this.user_rsvp = user_rsvp;
            }
            public List<User_rsvp> getUser_rsvp(){
                return this.user_rsvp;
            }
        }

        public class Data
        {
            private List<Courses> courses;

            private List<MyEvents> myEvents;

            public void setCourses(List<Courses> courses){
                this.courses = courses;
            }
            public List<Courses> getCourses(){
                return this.courses;
            }
            public void setMyEvents(List<MyEvents> myEvents){
                this.myEvents = myEvents;
            }
            public List<MyEvents> getMyEvents(){
                return this.myEvents;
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
