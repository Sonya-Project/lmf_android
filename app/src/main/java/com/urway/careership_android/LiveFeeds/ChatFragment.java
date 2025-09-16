package com.urway.careership_android.LiveFeeds;

import android.Manifest;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import com.appbroker.roundedimageview.RoundedImageView;
import com.bumptech.glide.Glide;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.gson.Gson;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ChatAuxiliries.ChatAdapter;
import com.urway.careership_android.ChatAuxiliries.DModelChatMsg;
import com.urway.careership_android.ChatAuxiliries.RModelReceiveMessage;
import com.urway.careership_android.ChatAuxiliries.RModel_GetMessages;
import com.urway.careership_android.ChatAuxiliries.RModel_MessageError;
import com.urway.careership_android.ChatAuxiliries.WebServices.Chat_WebHit_GET_getChatLatestMessages;
import com.urway.careership_android.ChatAuxiliries.WebServices.Chat_WebHit_Post_chatUploadImage;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CircleImageView;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IBadgeUpdateListener;
import com.urway.careership_android.Utils.IWebCallback;
import com.urway.careership_android.Utils.PreviewDialog;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import io.socket.client.Ack;
import io.socket.emitter.Emitter;

/**
 * Created by Muhammad Danish(danish.andpercent@gmail.com) on 10/02/2020.
 */
public class ChatFragment extends Fragment implements View.OnClickListener {

    private Dialog progressDialog;
    private IBadgeUpdateListener iBadgeUpdateListener;

    TextView txvNoData, txvUserName;
    ImageView imvBack;
    RoundedImageView imvUser;
    CircleImageView imvMyImage;
    //Profile

    public static RModel_MessageError responseObject = null;
    public static RModelReceiveMessage responseObjectReceiveMessage = null;
    public static RModel_GetMessages responseObjectGetMessage = null;

    private EditText edtChat;
    private Button btnAttachment, btnSend;
    private List<DModelChatMsg> listMsgs;
    private ChatAdapter chatAdapter;
    private GridView gridView;
    private File filePhoto;

    private String strReceiverId, strReceiverName, strReceiverUserImage;

    //Required for Picture
//    private File imgFile;
//    private int currImageIndex;
    private ArrayList<File> lstImgFile;
    private Uri imageCameraUri;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.framgent_chat, container, false);

        initData();
        bindViews(frg);

