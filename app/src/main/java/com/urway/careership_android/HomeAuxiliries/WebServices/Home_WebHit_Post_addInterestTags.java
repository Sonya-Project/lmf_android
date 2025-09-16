package com.urway.careership_android.HomeAuxiliries.WebServices;

import android.content.Context;
import android.util.Log;

import com.google.gson.Gson;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.Utils.ApiMethod;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.IWebCallback;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.entity.StringEntity;


/**
 * Created by bilalahmed on 04/05/2018.
 * bilalahmed.cs@live.com
 */

public class Home_WebHit_Post_addInterestTags {

    private AsyncHttpClient mClient = new AsyncHttpClient();
    public static ResponseModel responseObject = null;

    public void addTags(final IWebCallback iWebCallback, Context context, ArrayList<String> _listData) {

        String myUrl = AppConfig.getInstance().getBaseUrlApi() + ApiMethod.POST.addInterestTags;
        RequestParams params = new RequestParams();
        JSONObject jsonObject = new JSONObject();
        try {
            JSONArray jsonArray = new JSONArray();
            for(int i=0; i< _listData.size(); i++){
                jsonArray.put(_listData.get(i));
            }

        jsonObject.put("interest_tag_ids",jsonArray);


        } catch (JSONException e) {
            e.printStackTrace();
        }

        StringEntity stringEntity = null;

        try {
             stringEntity = new StringEntity(jsonObject.toString());
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }

        Log.d("LOG_C", "addTags: "+stringEntity.toString());
        Log.d("LOG_C", "list: "+jsonObject.toString());
        mClient.addHeader(ApiMethod.HEADER.Authentication, AppConfig.getInstance().mUser.Authorization);
        mClient.setTimeout(AppConstt.LIMIT_TIMOUT_MILLIS);
        mClient.post(context, myUrl, stringEntity,"application/json", new AsyncHttpResponseHandler() {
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

            private String status;

            private int statusCode;

            private String message;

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
    }


}
