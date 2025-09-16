package com.urway.careership_android.ChatAuxiliries;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.appbroker.roundedimageview.RoundedImageView;
import com.bumptech.glide.Glide;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ChatAuxiliries.WebServices.Chat_WebHit_GET_chatHomePage;
import com.urway.careership_android.ChatAuxiliries.WebServices.Chat_WebHit_Post_deleteChat;
import com.urway.careership_android.ConnectAuxiliries.DModelSuggestions;
import com.urway.careership_android.HomeAuxiliries.CardStackAdapter;
import com.urway.careership_android.HomeAuxiliries.DModel_CardStack;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_getInterestBaseUsers;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_Post_sendConnectRequest;
import com.urway.careership_android.LiveFeeds.ChatFragment;
import com.urway.careership_android.LiveFeeds.ConnectionsAdapter;
import com.urway.careership_android.LiveFeeds.DModel_Connections;
import com.urway.careership_android.LiveFeeds.UserProfileFragment;
import com.urway.careership_android.LiveFeeds.WebServices.Connections_WebHit_GET_getAllConnectedUsers;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.ExpandableHeightGridView;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IBadgeUpdateListener;
import com.urway.careership_android.Utils.IWebCallback;
import com.yuyakaido.android.cardstackview.CardStackLayoutManager;
import com.yuyakaido.android.cardstackview.CardStackListener;
import com.yuyakaido.android.cardstackview.CardStackView;
import com.yuyakaido.android.cardstackview.Direction;

import java.util.ArrayList;

public class ChatListFragment extends Fragment {
    TextView txvNoData;
    TextView txvHeader;
    RoundedImageView imvUser;

