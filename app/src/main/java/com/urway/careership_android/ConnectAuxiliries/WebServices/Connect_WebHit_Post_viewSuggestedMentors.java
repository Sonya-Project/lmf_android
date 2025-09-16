package com.urway.careership_android.ConnectAuxiliries.WebServices;

import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.Utils.ApiMethod;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.IWebCallback;

import java.util.List;

import cz.msebera.android.httpclient.Header;

public class Connect_WebHit_Post_viewSuggestedMentors {

    private AsyncHttpClient mClient = new AsyncHttpClient();
    public static ResponseModel responseObject = null;

    public void getMentors(final IWebCallback iWebCallback) {

        String myUrl = AppConfig.getInstance().getBaseUrlApi() + ApiMethod.GET.getSuggestedMentors;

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

                            Log.d("LOG_CT", "onSuccess view mentors: " + strResponse);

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

        public class You_will_learn
        {
            private List<String> data;

            public void setData(List<String> data){
                this.data = data;
            }
            public List<String> getData(){
                return this.data;
            }
        }


        public class You_will_achieve
        {
            private List<String> data;

            public void setData(List<String> data){
                this.data = data;
            }
            public List<String> getData(){
                return this.data;
            }
        }

        public class Mentor_videos
        {
            private int id;

            private int video_id;

            private int mentor_id;

            private String created_at;

            private String updated_at;

            private String deleted_at;

            public void setId(int id){
                this.id = id;
            }
            public int getId(){
                return this.id;
            }
            public void setVideo_id(int video_id){
                this.video_id = video_id;
            }
            public int getVideo_id(){
                return this.video_id;
            }
            public void setMentor_id(int mentor_id){
                this.mentor_id = mentor_id;
            }
            public int getMentor_id(){
                return this.mentor_id;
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

        public class Video_details
        {
            private int id;

            private String link;

            private String title;

            private String description;

            private String type;

            private int video_id;

            private String created_at;

            private String updated_at;

            public void setId(int id){
                this.id = id;
            }
            public int getId(){
                return this.id;
            }
            public void setLink(String link){
                this.link = link;
            }
            public String getLink(){
                return this.link;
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
            public void setType(String type){
                this.type = type;
            }
            public String getType(){
                return this.type;
            }
            public void setVideo_id(int video_id){
                this.video_id = video_id;
            }
            public int getVideo_id(){
                return this.video_id;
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

        public class Videos
        {
            private int id;

            private String name;

            private String description;

            private String video_link;

            private String image;

            private String is_multipart;

            private String achieve_title;

            private String achieve_description;

            private String certificate_title;

            private String certificate_description;

            private You_will_learn you_will_learn;

            private You_will_achieve you_will_achieve;

            private String lessons;

            private String required_level;

            private String duration;

            private int video_count;

            private String rating;

            private String is_quiz;

            private int course_id;

            private int admin_id;

            private String created_at;

            private String updated_at;

            private String deleted_at;

            private Mentor_videos mentor_videos;

            private Course course;

            private List<Video_details> video_details;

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
            public void setVideo_link(String video_link){
                this.video_link = video_link;
            }
            public String getVideo_link(){
                return this.video_link;
            }
            public void setImage(String image){
                this.image = image;
            }
            public String getImage(){
                return this.image;
            }
            public void setIs_multipart(String is_multipart){
                this.is_multipart = is_multipart;
            }
            public String getIs_multipart(){
                return this.is_multipart;
            }
            public void setAchieve_title(String achieve_title){
                this.achieve_title = achieve_title;
            }
            public String getAchieve_title(){
                return this.achieve_title;
            }
            public void setAchieve_description(String achieve_description){
                this.achieve_description = achieve_description;
            }
            public String getAchieve_description(){
                return this.achieve_description;
            }
            public void setCertificate_title(String certificate_title){
                this.certificate_title = certificate_title;
            }
            public String getCertificate_title(){
                return this.certificate_title;
            }
            public void setCertificate_description(String certificate_description){
                this.certificate_description = certificate_description;
            }
            public String getCertificate_description(){
                return this.certificate_description;
            }
            public void setYou_will_learn(You_will_learn you_will_learn){
                this.you_will_learn = you_will_learn;
            }
            public You_will_learn getYou_will_learn(){
                return this.you_will_learn;
            }
            public void setYou_will_achieve(You_will_achieve you_will_achieve){
                this.you_will_achieve = you_will_achieve;
            }
            public You_will_achieve getYou_will_achieve(){
                return this.you_will_achieve;
            }
            public void setLessons(String lessons){
                this.lessons = lessons;
            }
            public String getLessons(){
                return this.lessons;
            }
            public void setRequired_level(String required_level){
                this.required_level = required_level;
            }
            public String getRequired_level(){
                return this.required_level;
            }
            public void setDuration(String duration){
                this.duration = duration;
            }
            public String getDuration(){
                return this.duration;
            }
            public void setVideo_count(int video_count){
                this.video_count = video_count;
            }
            public int getVideo_count(){
                return this.video_count;
            }
            public void setRating(String rating){
                this.rating = rating;
            }
            public String getRating(){
                return this.rating;
            }
            public void setIs_quiz(String is_quiz){
                this.is_quiz = is_quiz;
            }
            public String getIs_quiz(){
                return this.is_quiz;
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
            public void setDeleted_at(String deleted_at){
                this.deleted_at = deleted_at;
            }
            public String getDeleted_at(){
                return this.deleted_at;
            }
            public void setMentor_videos(Mentor_videos mentor_videos){
                this.mentor_videos = mentor_videos;
            }
            public Mentor_videos getMentor_videos(){
                return this.mentor_videos;
            }
            public void setCourse(Course course){
                this.course = course;
            }
            public Course getCourse(){
                return this.course;
            }
            public void setVideo_details(List<Video_details> video_details){
                this.video_details = video_details;
            }
            public List<Video_details> getVideo_details(){
                return this.video_details;
            }
        }

        public class Data
        {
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

            private String currently_work;

            private String programme;

            private String minimum_contribution;

            private String university;

            private String instructor;

            private String last_date;

            private String duration;

            private String bio;

            private String mentoring_guide;

            private String terms_condition;

            private String image;

            private String status;

            private int user_id;

            private String created_at;

            private String updated_at;

            private List<Videos> videos;

            private List<Mentee_connect_requests> mentee_connect_requests;

            public void setMentee_connect_requests(List<Mentee_connect_requests> mentee_connect_requests) {
                this.mentee_connect_requests = mentee_connect_requests;
            }

            public List<Mentee_connect_requests> getMentee_connect_requests() {
                return mentee_connect_requests;
            }

            public class Mentee_connect_requests{
                int id;
                String mentor_user_id;
                String message;
                String status;

                public void setId(int id) {
                    this.id = id;
                }

                public int getId() {
                    return id;
                }

                public void setMentor_user_id(String mentor_user_id) {
                    this.mentor_user_id = mentor_user_id;
                }

                public String getMentor_user_id() {
                    return mentor_user_id;
                }

                public void setMessage(String message) {
                    this.message = message;
                }

                public String getMessage() {
                    return message;
                }

                public void setStatus(String status) {
                    this.status = status;
                }

                public String getStatus() {
                    return status;
                }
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
            public void setIndustry(String industry){
                this.industry = industry;
            }
            public String getIndustry(){
                return this.industry;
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
            public void setUser_id(int user_id){
                this.user_id = user_id;
            }
            public int getUser_id(){
                return this.user_id;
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
            public void setVideos(List<Videos> videos){
                this.videos = videos;
            }
            public List<Videos> getVideos(){
                return this.videos;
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


        public class Data1
        {
            private List<Data> data;

            private Pagination pagination;

            public void setData(List<Data> data){
                this.data = data;
            }
            public List<Data> getData(){
                return this.data;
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

            @SerializedName("data")
            private Data1 data;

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
            public void setData(Data1 data){
                this.data = data;
            }
            public Data1 getData(){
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
