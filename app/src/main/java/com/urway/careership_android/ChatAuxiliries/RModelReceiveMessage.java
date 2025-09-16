package com.urway.careership_android.ChatAuxiliries;

import java.util.List;

/**
 * Created by Muhammad Danish(danish.andpercent@gmail.com) on 06/02/2020.
 */
public class RModelReceiveMessage {


    public class From_user_details
    {
        private int id;

        private String full_name;
//
//        private String email;
//
//        private String phone;
//
//        private String gender;
//
//        private String identify_heritage_ethnicity;
//
//        private String currently_do;
//
//        private String country_of_joining;
//
//        private String industry_experience;
//
//        private String thing_you_support;
//
//        private String nationality;
//
//        private String about;
//
//        private String other_question_answer;
//
//        private String verification_image;
//
//        private String image;
//
//        private String password_reset_code;
//
//        private String verification_status;
//
//        private String profile_verification_status;
//
//        private String status;
//
//        private String role;
//
//        private String device_type;
//
//        private String device_id;
//
//        private String device_info;
//
//        private String app_version;
//
//        private int profile_image_pose_id;
//
//        private String is_active;
//
//        private String socket_id;
//
//        private String created_at;
//
//        private String updated_at;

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
//        public void setEmail(String email){
//            this.email = email;
//        }
//        public String getEmail(){
//            return this.email;
//        }
//        public void setPhone(String phone){
//            this.phone = phone;
//        }
//        public String getPhone(){
//            return this.phone;
//        }
//        public void setGender(String gender){
//            this.gender = gender;
//        }
//        public String getGender(){
//            return this.gender;
//        }
//        public void setIdentify_heritage_ethnicity(String identify_heritage_ethnicity){
//            this.identify_heritage_ethnicity = identify_heritage_ethnicity;
//        }
//        public String getIdentify_heritage_ethnicity(){
//            return this.identify_heritage_ethnicity;
//        }
//        public void setCurrently_do(String currently_do){
//            this.currently_do = currently_do;
//        }
//        public String getCurrently_do(){
//            return this.currently_do;
//        }
//        public void setCountry_of_joining(String country_of_joining){
//            this.country_of_joining = country_of_joining;
//        }
//        public String getCountry_of_joining(){
//            return this.country_of_joining;
//        }
//        public void setIndustry_experience(String industry_experience){
//            this.industry_experience = industry_experience;
//        }
//        public String getIndustry_experience(){
//            return this.industry_experience;
//        }
//        public void setThing_you_support(String thing_you_support){
//            this.thing_you_support = thing_you_support;
//        }
//        public String getThing_you_support(){
//            return this.thing_you_support;
//        }
//        public void setNationality(String nationality){
//            this.nationality = nationality;
//        }
//        public String getNationality(){
//            return this.nationality;
//        }
//        public void setAbout(String about){
//            this.about = about;
//        }
//        public String getAbout(){
//            return this.about;
//        }
//        public void setOther_question_answer(String other_question_answer){
//            this.other_question_answer = other_question_answer;
//        }
//        public String getOther_question_answer(){
//            return this.other_question_answer;
//        }
//        public void setVerification_image(String verification_image){
//            this.verification_image = verification_image;
//        }
//        public String getVerification_image(){
//            return this.verification_image;
//        }
//        public void setImage(String image){
//            this.image = image;
//        }
//        public String getImage(){
//            return this.image;
//        }
//        public void setPassword_reset_code(String password_reset_code){
//            this.password_reset_code = password_reset_code;
//        }
//        public String getPassword_reset_code(){
//            return this.password_reset_code;
//        }
//        public void setVerification_status(String verification_status){
//            this.verification_status = verification_status;
//        }
//        public String getVerification_status(){
//            return this.verification_status;
//        }
//        public void setProfile_verification_status(String profile_verification_status){
//            this.profile_verification_status = profile_verification_status;
//        }
//        public String getProfile_verification_status(){
//            return this.profile_verification_status;
//        }
//        public void setStatus(String status){
//            this.status = status;
//        }
//        public String getStatus(){
//            return this.status;
//        }
//        public void setRole(String role){
//            this.role = role;
//        }
//        public String getRole(){
//            return this.role;
//        }
//        public void setDevice_type(String device_type){
//            this.device_type = device_type;
//        }
//        public String getDevice_type(){
//            return this.device_type;
//        }
//        public void setDevice_id(String device_id){
//            this.device_id = device_id;
//        }
//        public String getDevice_id(){
//            return this.device_id;
//        }
//        public void setDevice_info(String device_info){
//            this.device_info = device_info;
//        }
//        public String getDevice_info(){
//            return this.device_info;
//        }
//        public void setApp_version(String app_version){
//            this.app_version = app_version;
//        }
//        public String getApp_version(){
//            return this.app_version;
//        }
//        public void setProfile_image_pose_id(int profile_image_pose_id){
//            this.profile_image_pose_id = profile_image_pose_id;
//        }
//        public int getProfile_image_pose_id(){
//            return this.profile_image_pose_id;
//        }
//        public void setIs_active(String is_active){
//            this.is_active = is_active;
//        }
//        public String getIs_active(){
//            return this.is_active;
//        }
//        public void setSocket_id(String socket_id){
//            this.socket_id = socket_id;
//        }
//        public String getSocket_id(){
//            return this.socket_id;
//        }
//        public void setCreated_at(String created_at){
//            this.created_at = created_at;
//        }
//        public String getCreated_at(){
//            return this.created_at;
//        }
//        public void setUpdated_at(String updated_at){
//            this.updated_at = updated_at;
//        }
//        public String getUpdated_at(){
//            return this.updated_at;
//        }
    }


    public class Data
    {
        private int from_user_id;

        private List<From_user_details> from_user_details;

        private String message;

        private String message_type;

        public void setFrom_user_id(int from_user_id){
            this.from_user_id = from_user_id;
        }
        public int getFrom_user_id(){
            return this.from_user_id;
        }
        public void setFrom_user_details(List<From_user_details> from_user_details){
            this.from_user_details = from_user_details;
        }
        public List<From_user_details> getFrom_user_details(){
            return this.from_user_details;
        }
        public void setMessage(String message){
            this.message = message;
        }
        public String getMessage(){
            return this.message;
        }
        public void setMessage_type(String message_type){
            this.message_type = message_type;
        }
        public String getMessage_type(){
            return this.message_type;
        }
    }

        private Data data;

        private String error;

        private String message;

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
        public void setMessage(String message){
            this.message = message;
        }
        public String getMessage(){
            return this.message;
        }
}