    RecyclerView rcvChatList;
    ArrayList<DModelChatList> listData;
    ChatListRecyAdapter adapter;
    IBadgeUpdateListener iBadgeUpdateListener;
    String strSelectedId ="";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_chat_list, container, false);
        init();
        bindHeader(frg);
        bindViews(frg);

        requestGetUsers();

        return frg;
    }

    void init() {
        iBadgeUpdateListener =(IBadgeUpdateListener)getActivity();

        iBadgeUpdateListener.setBottomTabVisiblity(View.VISIBLE);

        listData = new ArrayList<>();

    }

    void bindHeader(View frg){
        txvHeader = frg.findViewById(R.id.header_txv_header_text);
        txvNoData = frg.findViewById(R.id.header_txv_no_data);
        imvUser = frg.findViewById(R.id.header_imv_user);


        imvUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navToUserProfileFragment(AppConfig.getInstance().mUser.User_Id+"", true);
            }
        });



        if(AppConfig.getInstance().mUser.Image!=null){
    /*        Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+AppConfig.getInstance().mUser.Image))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+AppConfig.getInstance().mUser.Image))
                    .placeholder(R.drawable.ic_user_placholder)
                    .into(imvUser);*/

            Glide.with(getActivity()).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + AppConfig.getInstance().mUser.Image))
                    .placeholder(R.drawable.ic_user_placholder).into(imvUser);
            imvUser.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imvUser.setRadius(10);
        }

    }


    void bindViews(View frg) {

        rcvChatList = frg.findViewById(R.id.frg_chat_list_rcv_chat_list);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);

        rcvChatList.setLayoutManager(linearLayoutManager);

    }

    public Dialog progressDialog;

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

    public void requestGetUsers() {
        showProgDialog();
        Chat_WebHit_GET_chatHomePage chatWebHitGetChatHomePage = new Chat_WebHit_GET_chatHomePage();
        chatWebHitGetChatHomePage.getChatAllMessages(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showChatListResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showChatListResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    void showChatListResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
            if (Chat_WebHit_GET_chatHomePage.responseObject != null &&
                    Chat_WebHit_GET_chatHomePage.responseObject.getData() != null &&
            Chat_WebHit_GET_chatHomePage.responseObject.getData().getMessages()!=null &&
            Chat_WebHit_GET_chatHomePage.responseObject.getData().getMessages().size()>0) {

                txvNoData.setVisibility(View.GONE);
                rcvChatList.setVisibility(View.VISIBLE);

                if(listData.size()>0){
                    listData.clear();
                }

                for (int i = 0; i < Chat_WebHit_GET_chatHomePage.responseObject.getData().getMessages().size(); i++) {

                    String id = Chat_WebHit_GET_chatHomePage.responseObject.getData().getMessages().get(i).getId() + "";

                    String lastMessage = Chat_WebHit_GET_chatHomePage.responseObject.getData().getMessages().get(i).getLast_message().getMessage() + "";
                    String unreadCount = Chat_WebHit_GET_chatHomePage.responseObject.getData().getMessages().get(i).getUnread_messages() + "";
                    String type = Chat_WebHit_GET_chatHomePage.responseObject.getData().getMessages().get(i).getLast_message().getType() + "";

                    if(type.equalsIgnoreCase("document")){
                        lastMessage = "Image";
                    }
                    String name ="LMF User";
                    String image ="";
                    String lastMessageTime ="";

                    if(Chat_WebHit_GET_chatHomePage.responseObject.getData().getMessages().get(i).getLast_message()!=null){
                        lastMessageTime = Chat_WebHit_GET_chatHomePage.responseObject.getData().getMessages().get(i).getLast_message().getCreated_at() + "";
                    }

                    String toId = Chat_WebHit_GET_chatHomePage.responseObject.getData().getMessages().get(i).getTo_user_id() + "";
                    String fromId = Chat_WebHit_GET_chatHomePage.responseObject.getData().getMessages().get(i).getFrom_user_id() + "";


                    if(toId.equalsIgnoreCase( AppConfig.getInstance().mUser.User_Id+"")){

                        if( Chat_WebHit_GET_chatHomePage.responseObject.getData().getMessages().get(i).getParticipantsFromUsers()!=null){
                            name = Chat_WebHit_GET_chatHomePage.responseObject.getData().getMessages().get(i).getParticipantsFromUsers().getFull_name();
                            image = Chat_WebHit_GET_chatHomePage.responseObject.getData().getMessages().get(i).getParticipantsFromUsers().getImage();
                        }

                    }else {
                        if( Chat_WebHit_GET_chatHomePage.responseObject.getData().getMessages().get(i).getParticipantsToUsers()!=null){
                            name = Chat_WebHit_GET_chatHomePage.responseObject.getData().getMessages().get(i).getParticipantsToUsers().getFull_name();
                            image = Chat_WebHit_GET_chatHomePage.responseObject.getData().getMessages().get(i).getParticipantsToUsers().getImage();

                        }
                    }

                    Log.d("LOG_SOCKET", "list to id: "+toId);
                    Log.d("LOG_SOCKET", "list from id: "+fromId);
                    DModelChatList dModelChatList = new DModelChatList();
                    dModelChatList.setId(id);
                    dModelChatList.setToId(toId);
                    dModelChatList.setFromId(fromId);
                    dModelChatList.setName(name);
                    dModelChatList.setLastMessage(lastMessage);
                    dModelChatList.setUnreadCount(unreadCount);
                    dModelChatList.setLastMessageTime(lastMessageTime);
                    dModelChatList.setImage(image);

                    listData.add(dModelChatList);
                }

                ChatListRecyAdapter adapter = new ChatListRecyAdapter(new IAdapterCallback() {
                    @Override
                    public void onAdapterEventFired(int eventId, int position) {
                        switch (eventId){
                            case IAdapterCallback.EVENT_A:
                                    String receiverId = "";
                                Log.d("LOG_SOCKET", "to user id: "+listData.get(position).getToId());
                                Log.d("LOG_SOCKET", "from user id: "+listData.get(position).getFromId());
                                if(listData.get(position).getToId().equalsIgnoreCase(AppConfig.getInstance().mUser.User_Id+"")){
                                    receiverId = listData.get(position).getFromId();
                                }else {
                                    receiverId = listData.get(position).getToId();
                                }

                                navToChatFragment(receiverId, listData.get(position).getName(),listData.get(position).getImage());

                                break;
                            case IAdapterCallback.EVENT_B:
                                String selectedChatId = listData.get(position).getId();

                                strSelectedId = selectedChatId;

                                new AlertDialog.Builder(requireContext())
                                        .setTitle("Confirmation")
                                        .setMessage("Are you sure you want to delete this chat?")

                                        // Specifying a listener allows you to take an action before dismissing the dialog.
                                        // The dialog is automatically dismissed when a dialog button is clicked.
                                        .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                                            public void onClick(DialogInterface dialog, int which) {
                                               requestDeleteChat();
                                            }
                                        })

                                        // A null listener allows the button to dismiss the dialog and take no further action.
                                        .setNegativeButton(android.R.string.cancel, null)
                                        .setIconAttribute(android.R.attr.alertDialogIcon)
                                        .show();

                                break;
                            default:
                                break;
                        }

                    }
                }, getActivity(), listData);

                rcvChatList.setAdapter(adapter);
            }else {
                Log.d("LOG_C", "showGetUsersResults: else called");
                txvNoData.setVisibility(View.VISIBLE);
                rcvChatList.setVisibility(View.GONE);
            }

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    public void requestDeleteChat() {
        showProgDialog();
        Chat_WebHit_Post_deleteChat chat_webHit_post_deleteChat = new Chat_WebHit_Post_deleteChat();
        chat_webHit_post_deleteChat.deleteChat(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showDeleteChatResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showDeleteChatResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        },strSelectedId);
    }

    void showDeleteChatResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            requestGetUsers();
        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }



    private void navToUserProfileFragment(String _id, boolean isMyProfile) {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new UserProfileFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_user_id", _id);
        bundle.putBoolean("key_is_my_profile", isMyProfile);
        frgSignIn.setArguments(bundle);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_UserProfileFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_UserProfileFragment);
        ft.hide(this);
        ft.commit();
    }

    private void navToChatFragment(String _id, String _name,String _image) {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new ChatFragment();
        Bundle bundle = new Bundle();
        Log.d("LOG_SOCKET", "receiver id : "+_id);
        bundle.putString("key_user_id", _id);
        bundle.putString("key_user_name", _name);
        bundle.putString("key_user_image", _image);
        frgSignIn.setArguments(bundle);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_UserChatFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_UserChatFragment);
        ft.hide(this);
        ft.commit();
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if(!isHidden()){
            iBadgeUpdateListener =(IBadgeUpdateListener)getActivity();

            iBadgeUpdateListener.setBottomTabVisiblity(View.VISIBLE);
            requestGetUsers();
        }
    }
}
