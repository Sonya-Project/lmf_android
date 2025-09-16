package com.urway.careership_android.MoreAuxiliaries;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.bumptech.glide.Glide;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.android.material.tabs.TabLayout;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.DModelSuggestions;
import com.urway.careership_android.ConnectAuxiliries.DModel_MentorForm;
import com.urway.careership_android.ConnectAuxiliries.MentorProfileFragment;
import com.urway.careership_android.ConnectAuxiliries.MentoringProgramOneFragment;
import com.urway.careership_android.ConnectAuxiliries.PagerAdapter;
import com.urway.careership_android.ConnectAuxiliries.SuggestionsAdapter;
import com.urway.careership_android.ConnectAuxiliries.WebServices.Connect_WebHit_Post_viewMenteeRequests;
import com.urway.careership_android.ConnectAuxiliries.WebServices.Connect_WebHit_Post_viewSuggestedMentors;
import com.urway.careership_android.HomeAuxiliries.InterestTagsFragment;
import com.urway.careership_android.HomeAuxiliries.SubscriptionPlansFragment;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_defaults;
import com.urway.careership_android.LiveFeeds.UserProfileFragment;
import com.urway.careership_android.MainActivity;
import com.urway.careership_android.MoreAuxiliaries.WebServices.More_WebHit_GET_deleteMyAccount;
import com.urway.careership_android.MoreAuxiliaries.WebServices.Setting_WebHit_Post_updateProfile;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CircleImageView;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.ExpandableHeightGridView;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IWebCallback;
import com.urway.careership_android.Utils.RoundedCornerImageView;

import java.io.File;
import java.util.ArrayList;

public class MoreFragment extends Fragment implements View.OnClickListener {
    TextView txvAbout, txvContactUs, txvSearchUsers, txvSubscritions, txvInterests,
            txvDeleteAccount, txvPrivacyPolicy, txvTerms, txvCommunity, txvResources,
            txvEdiServices, txvResearch, txvBlog, txvEdit, txvUserName;

    RelativeLayout rlEdit, rlCapture, rlSubscription, rlCommunity, rlSavedItems, rlAbout, rlContactUs, rlTerms, rlPrivacy, rlDelete, rlLogout;
    Button btnLogout;
    CircleImageView imvUser;
    ArrayList<DModelSuggestions> listData;
    String type = "";

    File file;
//    Button btnNext;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_more, container, false);
        init();
        bindViews(frg);


