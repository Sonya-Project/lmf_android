package com.urway.careership_android.ConnectAuxiliries;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.bumptech.glide.Glide;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.WebServices.Connect_WebHit_Get_viewMyMentee;
import com.urway.careership_android.ConnectAuxiliries.WebServices.Connect_WebHit_Get_viewMyMentor;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_defaults;
import com.urway.careership_android.LiveFeeds.ChatFragment;
import com.urway.careership_android.LiveFeeds.UserProfileFragment;
//import com.urway.careership_android.MoreAuxiliaries.WebServices.UpdateSubscriptionStatusRequest;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CircleImageView;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IBadgeUpdateListener;
import com.urway.careership_android.Utils.IWebCallback;

public class YourMentorFragment extends Fragment {
    ListView lsvSuggestions;
    EditText edtSearch;
    TextView txvNoData;
    TextView txvHeader;
    ImageView imvFilter;
    TextView txvName, txvDescription;
    CircleImageView imvUser;

    Button btnViewProfile, btnChat, btnCancel;

    RelativeLayout rlCross;
    RelativeLayout rlRightButton;


    String userId = "";
    boolean isConnect = true;

    boolean isCardsEnded = false;
    boolean isApiCalling = false;
    private boolean isSwipeInProgress = false;
    IBadgeUpdateListener iBadgeUpdateListener;
    SlidingUpPanelLayout slidingUpPanelLayout;
    String status="";
    public static final int MY_PERMISSIONS_REQUEST_LOCATION = 99;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_your_mentor, container, false);
        init();
        bindHeader(frg);
        bindViews(frg);

        if (Home_WebHit_GET_defaults.responseObject.getData().getUser().getRole() != null) {

            if (Home_WebHit_GET_defaults.responseObject.getData().getUser().getRole().equalsIgnoreCase("mentee")) {

                requestMyMentor();
            } else {
                requestMentee();
            }

        }


        return frg;
    }

    void init() {

        iBadgeUpdateListener = (IBadgeUpdateListener) getActivity();
    }

    void bindHeader(View frg) {

    }


    void bindViews(View frg) {

        slidingUpPanelLayout = frg.findViewById(R.id.sliding_layout);
        txvName = frg.findViewById(R.id.frg_user_profile_txv_name);
        txvDescription = frg.findViewById(R.id.frg_user_profile_txv_about);
        imvUser = frg.findViewById(R.id.frg_user_profile_imv_user);
        rlCross = frg.findViewById(R.id.lay_connect_mentor_rl_cross);
        btnViewProfile = frg.findViewById(R.id.frg_your_mentor_btn_view_profile);
        btnChat = frg.findViewById(R.id.frg_your_mentor_btn_chat);
        btnCancel = frg.findViewById(R.id.frg_your_mentor_cancel);

        btnViewProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Fragment parentFragment = getParentFragment();

                if (parentFragment instanceof ConnectFragment) {
                    ((ConnectFragment) parentFragment).navToUserProfileFragment(userId, false);
                }
            }
        });

        btnChat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Fragment parentFragment = getParentFragment();

                if (parentFragment instanceof ConnectFragment) {
                    ((ConnectFragment) parentFragment).navToChatFragment(userId);
                }
            }
        });
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                updateSubscriptionStatus();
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


    void requestMyMentor() {
        showProgDialog();
        Connect_WebHit_Get_viewMyMentor connectWebHitGetViewMyMentor = new Connect_WebHit_Get_viewMyMentor();
        connectWebHitGetViewMyMentor.getMentorRequests(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showViewMyMentorRequestResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showViewMyMentorRequestResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });

    }

    void showViewMyMentorRequestResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            if (Connect_WebHit_Get_viewMyMentor.responseObject != null &&
                    Connect_WebHit_Get_viewMyMentor.responseObject.getData() != null) {


                if (Connect_WebHit_Get_viewMyMentor.responseObject.getData().getMentor_request_form().getImage() != null) {

                /*    Picasso.get()
                            .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+Connect_WebHit_Get_viewMyMentor.responseObject.getData().getMentor_request_form().getImage()))
                            .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+Connect_WebHit_Get_viewMyMentor.responseObject.getData().getMentor_request_form().getImage()))
                            .into(imvUser);
                    */
                    Glide.with(getActivity()).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + Connect_WebHit_Get_viewMyMentor.responseObject.getData().getMentor_request_form().getImage()))
                            .placeholder(R.drawable.image_placeholder).into(imvUser);
                }

                userId = Connect_WebHit_Get_viewMyMentor.responseObject.getData().getMentee_connect_requests().get(0).getMentor_user_id() + "";

                txvName.setText(Connect_WebHit_Get_viewMyMentor.responseObject.getData().getMentor_request_form().getFull_name());
                txvDescription.setText(Connect_WebHit_Get_viewMyMentor.responseObject.getData().getMentee_connect_requests().get(0).getMessage());
                status=Connect_WebHit_Get_viewMyMentor.responseObject.getData().getMentee_connect_requests().get(0).getStatus();


            } else {

            }

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }


    void requestMentee() {
        showProgDialog();
        Connect_WebHit_Get_viewMyMentee connectWebHitGetViewMyMentor = new Connect_WebHit_Get_viewMyMentee();
        connectWebHitGetViewMyMentor.getMentorRequests(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showMenteeResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showMenteeResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });

    }
