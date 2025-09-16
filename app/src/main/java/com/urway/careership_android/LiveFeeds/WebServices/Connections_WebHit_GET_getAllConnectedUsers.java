package com.urway.careership_android.LiveFeeds.WebServices;

import android.util.Log;

import com.google.gson.Gson;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.Utils.ApiMethod;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.IWebCallback;

import java.util.ArrayList;

import cz.msebera.android.httpclient.Header;


/**
 * Created by bilalahmed on 04/05/2018.
 * bilalahmed.cs@live.com
 */

public class Connections_WebHit_GET_getAllConnectedUsers {

    private AsyncHttpClient mClient = new AsyncHttpClient();
    public static ResponseModel responseObject = null;

    public void getAllConnectedUsers(final IWebCallback iWebCallback) {

        String myUrl = AppConfig.getInstance().getBaseUrlApi() + ApiMethod.GET.getAllConnectedUsers+"?per_page=100";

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
                                        Log.d("LOG_C", "success called: ");

                                        iWebCallback.onWebResult(true, responseObject.getMessage());
                                    } else {
                                        Log.d("LOG_C", "error called: ");
                                        iWebCallback.onWebResult(false, responseObject.getMessage());
                                    }
                                    break;

                                default:
                                    AppConfig.getInstance().parsErrorMessage(iWebCallback, responseBody);
                                    break;
                            }

                        } catch (Exception ex) {
                            ex.printStackTrace();
                            Log.d("LOG_C", "exception called: ");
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
            private float statusCode;
            private String message;
            Data data;
            private String error = null;


            // Getter Methods

            public String getStatus() {
                return status;
            }

            public float getStatusCode() {
                return statusCode;
            }

            public String getMessage() {
                return message;
            }

            public Data getData() {
                return data;
            }

            public String getError() {
                return error;
            }

            // Setter Methods

            public void setStatus(String status) {
                this.status = status;
            }

            public void setStatusCode(float statusCode) {
                this.statusCode = statusCode;
            }

            public void setMessage(String message) {
                this.message = message;
            }

            public void setData(Data dataObject) {
                this.data = dataObject;
            }

            public void setError(String error) {
                this.error = error;
            }
        }
        public class Data {
            ArrayList< DataM > data = new ArrayList < DataM > ();

            public void setData(ArrayList<DataM> data) {
                this.data = data;
            }

            public ArrayList<DataM> getData() {
                return data;
            }

            Pagination PaginationObject;

            public class DataM {

                ConnectedUsers connectedUsers;

                public void setConnectedUsers(ConnectedUsers connectedUsers) {
                    this.connectedUsers = connectedUsers;
                }

                public ConnectedUsers getConnectedUsers() {
                    return connectedUsers;
                }

                public class ConnectedUsers{
                    int id;
                    String image;
                    String full_name;
                    String currently_do;

                    public void setCurrently_do(String currently_do) {
                        this.currently_do = currently_do;
                    }

                    public String getCurrently_do() {
                        return currently_do;
                    }

                    public void setImage(String image) {
                        this.image = image;
                    }

                    public int getId() {
                        return id;
                    }

                    public void setId(int id) {
                        this.id = id;
                    }

                    public String getImage() {
                        return image;
                    }

                    public void setFull_name(String full_name) {
                        this.full_name = full_name;
                    }

                    public String getFull_name() {
                        return full_name;
                    }
                }

            }


            // Getter Methods

            public Pagination getPagination() {
                return PaginationObject;
            }

            // Setter Methods

            public void setPagination(Pagination paginationObject) {
                this.PaginationObject = paginationObject;
            }
        }


        public class Pagination {
            private float page;
            private float pages;
            private float count;
            private float per_page;
            private String sort_by;
            private String sort_order;


            // Getter Methods

            public float getPage() {
                return page;
            }

            public float getPages() {
                return pages;
            }

            public float getCount() {
                return count;
            }

            public float getPer_page() {
                return per_page;
            }

            public String getSort_by() {
                return sort_by;
            }

            public String getSort_order() {
                return sort_order;
            }

            // Setter Methods

            public void setPage(float page) {
                this.page = page;
            }

            public void setPages(float pages) {
                this.pages = pages;
            }

            public void setCount(float count) {
                this.count = count;
            }

            public void setPer_page(float per_page) {
                this.per_page = per_page;
            }

            public void setSort_by(String sort_by) {
                this.sort_by = sort_by;
            }

            public void setSort_order(String sort_order) {
                this.sort_order = sort_order;
            }
    }

}
