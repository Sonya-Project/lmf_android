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

public class Home_WebHit_GET_getMySubscription {

    private AsyncHttpClient mClient = new AsyncHttpClient();
    public static ResponseModel responseObject = null;

    public void getMySubscription(final IWebCallback iWebCallback) {

        String myUrl = AppConfig.getInstance().getBaseUrlApi() + ApiMethod.GET.getSubscriptionStatus;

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

        public class Data
        {
            private String start_date;

            private String expiry_date;

            private int id;

            private int user_id;

            private String next_renewal_date;

            private String renewal_date;

            private String method;

            private int access_code_id;

            private String default_id;

            private String plan_id;

            private String enable_monthly_sub;

            private String renewal;

            private String paypal_user_id;

            private String status;

            private String subscription_type;

            private String created_at;

            private String updated_at;

            public void setStart_date(String start_date){
                this.start_date = start_date;
            }
            public String getStart_date(){
                return this.start_date;
            }
            public void setExpiry_date(String expiry_date){
                this.expiry_date = expiry_date;
            }
            public String getExpiry_date(){
                return this.expiry_date;
            }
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
            public void setNext_renewal_date(String next_renewal_date){
                this.next_renewal_date = next_renewal_date;
            }
            public String getNext_renewal_date(){
                return this.next_renewal_date;
            }
            public void setRenewal_date(String renewal_date){
                this.renewal_date = renewal_date;
            }
            public String getRenewal_date(){
                return this.renewal_date;
            }
            public void setMethod(String method){
                this.method = method;
            }
            public String getMethod(){
                return this.method;
            }
            public void setAccess_code_id(int access_code_id){
                this.access_code_id = access_code_id;
            }
            public int getAccess_code_id(){
                return this.access_code_id;
            }
            public void setDefault_id(String default_id){
                this.default_id = default_id;
            }
            public String getDefault_id(){
                return this.default_id;
            }
            public void setPlan_id(String plan_id){
                this.plan_id = plan_id;
            }
            public String getPlan_id(){
                return this.plan_id;
            }
            public void setEnable_monthly_sub(String enable_monthly_sub){
                this.enable_monthly_sub = enable_monthly_sub;
            }
            public String getEnable_monthly_sub(){
                return this.enable_monthly_sub;
            }
            public void setRenewal(String renewal){
                this.renewal = renewal;
            }
            public String getRenewal(){
                return this.renewal;
            }
            public void setPaypal_user_id(String paypal_user_id){
                this.paypal_user_id = paypal_user_id;
            }
            public String getPaypal_user_id(){
                return this.paypal_user_id;
            }
            public void setStatus(String status){
                this.status = status;
            }
            public String getStatus(){
                return this.status;
            }
            public void setSubscription_type(String subscription_type){
                this.subscription_type = subscription_type;
            }
            public String getSubscription_type(){
                return this.subscription_type;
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
