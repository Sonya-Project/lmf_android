package com.urway.careership_android.MoreAuxiliaries.WebServices;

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

public class Setting_WebHit_Post_createSubscription {

    private AsyncHttpClient mClient = new AsyncHttpClient();
    public static ResponseModel responseObject = null;

    public void createSubscription(final IWebCallback iWebCallback, String planId) {

        String myUrl = AppConfig.getInstance().getBaseUrlApi() + ApiMethod.POST.createSubscription;
        RequestParams params = new RequestParams();
        params.put("paypal_plan_id", planId);

        Log.d("LOG_C", "createSubscription: "+myUrl);
        Log.d("LOG_C", "createSubscription: "+planId);

        mClient.addHeader(ApiMethod.HEADER.Authentication, AppConfig.getInstance().mUser.Authorization);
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


        public class Links
        {
            private String href;

            private String rel;

            private String method;

            public void setHref(String href){
                this.href = href;
            }
            public String getHref(){
                return this.href;
            }
            public void setRel(String rel){
                this.rel = rel;
            }
            public String getRel(){
                return this.rel;
            }
            public void setMethod(String method){
                this.method = method;
            }
            public String getMethod(){
                return this.method;
            }
        }


        public class Data
        {
            private String status;

            private String id;

            private String create_time;

            private List<Links> links;

            public void setStatus(String status){
                this.status = status;
            }
            public String getStatus(){
                return this.status;
            }
            public void setId(String id){
                this.id = id;
            }
            public String getId(){
                return this.id;
            }
            public void setCreate_time(String create_time){
                this.create_time = create_time;
            }
            public String getCreate_time(){
                return this.create_time;
            }
            public void setLinks(List<Links> links){
                this.links = links;
            }
            public List<Links> getLinks(){
                return this.links;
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