//        getMessages();
        requestGetChatLatestMessages();
        registerListeners();


        return frg;
    }


    private void initData() {
        iBadgeUpdateListener = (IBadgeUpdateListener) getActivity();
        try {
//            iBadgeUpdateListener.setHeaderTitle(AppConfig.getInstance().mCurrOrder.getRiderName());
//            iBadgeUpdateListener.switchToolBarState(AppConstt.ToolbarStates.STATE_BACK);
            iBadgeUpdateListener.setBottomTabVisiblity(View.GONE);
        } catch (Exception e) {
            e.printStackTrace();
        }
        listMsgs = new ArrayList<DModelChatMsg>();
        lstImgFile = new ArrayList<>();
//        currImageIndex = 0;

        Bundle bundle = this.getArguments();
        if (bundle != null) {
            strReceiverId = bundle.getString("key_user_id", "");
            strReceiverName = bundle.getString("key_user_name", "");
            strReceiverUserImage = bundle.getString("key_user_image", "");
        }
    }


    private void bindViews(View frg) {

        btnAttachment = frg.findViewById(R.id.frg_chat_btn_attach);
        btnAttachment.setOnClickListener(this);
        edtChat = frg.findViewById(R.id.frg_chat_edt_msg);
        txvNoData = frg.findViewById(R.id.frg_chat_txv_no_data);
        txvUserName = frg.findViewById(R.id.header_txv_header_user_name);
        btnSend = frg.findViewById(R.id.frg_chat_btn_send);
        imvBack = frg.findViewById(R.id.header_imv_back);
        imvUser = frg.findViewById(R.id.header_imv_user);
        imvMyImage = frg.findViewById(R.id.frg_chat_imv_attachment);
        btnSend.setOnClickListener(this);
        gridView = (GridView) frg.findViewById(R.id.frg_chat_grd_view);

//
//
        chatAdapter = new ChatAdapter(getContext(), listMsgs, new IAdapterCallback() {
            @Override
            public void onAdapterEventFired(int eventId, int position) {
                switch (listMsgs.get(position).getMsgType()) {

                    case AppConstt.SocketIO.MSG_TYPE_PICTURE:
                        ArrayList<String> listImages = new ArrayList<>();
                        listImages.add(AppConfig.getInstance().getBaseUrlImage()+ listMsgs.get(position).getMsg());
                        PreviewDialog previewDialog = new PreviewDialog(getActivity(), listImages, false);
                        previewDialog.show();
                        break;

                    default:
                        break;
                }
            }
        });

        gridView.setAdapter(chatAdapter);

        //TODO handle with real values, 3 items

        txvUserName.setText(strReceiverName);

        imvBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().getSupportFragmentManager().popBackStack();
            }
        });

        btnAttachment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               callImagePicker();
            }
        });

        String image = AppConfig.getInstance().getBaseUrlImage()+strReceiverUserImage;

        if(strReceiverUserImage!=null){
            /*Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+AppConfig.getInstance().mUser.Image))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+AppConfig.getInstance().mUser.Image))
                    .placeholder(R.drawable.shp_bg_rounded_gray_tiny)
                    .into(imvMyImage);*/

            Glide.with(getActivity()).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() +AppConfig.getInstance().mUser.Image))
                    .placeholder(R.drawable.shp_bg_rounded_gray_tiny).into(imvMyImage);
        }else {

        }

        if(AppConfig.getInstance().mUser.Image!=null){
          /*  Picasso.get()
                    .load(FileUtil.getRightAngleImage(image))
                    .rotate(FileUtil.getCameraPhotoOrientation(image))
                    .placeholder(R.drawable.shp_bg_rounded_gray_tiny)
                    .into(imvUser);*/

            Glide.with(getActivity()).load(FileUtil.getRightAngleImage(image))
                    .placeholder(R.drawable.shp_bg_rounded_gray_tiny).into(imvUser);
            imvUser.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imvUser.setRadius(10);
        }else {

        }


        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                Log.d("LOG_SOCKET", "onItemClick: "+listMsgs.get(position).getMsgType());



                if (listMsgs.get(position).getMsgType().equalsIgnoreCase(AppConstt.SocketIO.MSG_TYPE_LOCATION)) {


                }
            }
        });
    }

    private  void callImagePicker(){

        ImagePicker.with(getActivity())
                .compress(1024)            //Final image size will be less than 1 MB(Optional)
                .maxResultSize(512, 512)    //Final image resolution will be less than 1080 x 1080(Optional)
                .start();
    }

    public void updateImage(Uri uri, File _file) {
//        imvUser.setImageURI(uri);

        filePhoto = _file;

        Log.d("LOG_SOCKET", "updateImage file path: "+filePhoto.getAbsolutePath());

        requestUploadImage(filePhoto);

//        requestUpdateProfile();
    }



    private void showProgDialog() {
        progressDialog = new Dialog(getActivity(), R.style.AppTheme);
        progressDialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        progressDialog.setContentView(R.layout.dialog_progress);
        progressDialog.setCancelable(false);
        progressDialog.show();
    }

    public void dismissProgDialog() {
        if (progressDialog != null)
            progressDialog.dismiss();
    }

    public void requestGetChatLatestMessages() {
        showProgDialog();
        Chat_WebHit_GET_getChatLatestMessages chatWebHitGetGetChatLatestMessages = new Chat_WebHit_GET_getChatLatestMessages();
        chatWebHitGetGetChatLatestMessages.getChatLatestMessages(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showChatLatestMessagesResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showChatLatestMessagesResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, strReceiverId);
    }

    void showChatLatestMessagesResults(boolean isSuccess, String strMSg) {
        dismissProgDialog();
        if (isSuccess) {

            if (Chat_WebHit_GET_getChatLatestMessages.responseObject != null &&
                    Chat_WebHit_GET_getChatLatestMessages.responseObject.getData() != null &&
                    Chat_WebHit_GET_getChatLatestMessages.responseObject.getData().getMessages() != null &&
                    Chat_WebHit_GET_getChatLatestMessages.responseObject.getData().getMessages().size() > 0) {

                for (int i = 0; i < Chat_WebHit_GET_getChatLatestMessages.responseObject.getData().getMessages().size(); i++) {

                    String fromId = Chat_WebHit_GET_getChatLatestMessages.responseObject.getData().getMessages().get(i).getFrom_user_id() + "";
                    String toId = Chat_WebHit_GET_getChatLatestMessages.responseObject.getData().getMessages().get(i).getFrom_user_id() + "";
                    String message = Chat_WebHit_GET_getChatLatestMessages.responseObject.getData().getMessages().get(i).getMessage() + "";
                    String type = Chat_WebHit_GET_getChatLatestMessages.responseObject.getData().getMessages().get(i).getType() + "";
                    String dateTime = Chat_WebHit_GET_getChatLatestMessages.responseObject.getData().getMessages().get(i).getCreated_at()+ "";
                    String senderType = "";
                    String name = "";

                    if (fromId.equalsIgnoreCase(strReceiverId)) {
                        senderType = "rider";
                        name = Chat_WebHit_GET_getChatLatestMessages.responseObject.getData().getMessages().get(i).getMessageFromUsers().getFull_name();
                    } else {
                        senderType = "own";
                        name = Chat_WebHit_GET_getChatLatestMessages.responseObject.getData().getMessages().get(i).getMessageToUsers().getFull_name();
                    }

                    listMsgs.add(new DModelChatMsg(
                            name, senderType, type, message, message, null, dateTime
                    ));
                }

                if(listMsgs.size()>0){
                    Collections.reverse(listMsgs);
                }

                chatAdapter.notifyDataSetChanged();

//                if(listMsgs.size()>0){
//                    chatAdapter = new ChatAdapter(getContext(), listMsgs);
//                    gridView.setAdapter(chatAdapter);
                    gridView.post(new Runnable() {
                        public void run() {
                            gridView.setSelection(gridView.getCount() - 1);
                        }
                    });
                    txvNoData.setVisibility(View.GONE);
//                }else {
//                    txvNoData.setVisibility(View.VISIBLE);
//                }

            }else {
                txvNoData.setVisibility(View.VISIBLE);
            }
        } else {
            CustomToast.showToastMessage(getActivity(), strMSg, Toast.LENGTH_SHORT);
        }
    }




    public void requestUploadImage(File file) {
        showProgDialog();
        Chat_WebHit_Post_chatUploadImage chatWebHitPostChatUploadImage = new Chat_WebHit_Post_chatUploadImage();
        chatWebHitPostChatUploadImage.uploadFile(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showUploadImageResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showUploadImageResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, strReceiverId, file);
    }

    void showUploadImageResults(boolean isSuccess, String strMSg) {
        dismissProgDialog();
        if (isSuccess) {

            if (Chat_WebHit_Post_chatUploadImage.responseObject != null &&
                    Chat_WebHit_Post_chatUploadImage.responseObject.getData() != null &&
                    Chat_WebHit_Post_chatUploadImage.responseObject.getData().getFile_name() != null) {

                String fileName = Chat_WebHit_Post_chatUploadImage.responseObject.getData().getFile_name();

                requestSendMessage(fileName, "document");

            }
        } else {
            CustomToast.showToastMessage(getActivity(), strMSg, Toast.LENGTH_SHORT);
        }
    }

    private void hideMyKeyboard() {
        try {
            InputMethodManager imm = (InputMethodManager) getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(edtChat.getWindowToken(), 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        hideMyKeyboard();
    }

    private String convertUTCtoLocal(String _strDate) {
        String formattedDate = _strDate;
        try {
            String dateStr = _strDate;
            SimpleDateFormat df = new SimpleDateFormat(AppConstt.DATE_PATTERN_SOCKET1, Locale.ENGLISH);
            df.setTimeZone(TimeZone.getTimeZone(AppConstt.DATE_TIMEZONE));
            Date date = df.parse(dateStr);
            df.setTimeZone(TimeZone.getDefault());
            formattedDate = df.format(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return formattedDate;
    }

    private void registerListeners() {

        Log.d("LOG_SOCKET", "is socket conencted: " + AppConfig.getInstance().isSocketConnected());

        joinRoom();
        readMessage();

//        AppConfig.getInstance().mSocket.off(AppConstt.SocketIO.EVENT_GET_MESSAGES);
//        AppConfig.getInstance().mSocket.on(AppConstt.SocketIO.EVENT_GET_MESSAGES, new Emitter.Listener() {
//            @Override
//            public void call(final Object... args) {
//                if (getActivity() != null) {
//                    getActivity().runOnUiThread(new Runnable() {
//                        @Override
//                        public void run() {
//
//                            String strResponse;
//                            if (args[0] != null) {
//                                Gson gson = new Gson();
////                                strResponse = new String(responseBody, "UTF-8");
//                                strResponse = args[0].toString();
//                                Log.d("LogSocket", strResponse + "");
//                                responseObjectGetMessage = gson.fromJson(strResponse, RModel_GetMessages.class);
//
//                                if (listMsgs != null) {
//                                    if (listMsgs.size() > 0) {
//                                        listMsgs.clear();
//                                    }
//                                }
//                                for (int i = 0; i < responseObjectGetMessage.getData().getChat().size(); i++) {
//
//                                    LatLng tempLocation = null;
////                                    if (responseObjectGetMessage.getData().getChat().get(i).getMsgType().equalsIgnoreCase(AppConstt.SocketIO.MSG_TYPE_LOCATION)) {
////                                        if (responseObjectGetMessage.getData().getChat().get(i).getLoc() != null &&
////                                                responseObjectGetMessage.getData().getChat().get(i).getLoc().size() == 2)
////                                            try {
////                                                tempLocation = new LatLng(responseObjectGetMessage.getData().getChat().get(i).getLoc().get(0),
////                                                        responseObjectGetMessage.getData().getChat().get(i).getLoc().get(1));
////                                            } catch (Exception e) {
////                                                e.printStackTrace();
////                                            }
////                                    }
//
//                                    listMsgs.add(new DModelChatMsg(
//                                            responseObjectGetMessage.getData().getChat().get(i).getUser_name(),
//                                            responseObjectGetMessage.getData().getChat().get(i).getFrom(),
//                                            "",
//                                            responseObjectGetMessage.getData().getChat().get(i).getMessage(),
//                                            "",
//                                            null,
//                                            responseObjectGetMessage.getData().getChat().get(i).getDate()));
//                                }
//
//                                chatAdapter.notifyDataSetChanged();
////                                    gridView.smoothScrollToPosition(chatAdapter.getCount());
////                                    gridView.setSelection(gridView.getCount() - 1);
//                                gridView.post(new Runnable() {
//                                    public void run() {
//                                        gridView.setSelection(gridView.getCount() - 1);
//                                    }
//                                });
//
////                                requestMarkReadMessage();
//                            }
//                        }
//                    });
//                }
//            }
//        });

        AppConfig.getInstance().mSocket.off(AppConstt.SocketIO.EVENT_RECEIVE_MESSAGE);
        //TODO message json object to b updated
        AppConfig.getInstance().mSocket.on(AppConstt.SocketIO.EVENT_RECEIVE_MESSAGE, new Emitter.Listener() {
            @Override
            public void call(final Object... args) {
                if (getActivity() != null) {
                    getActivity().runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Gson gson = new Gson();
                            String strResponse = args[0].toString();
                            txvNoData.setVisibility(View.GONE);
//                            responseObjectReceiveMessage = gson.fromJson(args[0].toString(), RModelReceiveMessage.class);

                            Log.d("LOG_SOCKET", "receive msg listener: " + strResponse);


                            try {
                                JSONObject jsonObject1 = new JSONObject(strResponse);
                                JSONObject jsonObject2 = jsonObject1.getJSONObject("data");

                                String id = jsonObject2.getString("id");
                                String toId = jsonObject2.getString("to_user_id");
                                String fromId = jsonObject2.getString("from_user_id");
                                String type = jsonObject2.getString("type");
                                String message = jsonObject2.getString("message");
                                String date = jsonObject2.getString("created_at");

                                listMsgs.add(new DModelChatMsg(
                                        "name", "rider", type, message, message, null, date
                                ));

                                if(chatAdapter!=null){
                                    chatAdapter.notifyDataSetChanged();
                                }





                            } catch (JSONException e) {
                                throw new RuntimeException(e);
                            }

//                            if (responseObject.getData().getMsgType().equalsIgnoreCase(AppConstt.SocketIO.MSG_TYPE_LOCATION)) {
//                                dModelChatMsg.setLoc(responseObject.getData().getLoc());
//
//                            }

//                            LatLng tempLocation = null;
//                            if (responseObject.getData().getMsgType().equalsIgnoreCase(AppConstt.SocketIO.MSG_TYPE_LOCATION)) {
//                                if (responseObject.getData().getLoc() != null &&
//                                        responseObject.getData().getLoc().size() == 2)
//                                    try {
//                                        tempLocation = new LatLng(responseObject.getData().getLoc().get(0),
//                                                responseObject.getData().getLoc().get(1));
//                                    } catch (Exception e) {
//                                        e.printStackTrace();
//                                    }
//                            }
//


//                            gridView.smoothScrollToPosition(chatAdapter.getCount());
//                            gridView.setSelection(gridView.getCount() - 1);
                            gridView.post(new Runnable() {
                                public void run() {
                                    gridView.setSelection(gridView.getCount() - 1);
                                }
                            });

//                            requestMarkReadMessage();
                        }
                    });
                }
            }
        });


//        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
//            @Override
//            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
//
//
//                switch (listMsgs.get(position).getMsgType()) {
//
//                    case AppConstt.SocketIO.MSG_TYPE_LOCATION:
//                        if (listMsgs.get(position).getLatlngAddress() != null)
//                            showMaps(listMsgs.get(position).getLatlngAddress());
//                        break;
//
//                    case AppConstt.SocketIO.MSG_TYPE_PICTURE:
////                        showPreviewDialog(listMsgs.get(position).getPicture());
//                        break;
//
//                    default:
//                        break;
//                }
//
//                if (listMsgs.get(position).getMsgType().equalsIgnoreCase(AppConstt.SocketIO.MSG_TYPE_LOCATION)) {
//
//
//                }
//            }
//        });
    }

    private void joinRoom() {
        if (AppConfig.getInstance().isSocketConnected()) {
            JSONObject jsonObject = new JSONObject();

            try {
//                jsonObject.put("order_id", AppConfig.getInstance().mCurrOrder.getOrderId());
                jsonObject.put("user_id", AppConfig.getInstance().mUser.User_Id);
                AppConfig.getInstance().mSocket.emit(AppConstt.SocketIO.EVENT_JOIN_ROOM, jsonObject);


            } catch (JSONException e) {
                e.printStackTrace();
            }

        } else
            CustomToast.showToastMessage(getActivity(), AppConstt.NetworkMsg.ERROR_NETWORK_EN,
                    Toast.LENGTH_SHORT);
    }

    private void getMessages() {

        if (AppConfig.getInstance().isSocketConnected()) {
            JSONObject jsonObject = new JSONObject();

            try {
//                jsonObject.put("order_id", AppConfig.getInstance().mCurrOrder.getOrderId());
                jsonObject.put("user_type", "user");
                AppConfig.getInstance().mSocket.emit(AppConstt.SocketIO.EVENT_GET_MESSAGES, jsonObject);


            } catch (JSONException e) {
                e.printStackTrace();
            }

        } else
            CustomToast.showToastMessage(getActivity(), AppConstt.NetworkMsg.ERROR_NETWORK_EN,
                    Toast.LENGTH_SHORT);

    }

    private void requestSendMessage(String _message, String _type) {
        if (AppConfig.getInstance().isSocketConnected()) {
            JSONObject jsonObject = new JSONObject();
            try {

                jsonObject.put("from_user_id", AppConfig.getInstance().mUser.User_Id);
                jsonObject.put("to_user_id", Integer.parseInt(strReceiverId));
                jsonObject.put("message", _message);
                jsonObject.put("messageType", _type);
//                jsonObject.put("loc", list);//Don't send the location
                AppConfig.getInstance().mSocket.emit(AppConstt.SocketIO.EVENT_SEND_MESSAGE, jsonObject,
                        new Ack() {
                            @Override
                            public void call(Object... args) {
                                if (getActivity() != null) {
                                    getActivity().runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {

                                            Gson gson = new Gson();
                                            String json = gson.toJson(args[0]);

                                            txvNoData.setVisibility(View.GONE);

                                            try {
                                                JSONObject jsonObject1 = new JSONObject(json);
                                                JSONObject jsonObject2 = jsonObject1.getJSONObject("nameValuePairs");

                                                String id = jsonObject2.getString("id");
                                                String toId = jsonObject2.getString("to_user_id");
                                                String fromId = jsonObject2.getString("from_user_id");
                                                String type = jsonObject2.getString("type");
                                                String message = jsonObject2.getString("message");
                                                String date = jsonObject2.getString("created_at");

                                                listMsgs.add(new DModelChatMsg(
                                                        "name", "own", type, message, message, null, date
                                                ));

                                                if(chatAdapter!=null){
                                                    chatAdapter.notifyDataSetChanged();
                                                }
                                                gridView.post(new Runnable() {
                                                    public void run() {
                                                        gridView.setSelection(gridView.getCount() - 1);
                                                    }
                                                });
                                            } catch (JSONException e) {
                                                throw new RuntimeException(e);
                                            }


                                            Log.d("LOG_SOCKET", "send message emit: " + json);
//                                            btnSend.setEnabled(true);
//                                            edtChat.setEnabled(true);
                                        }
                                    });
                                }
                            }
                        });
//                btnSend.setEnabled(false);
//                edtChat.setEnabled(false);


            } catch (JSONException e) {
                e.printStackTrace();
            }

        } else
            CustomToast.showToastMessage(getActivity(), AppConstt.NetworkMsg.ERROR_NETWORK_EN,
                    Toast.LENGTH_SHORT);
    }

    private void readMessage(){
        if (AppConfig.getInstance().isSocketConnected()) {
            JSONObject jsonObject = new JSONObject();
            try {

                jsonObject.put("from_user_id", strReceiverId);
                jsonObject.put("to_user_id", AppConfig.getInstance().mUser.User_Id+"");
//                jsonObject.put("loc", list);//Don't send the location
                AppConfig.getInstance().mSocket.emit(AppConstt.SocketIO.EVENT_READ_MESSAGE, jsonObject,
                        new Ack() {
                            @Override
                            public void call(Object... args) {
                                Log.d("LOG_SOCKET", "read message called: true");
                            }
                        });
//                btnSend.setEnabled(false);
//                edtChat.setEnabled(false);


            } catch (JSONException e) {
                e.printStackTrace();
            }

        } else
            CustomToast.showToastMessage(getActivity(), AppConstt.NetworkMsg.ERROR_NETWORK_EN,
                    Toast.LENGTH_SHORT);

        if (AppConfig.getInstance().isSocketConnected()) {
            JSONObject jsonObject = new JSONObject();
//            try {


//                jsonObject.put("loc", list);//Don't send the location
                AppConfig.getInstance().mSocket.emit("getConnectedUsers",
                        new Ack() {
                            @Override
                            public void call(Object... args) {
                                Log.d("LOG_SOCKET", "read message called: true");
                                Gson gson = new Gson();
                                String json = gson.toJson(args[0]);
                                Log.d("LOG_SOCKED", "get connected usersL "+json);

                            }
                        });
//                btnSend.setEnabled(false);
//                edtChat.setEnabled(false);


//            } catch (JSONException e) {
//                e.printStackTrace();
//            }

        } else
            CustomToast.showToastMessage(getActivity(), AppConstt.NetworkMsg.ERROR_NETWORK_EN,
                    Toast.LENGTH_SHORT);
    }

    void leaveRoom(){
        if (AppConfig.getInstance().isSocketConnected()) {
            JSONObject jsonObject = new JSONObject();
//            try {
            Log.d("SOCKETCONECION", "leave message called: true");

//                jsonObject.put("loc", list);//Don't send the location
            AppConfig.getInstance().mSocket.emit("leaveRoom",
                    new Ack() {
                        @Override
                        public void call(Object... args) {
                            Log.d("SOCKETCONECION", "leave message called: true");
                            Gson gson = new Gson();
                            String json = gson.toJson(args[0]);
                            Log.d("SOCKETCONECION", "leave connected usersL "+json);

                        }
                    });
//                btnSend.setEnabled(false);
//                edtChat.setEnabled(false);


//            } catch (JSONException e) {
//                e.printStackTrace();
//            }

        } else
            CustomToast.showToastMessage(getActivity(), AppConstt.NetworkMsg.ERROR_NETWORK_EN,
                    Toast.LENGTH_SHORT);
    }

    //region Image Utilities


    private String setPicPath() {
        //Create Dir if D.N.E
        File fileDir = new File(AppConstt.IMAGE_DIR_PATH);
        if (!fileDir.exists()) {
            fileDir.mkdirs();
        }

        String tempImagePath = AppConstt.IMAGE_DIR_PATH;
        tempImagePath += "chat_pic" + lstImgFile.size() + ".jpg";

        lstImgFile.add(new File(tempImagePath));

        return tempImagePath;
    }

    private void getCameraPic() {
//        new MaterialCamera(this)
//                /** all the previous methods can be called, but video ones would be ignored */
//                .stillShot() // launches the Camera in stillshot mode
////                .stillShotQuick() // launches the Camera in multiple stillshot mode
//                .saveDir(new File(setPicPath()))
//                .start(AppConstt.CAMERA_INTENT_CALLED);

    }

    private void getGalleryPic() {
        setPicPath();

        if (Build.VERSION.SDK_INT < 19) {
            Intent intent = new Intent();
            intent.setType("image/jpeg");
            intent.setAction(Intent.ACTION_GET_CONTENT);
            startActivityForResult(Intent.createChooser(intent, "Select Picture"), AppConstt.GALLERY_INTENT_CALLED);
        } else {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            intent.setType("image/jpeg");
            startActivityForResult(intent, AppConstt.GALLERY_KITKAT_INTENT_CALLED);
        }
    }


    private boolean isGrantedPermCameraStorage() {
        if (Build.VERSION.SDK_INT >= 23) {
            int hasPermissionCamera = getActivity().checkSelfPermission(Manifest.permission.CAMERA);
            int hasPermissionStorage = getActivity().checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE);
            if (hasPermissionCamera != PackageManager.PERMISSION_GRANTED ||
                    hasPermissionStorage != PackageManager.PERMISSION_GRANTED) {
                //Any one not granted
                requestPermissions(new String[]{Manifest.permission.CAMERA,
                                Manifest.permission.WRITE_EXTERNAL_STORAGE},
                        AppConstt.REQ_CODE_PERM_CAMERA_STORAGE);
                return false;
            }
            return true;
        } else
            return true;
    }

    private boolean isGrantedPermStorage() {
        if (Build.VERSION.SDK_INT >= 23) {
            int hasPermission = getActivity().checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE);
            if (hasPermission != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},
                        AppConstt.REQ_CODE_PERM_STORAGE);
                return false;
            }
            return true;
        } else
            return true;
    }

    public void showAttachmentResult(boolean isSuccess, String strMsg, int imageIndex) {
        if (progressDialog != null)
            progressDialog.dismiss();


        if (isSuccess) {
            //Do nothing
        } else
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_LONG);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions,
                                           int[] grantResults) {
        switch (requestCode) {

            case AppConstt.REQ_CODE_PERM_CAMERA_STORAGE:
                if (grantResults[0] == PackageManager.PERMISSION_GRANTED &&
                        grantResults[1] == PackageManager.PERMISSION_GRANTED) {
                    //Camera + Strorage Permission Granted
                    getCameraPic();
                } else {
                    // Permission Denied
                    CustomToast.showToastMessage(getActivity(),
                            getResources().getString(R.string.msg_permission_denied), Toast.LENGTH_SHORT);
                }
                break;

            case AppConstt.REQ_CODE_PERM_STORAGE:
                if (grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    //Strorage Permission Granted
                    getGalleryPic();
                } else {
                    // Permission Denied
                    CustomToast.showToastMessage(getActivity(),
                            getResources().getString(R.string.msg_permission_denied), Toast.LENGTH_SHORT);
                }
                break;

            default:
                super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        }

    }

    @SuppressWarnings("ResourceType")
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (data == null) return;
//        Uri originalUri = null;
//
//        // Received recording or error from MaterialCamera
//        if (resultCode == Activity.RESULT_OK) {
//            if (requestCode == AppConstt.CAMERA_INTENT_CALLED) {
//                setCapturedPreview();
//            } else if (requestCode == AppConstt.GALLERY_INTENT_CALLED ||
//                    requestCode == AppConstt.GALLERY_KITKAT_INTENT_CALLED) {
//                originalUri = data.getData();
//
//                if (requestCode == AppConstt.GALLERY_KITKAT_INTENT_CALLED) {
//                    // Check for the freshest data.
//                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
//                        final int takeFlags = data.getFlags()
//                                & (Intent.FLAG_GRANT_READ_URI_PERMISSION
//                                | Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
//                        getActivity().getContentResolver().takePersistableUriPermission(originalUri, takeFlags);
//                    }
//                }
//                //        loadSomeStreamAsynkTask(originalUri);
//                try {
//                    if (ImageSettingsHelper.saveBitmap(getActivity(),
//                            lstImgFile.get(lstImgFile.size() - 1),
//                            ImageCaptureHelper.getPath(getActivity(), originalUri),
//                            ImageSettingsHelper.getResizedStorageImage(getActivity(),
//                                    ImageCaptureHelper.getPath(getActivity(), originalUri)))) {
//
//                        // copy paste exif information from temp file to actual file
//                        ExifInterface destExif = ImageSettingsHelper.getExifDataClone(
//                                ImageCaptureHelper.getPath(getActivity(), originalUri),
//                                lstImgFile.get(lstImgFile.size() - 1).getAbsolutePath());
//
//                        destExif.saveAttributes();
//
//                        setCapturedPreview();
//                    }
//                } catch (Exception ex) {
//                    ex.printStackTrace();
//                }
//            }
//        }

    }
    //endregion


    @Override
    public void onClick(View v) {
        switch (v.getId()) {

            case R.id.frg_chat_imv_attachment:
                if (AppConfig.getInstance().isSocketConnected()) {
//                    selectImage();
                } else
                    CustomToast.showToastMessage(getActivity(), AppConstt.NetworkMsg.ERROR_NETWORK_EN,
                            Toast.LENGTH_SHORT);

                break;

            case R.id.frg_chat_btn_send:
                if (edtChat.getText().toString().trim().length() > 0) {

                    requestSendMessage(edtChat.getText().toString(), "text");
                    edtChat.setText("");
                }
                break;
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        leaveRoom();
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) {

        } else {
        }
    }

}