//    void updateSubscriptionStatus() {
//        showProgDialog();
//        UpdateSubscriptionStatusRequest updateSubscriptionStatusRequest = new UpdateSubscriptionStatusRequest();
//        updateSubscriptionStatusRequest.updateSubscriptionStatusRequest(new IWebCallback() {
//            @Override
//            public void onWebResult(boolean isSuccess, String strMsg) {
//                showCancelMentorResults(isSuccess, strMsg);
//            }
//
//            @Override
//            public void onWebException(Exception ex) {
//                showCancelMentorResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
//            }
//        },status);
//
//    }

    void showMenteeResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            if (Connect_WebHit_Get_viewMyMentee.responseObject != null &&
                    Connect_WebHit_Get_viewMyMentee.responseObject.getData() != null) {


                if (Connect_WebHit_Get_viewMyMentee.responseObject.getData().getMenteeDetails().getUser().getImage() != null) {
                    Log.d("LOG_C", "showMenteeResults image: " + Connect_WebHit_Get_viewMyMentee.responseObject.getData().getMenteeDetails().getUser().getImage());
                   /* Picasso.get()
                            .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+Connect_WebHit_Get_viewMyMentee.responseObject.getData().getMenteeDetails().getUser().getImage()))
                            .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+Connect_WebHit_Get_viewMyMentee.responseObject.getData().getMenteeDetails().getUser().getImage()))
                            .into(imvUser);*/

                    Glide.with(getActivity()).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + Connect_WebHit_Get_viewMyMentee.responseObject.getData().getMenteeDetails().getUser().getImage()))
                            .placeholder(R.drawable.image_placeholder).into(imvUser);
                }

                userId = Connect_WebHit_Get_viewMyMentee.responseObject.getData().getMenteeDetails().getUser().getId() + "";

                txvName.setText(Connect_WebHit_Get_viewMyMentee.responseObject.getData().getMenteeDetails().getUser().getFull_name());
                txvDescription.setText(Connect_WebHit_Get_viewMyMentee.responseObject.getData().getMenteeDetails().getMentee_connect_requests().get(0).getMessage());
                status=Connect_WebHit_Get_viewMyMentee.responseObject.getData().getMenteeDetails().getMentee_connect_requests().get(0).getStatus();


            } else {

            }

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }
//    void showCancelMentorResults(boolean isSuccess, String strMsg) {
//        dismissProgDialog();
//        if (isSuccess) {
//            if (UpdateSubscriptionStatusRequest.responseObject != null) {
//
//            } else {
//
//            }
//        } else {
//            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
//        }
//    }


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


    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!isHidden()) {
        }
    }
}
