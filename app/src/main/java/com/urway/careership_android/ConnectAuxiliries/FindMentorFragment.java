package com.urway.careership_android.ConnectAuxiliries;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.location.Location;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.appbroker.roundedimageview.RoundedImageView;
import com.bumptech.glide.Glide;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.WebServices.Connect_WebHit_Post_connectToMonetor;
import com.urway.careership_android.ConnectAuxiliries.WebServices.Connect_WebHit_Post_viewSuggestedMentors;
import com.urway.careership_android.HomeAuxiliries.CardStackAdapter;
import com.urway.careership_android.HomeAuxiliries.DModel_CardStack;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_defaults;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_getInterestBaseUsers;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_Post_sendConnectRequest;
import com.urway.careership_android.LiveFeeds.ChatFragment;
import com.urway.careership_android.LiveFeeds.ConnectionsAdapter;
import com.urway.careership_android.LiveFeeds.DModel_Connections;
import com.urway.careership_android.LiveFeeds.UserProfileFragment;
import com.urway.careership_android.LiveFeeds.WebServices.Connections_WebHit_GET_getAllConnectedUsers;
import com.urway.careership_android.MainActivity;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CircleImageView;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.ExpandableHeightGridView;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.GPSTracker;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IBadgeUpdateListener;
import com.urway.careership_android.Utils.IWebCallback;
import com.yuyakaido.android.cardstackview.CardStackLayoutManager;
import com.yuyakaido.android.cardstackview.CardStackListener;
import com.yuyakaido.android.cardstackview.CardStackView;
import com.yuyakaido.android.cardstackview.Direction;

import java.util.ArrayList;

public class FindMentorFragment extends Fragment {
    ExpandableHeightGridView lsvSuggestions;
    EditText edtSearch;
    TextView txvNoData;
    TextView txvHeader;
    EditText ll_search;
    ImageView imvFilter;
    TextView txvName, txvDescription;
    CircleImageView imvUser;
    EditText edtMessage;
    Button btnCancel, btnSend;
    RelativeLayout rlCross;
    RelativeLayout rlRightButton;
    RelativeLayout rlConnectContainer;
    ExpandableHeightGridView rcvConnections;
    String selectedMentorId;
    Button btnLater, btnConnect;
    ArrayList<DModel_Connections> listData;
    ArrayList<DModel_CardStack> listUsers;
    ArrayList<DModel_Connections> listConnections;

    CardStackView cardStackView;
    ConnectionsAdapter connectionsAdapter;

    CardStackLayoutManager cardStackLayoutManager;

    String userId = "";
    boolean isConnect = true;