        return frg;
    }

    void init() {
        listData = new ArrayList<>();
    }

    void bindViews(View frg) {

        rlAbout = frg.findViewById(R.id.frg_more_rl_about_us);
        rlContactUs = frg.findViewById(R.id.frg_more_rl_contact_us);
        rlCommunity = frg.findViewById(R.id.frg_more_rl_community);
        rlSavedItems = frg.findViewById(R.id.frg_more_rl_saved_items);
        rlSubscription = frg.findViewById(R.id.frg_more_rl_subscription);
        rlDelete = frg.findViewById(R.id.frg_more_rl_delete_account);
        rlPrivacy = frg.findViewById(R.id.frg_more_rl_privacy);
        rlTerms = frg.findViewById(R.id.frg_more_rl_terms);
        rlCapture = frg.findViewById(R.id.frg_user_profile_rl_capture);
        rlEdit = frg.findViewById(R.id.frg_more_rl_edit);
        rlLogout = frg.findViewById(R.id.frg_more_rl_logout);

        txvUserName = frg.findViewById(R.id.frg_more_txv_name);
        imvUser = frg.findViewById(R.id.frg_user_profile_imv_user);


        rlAbout.setOnClickListener(this);
        rlContactUs.setOnClickListener(this);
        rlCommunity.setOnClickListener(this);
        rlSavedItems.setOnClickListener(this);
        rlSubscription.setOnClickListener(this);
        rlDelete.setOnClickListener(this);
        rlPrivacy.setOnClickListener(this);
        rlTerms.setOnClickListener(this);
        rlCapture.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            callImagePicker();
            }
        });

        rlLogout.setOnClickListener(this);

        txvUserName.setText(AppConfig.getInstance().mUser.FullName);

        if (AppConfig.getInstance().mUser.Image != null &&
                AppConfig.getInstance().mUser.Image.length() > 0) {

        /*    Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + AppConfig.getInstance().mUser.Image))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage() + AppConfig.getInstance().mUser.Image))
                    .placeholder(R.drawable.shp_circle_gray_gradient)
                    .into(imvUser);
*/
            Glide.with(getActivity()).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() +AppConfig.getInstance().mUser.Image))
                    .placeholder(R.drawable.shp_circle_gray_gradient).into(imvUser);

        }


        rlEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navToUserProfileFragment(AppConfig.getInstance().mUser.User_Id + "", true);
            }
        });

    }

    void callImagePicker() {
        ImagePicker.with(getActivity())
                .compress(1024)            //Final image size will be less than 1 MB(Optional)
                .maxResultSize(1080, 1080)    //Final image resolution will be less than 1080 x 1080(Optional)
                .start();
    }

    public void updateImage(Uri uri, File _file) {
        imvUser.setImageURI(uri);

        file = _file;

        Log.d("LOG_SOCKET", "updateImage file path: "+file.getAbsolutePath());

        requestUpdateProfile();

//        requestUpdateProfile();
    }

    public  void requestUpdateProfile(){
        if(file!=null){

            showProgDialog();
            Setting_WebHit_Post_updateProfile setting_webHit_post_updateProfile = new Setting_WebHit_Post_updateProfile();
            setting_webHit_post_updateProfile.updateProfile(new IWebCallback() {
                                                                @Override
                                                                public void onWebResult(boolean isSuccess, String strMsg) {
                                                                    showUpdateProfileResults(isSuccess, strMsg);
                                                                }

                                                                @Override
                                                                public void onWebException(Exception ex) {
                                                                    showUpdateProfileResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
                                                                }
                                                            }, "", "",null, null,
                    "", "", "", "", "", "" , "",file);
        }
    }

    void showUpdateProfileResults(boolean isSuccess, String strMsg){
        dismissProgDialog();
        if (isSuccess){

            txvUserName.setText(AppConfig.getInstance().mUser.FullName);

          /*  if (AppConfig.getInstance().mUser.Image != null &&
                    AppConfig.getInstance().mUser.Image.length() > 0) {

              *//*  Picasso.get()
                        .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + AppConfig.getInstance().mUser.Image))
                        .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage() + AppConfig.getInstance().mUser.Image))
                        .placeholder(R.drawable.shp_circle_gray_gradient)
                        .into(imvUser);*//*

                Glide.with(getActivity()).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() +AppConfig.getInstance().mUser.Image))
                        .placeholder(R.drawable.shp_circle_gray_gradient).into(imvUser);
            }*/
            CustomToast.showToastMessage(getActivity(), "Profile image updated successfully", Toast.LENGTH_SHORT);

        }else {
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
        bundle.putBoolean("key_is_mentor", false);
        frgSignIn.setArguments(bundle);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_UserProfileFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_UserProfileFragment);
        ft.hide(this);
        ft.commit();
    }

    public void requestDefaukts() {
        showProgDialog();
        Home_WebHit_GET_defaults home_webHit_get_defaults = new Home_WebHit_GET_defaults();
        home_webHit_get_defaults.getHome(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showDefaultsResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showDefaultsResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }


    public void showDefaultsResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            checkInitialData();

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    public void checkInitialData() {

        if (Home_WebHit_GET_defaults.responseObject != null &&
                Home_WebHit_GET_defaults.responseObject.getData() != null) {

//            if (Home_WebHit_GET_defaults.responseObject.getData().getUser().getRole() == null) {
            Log.d("LOG_LMF", "checkInitialData: " + Home_WebHit_GET_defaults.responseObject.getData().getUser().getIsRequestedForm());
            if (Home_WebHit_GET_defaults.responseObject.getData().getUser().getIsRequestedForm().equalsIgnoreCase("no")) {

            } else {

                if (Home_WebHit_GET_defaults.responseObject.getData().getUser().getRole() != null &&
                        Home_WebHit_GET_defaults.responseObject.getData().getUser().getRole().equalsIgnoreCase("mentor")) {

                    type = "mentor";


                } else if (Home_WebHit_GET_defaults.responseObject.getData().getUser().getRole() != null &&
                        Home_WebHit_GET_defaults.responseObject.getData().getUser().getRole().equalsIgnoreCase("mentee")) {

                    if( Home_WebHit_GET_defaults.responseObject.getData().getUser().isSubscriptionStatus()){

                        rlSubscription.setVisibility(View.VISIBLE);

                    }else {
                        rlSubscription.setVisibility(View.GONE);
                    }
                    type = "mentee";
                } else {
                    CustomToast.showToastMessage(getActivity(), "our mentorship request has been sent to admin for approval.",
                            Toast.LENGTH_LONG);
                }

            }
        }
    }


    void navToWeb(String url) {
        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(browserIntent);
    }

    public void requestDeleteAccount() {
        showProgDialog();
        More_WebHit_GET_deleteMyAccount more_webHit_get_deleteMyAccount = new More_WebHit_GET_deleteMyAccount();
        more_webHit_get_deleteMyAccount.getHome(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showDeleteAccountResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showDeleteAccountResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    void showDeleteAccountResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
            if (More_WebHit_GET_deleteMyAccount.responseObject != null) {
                CustomToast.showToastMessage(getActivity(), "Account has been deleted successfully",
                        Toast.LENGTH_SHORT);
                AppConfig.getInstance().navtoLogin();

            }

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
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


    public void showDeleteAccountDialog() {
        Dialog dlgDeleteAccount;


        dlgDeleteAccount = new Dialog(getActivity());
        dlgDeleteAccount.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dlgDeleteAccount.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        dlgDeleteAccount.setContentView(R.layout.dlg_delete_account);
        dlgDeleteAccount.setCancelable(true);
        dlgDeleteAccount.show();


        Button btnContinue = dlgDeleteAccount.findViewById(R.id.dlg_delete_account_btn_continue);
        Button btnCancel = dlgDeleteAccount.findViewById(R.id.dlg_delete_account_btn_cancel);


        btnContinue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (dlgDeleteAccount != null)
                    dlgDeleteAccount.dismiss();

                requestDeleteAccount();

            }
        });

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (dlgDeleteAccount != null)
                    dlgDeleteAccount.dismiss();


            }
        });

    }


    private void navToMentorSingupFragmenet() {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new MentoringProgramOneFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_MentorSignupOneFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_MentorSignupOneFragment);
        ft.hide(this);
        ft.commit();
    }

    private void navToEditProfileFragment() {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new ProfileFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_ProfileFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_ProfileFragment);
        ft.hide(this);
        ft.commit();
    }

    private void navToContactUsFragment() {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new ContactUsFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_ContactUsFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_ContactUsFragment);
        ft.hide(this);
        ft.commit();
    }

    private void navToSavedItems() {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new AllFavouritFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_FavouritFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_FavouritFragment);
        ft.hide(this);
        ft.commit();
    }
    private void navToCommunityFragment() {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new CommunityFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_CommunityFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_CommunityFragment);
        ft.hide(this);
        ft.commit();
    }

    private void navToSubscriptionFragment() {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new SubscriptionPlansFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_SubscriptionPlansFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_SubscriptionPlansFragment);
        ft.hide(this);
        ft.commit();
    }


    private void navToAboutFragment() {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new AboutFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_AboutFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_AboutFragment);
        ft.hide(this);
        ft.commit();
    }


    private void navToInterstTagsFragment() {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new InterestTagsFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_InterestFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_InterestFragment);
        ft.hide(this);
        ft.commit();
    }


    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.frg_more_rl_about_us:
               navToWeb("https://www.lmfnetwork.com/about_us");
                break;
            case R.id.frg_more_rl_contact_us:
                navToContactUsFragment();
                break;
            case R.id.frg_more_rl_subscription:
                navToSubscriptionFragment();
                break;

            case R.id.frg_more_rl_delete_account:
                showDeleteAccountDialog();
                break;
            case R.id.frg_more_rl_privacy:
                break;
            case R.id.frg_more_rl_terms:
                navToWeb("https://drive.google.com/drive/folders/1a5QGjNuMC8ymBiq4-p5Zi22NgR3IM8AY");
                break;
            case R.id.frg_more_rl_community:
                navToCommunityFragment();
                break;
            case R.id.frg_more_rl_saved_items:
               navToSavedItems();
                break;
            case R.id.frg_more_rl_logout:
                AppConfig.getInstance().navtoLogin();
                break;
            default:
                break;

        }
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        try {

            if (!isHidden()) {
                ((MainActivity) getContext()).setBottomTabVisiblity(View.VISIBLE);
            }
        } catch (Exception e) {

        }

    }


}