    boolean isCardsEnded = false;
    boolean isApiCalling = false;
    private boolean isSwipeInProgress = false;
    IBadgeUpdateListener iBadgeUpdateListener;
    SlidingUpPanelLayout slidingUpPanelLayout;
    public static final int MY_PERMISSIONS_REQUEST_LOCATION = 99;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_find_mentors, container, false);
        init();
        bindViews(frg);
        requestSuggestedMentors();

        return frg;
    }

    void init() {
        listData = new ArrayList<>();
        listUsers = new ArrayList<>();
        listConnections = new ArrayList<>();

        iBadgeUpdateListener = (IBadgeUpdateListener) getActivity();
    }

    void bindHeader(View frg) {
        txvHeader = frg.findViewById(R.id.header_txv_header_text);
        imvUser = frg.findViewById(R.id.header_imv_user);
        rlRightButton = frg.findViewById(R.id.header_rl_right_button);
        imvFilter = frg.findViewById(R.id.frg_connect_imv_switch);

        rlRightButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (isConnect) {

                    isConnect = false;
                    imvFilter.setImageResource(R.drawable.ic_list_view);
                    txvHeader.setText("Connections");
                    rlConnectContainer.setVisibility(View.GONE);
                    rcvConnections.setVisibility(View.VISIBLE);

                    requestAllConnections();

                } else {
                    isConnect = true;
                    imvFilter.setImageResource(R.drawable.ic_card_view);
                    txvHeader.setText("Build Your Network");
                    rlConnectContainer.setVisibility(View.VISIBLE);
                    rcvConnections.setVisibility(View.GONE);


                }

            }
        });

        imvUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navToUserProfileFragment(AppConfig.getInstance().mUser.User_Id + "", true);
            }
        });


        if (AppConfig.getInstance().mUser.Image != null) {
           /* Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + AppConfig.getInstance().mUser.Image))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage() + AppConfig.getInstance().mUser.Image))
                    .into(imvUser);*/

            Glide.with(getActivity()).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + AppConfig.getInstance().mUser.Image))
                    .placeholder(R.drawable.image_placeholder).into(imvUser);
        }

    }

    void bindViews(View frg) {

        lsvSuggestions = frg.findViewById(R.id.frg_connect_lsv_suggestions);
        slidingUpPanelLayout = frg.findViewById(R.id.sliding_layout);
        txvName = frg.findViewById(R.id.lay_connect_mentor_txv_user_name);
        txvDescription = frg.findViewById(R.id.lay_connect_mentor_txv_user_desc);
        edtMessage = frg.findViewById(R.id.lay_connect_mentor_edt_msg);
        imvUser = frg.findViewById(R.id.lay_connect_mentor_imv_user);
        btnCancel = frg.findViewById(R.id.lay_connect_mentor_btn_cancel);
        btnSend = frg.findViewById(R.id.lay_connect_mentor_btn_send);
        rlCross = frg.findViewById(R.id.lay_connect_mentor_rl_cross);
        ll_search = frg.findViewById(R.id.frg_signup_edt_name);


        rlCross.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
                hideKeyboard(slidingUpPanelLayout.getRootView());
            }
        });
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
                hideKeyboard(slidingUpPanelLayout.getRootView());
            }
        });
        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edtMessage.getText().toString().length() > 0) {
                    slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
                    requestConnectToMentor(selectedMentorId);

                } else {
                    CustomToast.showToastMessage(getActivity(), "Please enter your message", Toast.LENGTH_SHORT);
                }

            }
        });

        slidingUpPanelLayout.addPanelSlideListener(new SlidingUpPanelLayout.PanelSlideListener() {
            @Override
            public void onPanelSlide(View panel, float slideOffset) {

            }

            @Override
            public void onPanelStateChanged(View panel, SlidingUpPanelLayout.PanelState previousState, SlidingUpPanelLayout.PanelState newState) {
                if (newState.toString().equals("EXPANDED")) {
                    iBadgeUpdateListener.setBottomTabVisiblity(View.GONE);
                } else {
                    iBadgeUpdateListener.setBottomTabVisiblity(View.VISIBLE);
                }
            }
        });

        ll_search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterData(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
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

    void requestConnectToMentor(String id) {
        showProgDialog();
        Connect_WebHit_Post_connectToMonetor connect_webHit_post_connectToMonetor = new Connect_WebHit_Post_connectToMonetor();
        connect_webHit_post_connectToMonetor.connectToMentor(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showConnectMentorResults(isSuccess, strMsg);

            }

            @Override
            public void onWebException(Exception ex) {
                showConnectMentorResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, id, edtMessage.getText().toString());
    }

    void showConnectMentorResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            CustomToast.showToastMessage(getActivity(), "Your request to connect with mentor has been sent successfully",
                    Toast.LENGTH_LONG);


        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }


    void requestSuggestedMentors() {
        showProgDialog();
        Connect_WebHit_Post_viewSuggestedMentors connect_webHit_post_viewSuggestedMentors = new Connect_WebHit_Post_viewSuggestedMentors();
        connect_webHit_post_viewSuggestedMentors.getMentors(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showMentorsResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showMentorsResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    void showMentorsResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
            updateData();
        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    void updateData() {
        if (Connect_WebHit_Post_viewSuggestedMentors.responseObject != null &&
                Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData() != null &&
                Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData() != null &&
                Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().size() > 0) {


            for (int i = 0; i < Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().size(); i++) {
                String id = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getId() + "";
                String userId = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getUser_id() + "";
                String name = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getFull_name() + "";
                String image = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getImage() + "";
                String role = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getIndustry() + "";
                String description = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getSupport() + "";
                String school = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getUniversity() + "";

                boolean isRequestSend = false;
                String status = "";

                if (Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getMentee_connect_requests() != null &&
                        Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getMentee_connect_requests().size() > 0) {

//                    for(int j=0; i< Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getMentee_connect_requests().size(); i++){

                    status = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getMentee_connect_requests().get(0).getStatus();
                    isRequestSend = true;


//                    }

                } else {
                    isRequestSend = false;
                }
//                listData.add(new DModelSuggestions(id, image, name, description, role, school));

                DModel_Connections dModelConnections = new DModel_Connections();
                dModelConnections.setId(id);
                dModelConnections.setUserId(userId);
                dModelConnections.setName(name);
                dModelConnections.setImage(image);
                dModelConnections.setDescription(description);
                dModelConnections.setRequestSent(isRequestSend);
                dModelConnections.setStatus(status);
                listData.add(dModelConnections);

            }

            Log.d("LOG_CT", "view mentors list size: " + listData.size() + "");

            MentorsAdapter suggestionsAdapter = new MentorsAdapter(new IAdapterCallback() {
                @Override
                public void onAdapterEventFired(int eventId, int position) {
                    switch (eventId) {
                        case IAdapterCallback.EVENT_A:
//                            navToUserProfileFragment(listData.get(position).getUserId(),  false);

                            Fragment parentFragment = getParentFragment();

                            if (parentFragment instanceof ConnectFragment) {
                                ((ConnectFragment) parentFragment).navToUserProfileFragment(listData.get(position).getUserId(), false);
                            }
                            break;
                        case IAdapterCallback.EVENT_B:
                            selectedMentorId = listData.get(position).getId();
                            txvName.setText(listData.get(position).getName());
                            txvDescription.setText(listData.get(position).getDescription());
                            if (listData.get(position).getImage() != null) {
                              /*  Picasso.get()
                                        .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+listData.get(position).getImage()))
                                        .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+listData.get(position).getImage()))
                                        .placeholder(R.drawable.shp_circle_gray_gradient)
                                        .into(imvUser);*/
                                Glide.with(getActivity()).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + listData.get(position).getImage()))
                                        .placeholder(R.drawable.shp_circle_gray_gradient).into(imvUser);
                            }
                            slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.EXPANDED);
                            break;
                        default:
                            break;
                    }
                }
            }, getActivity(), listData, false);
            lsvSuggestions.setAdapter(suggestionsAdapter);
        }

    }

    private void navToUserProfileFragment(String _id, boolean isMyProfile) {
        boolean isMentor = false;
        if (isMyProfile) {
            isMentor = false;

        } else {
            isMentor = true;
        }
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new UserProfileFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_user_id", _id);
        bundle.putBoolean("key_is_my_profile", isMyProfile);
        bundle.putBoolean("key_is_mentor", isMentor);
        frgSignIn.setArguments(bundle);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_UserProfileFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_UserProfileFragment);
        ft.hide(this);
        ft.commit();
    }

    private void navToChatFragment(String _id) {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new ChatFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_user_id", _id);
        frgSignIn.setArguments(bundle);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_UserChatFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_UserChatFragment);
        ft.hide(this);
        ft.commit();
    }

    public void requestAllConnections() {
        showProgDialog();
        Connections_WebHit_GET_getAllConnectedUsers homeWebHitGetGetInterestBaseUsers = new Connections_WebHit_GET_getAllConnectedUsers();
        homeWebHitGetGetInterestBaseUsers.getAllConnectedUsers(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showAllConnectionResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showAllConnectionResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    void showAllConnectionResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
            if (Connections_WebHit_GET_getAllConnectedUsers.responseObject != null &&
                    Connections_WebHit_GET_getAllConnectedUsers.responseObject.getData() != null &&
                    Connections_WebHit_GET_getAllConnectedUsers.responseObject.getData().getData() != null &&
                    Connections_WebHit_GET_getAllConnectedUsers.responseObject.getData().getData().size() > 0) {

                Log.d("LOG_C", "showGetUsersResults: called");

                if (listConnections.size() > 0) {
                    listConnections.clear();
                    listConnections = new ArrayList<>();
                }

                for (int i = 0; i < Connections_WebHit_GET_getAllConnectedUsers.responseObject.getData().getData().size(); i++) {

                    if (Connections_WebHit_GET_getAllConnectedUsers.responseObject.getData().getData().get(i).getConnectedUsers() != null) {
                        String id = Connections_WebHit_GET_getAllConnectedUsers.responseObject.getData().getData().get(i).getConnectedUsers().getId() + "";
                        String name = Connections_WebHit_GET_getAllConnectedUsers.responseObject.getData().getData().get(i).getConnectedUsers().getFull_name();
                        String image = Connections_WebHit_GET_getAllConnectedUsers.responseObject.getData().getData().get(i).getConnectedUsers().getImage();
                        String currentlyDo = Connections_WebHit_GET_getAllConnectedUsers.responseObject.getData().getData().get(i).getConnectedUsers().getCurrently_do();

                        DModel_Connections dModelCardStack = new DModel_Connections();
                        dModelCardStack.setId(id);
                        dModelCardStack.setName(name);
                        dModelCardStack.setDescription(currentlyDo);
                        dModelCardStack.setImage(image);

                        listConnections.add(dModelCardStack);
                    }

                }

                connectionsAdapter = new ConnectionsAdapter(new IAdapterCallback() {
                    @Override
                    public void onAdapterEventFired(int eventId, int position) {
                        switch (eventId) {
                            case IAdapterCallback.EVENT_A:
                                navToUserProfileFragment(listConnections.get(position).getId() + "", false);
                                break;
                            case IAdapterCallback.EVENT_B:
                                navToChatFragment(listConnections.get(position).getId() + "");
                                break;
                            default:
                                break;
                        }

                    }
                }, getActivity(), listConnections, true);
                rcvConnections.setAdapter(connectionsAdapter);
//                rcvConnections.setExpanded(true);

            } else {
                Log.d("LOG_C", "showGetUsersResults: else called");
            }
        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }


    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!isHidden()) {
        }
    }

    private void filterData(String query) {
        ArrayList<DModel_Connections> filteredList = new ArrayList<>();
        for (int i = 0; i < listData.size(); i++) {
            if (listData.get(i).getName().contains(query.toString())) {
                DModel_Connections dModelConnections = new DModel_Connections();
                dModelConnections.setId(listData.get(i).getId());
                dModelConnections.setUserId(listData.get(i).getUserId());
                dModelConnections.setName(listData.get(i).getName());
                dModelConnections.setImage(listData.get(i).getImage());
                dModelConnections.setDescription(listData.get(i).getDescription());
                //dModelConnections.setRequestSent(isRequestSend);
                // dModelConnections.setStatus(status);
                filteredList.add(dModelConnections);
            }

        }

        MentorsAdapter suggestionsAdapter = new MentorsAdapter(new IAdapterCallback() {
            @Override
            public void onAdapterEventFired(int eventId, int position) {
                switch (eventId) {
                    case IAdapterCallback.EVENT_A:
//                            navToUserProfileFragment(listData.get(position).getUserId(),  false);

                        Fragment parentFragment = getParentFragment();

                        if (parentFragment instanceof ConnectFragment) {
                            ((ConnectFragment) parentFragment).navToUserProfileFragment(filteredList.get(position).getUserId(), false);
                        }
                        break;
                    case IAdapterCallback.EVENT_B:
                        selectedMentorId = filteredList.get(position).getId();
                        txvName.setText(filteredList.get(position).getName());
                        txvDescription.setText(filteredList.get(position).getDescription());
                        if (filteredList.get(position).getImage() != null) {
                              /*  Picasso.get()
                                        .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+listData.get(position).getImage()))
                                        .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+listData.get(position).getImage()))
                                        .placeholder(R.drawable.shp_circle_gray_gradient)
                                        .into(imvUser);*/
                            Glide.with(getActivity()).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + filteredList.get(position).getImage()))
                                    .placeholder(R.drawable.shp_circle_gray_gradient).into(imvUser);
                        }
                        slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.EXPANDED);
                        break;
                    default:
                        break;
                }
            }
        }, getActivity(), filteredList, false);
        lsvSuggestions.setAdapter(suggestionsAdapter);

    }
    public void hideKeyboard(View view) {
        // Get the InputMethodManager from the context
        InputMethodManager imm = (InputMethodManager) view.getContext().getSystemService(Context.INPUT_METHOD_SERVICE);

        // Check if the keyboard is currently open
        if (imm != null) {
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }
}
