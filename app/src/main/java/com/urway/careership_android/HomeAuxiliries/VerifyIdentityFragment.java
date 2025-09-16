package com.urway.careership_android.HomeAuxiliries;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.squareup.picasso.Picasso;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.HomeAuxiliries.WebServices.DModel_InterestTags;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_getPose;
import com.urway.careership_android.IntroAuxiliaries.ForgotPasswordFragment;
import com.urway.careership_android.IntroAuxiliaries.SignupFragment;
import com.urway.careership_android.IntroAuxiliaries.WebServices.Intro_WebHit_Post_addPoseImage;
import com.urway.careership_android.MainActivity;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IWebCallback;
import com.urway.careership_android.Utils.RoundedCornerImageView;

import java.io.File;
import java.util.ArrayList;


public class VerifyIdentityFragment extends Fragment implements View.OnClickListener {
    TextView txvHeader, txvForgetPassword, txvSignup;
    EditText edtEmail, edtPassword;
    Button btnNext;
    RelativeLayout rlBack;

    LinearLayout llTakeSelfie;
    RecyclerView rcvInterestTags;
    InterestTagsAdapter adapter;
    ArrayList<DModel_InterestTags> listData;
    ArrayList<String> listTags;

    RoundedCornerImageView imvPose, imvPoseSamll, imvUser;
    File file;
    String strPoseImageId;

    private DotsIndicator circlePageIndicator;

    ArrayAdapter<String> arrayAdapter;
    Spinner sprExistingPersonalLoan, sprHowManyloans, sprtermLeft;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_verify_identity, container, false);
        init();
        bindViews(frg);
        return frg;
    }

    @Override
    public void onResume() {
        super.onResume();
        requestGetPose();
    }

    void init() {
        listData = new ArrayList<>();
        listTags = new ArrayList<>();
    }

    void bindViews(View frg) {
        txvHeader = frg.findViewById(R.id.frg_phone_number_txv_frg_title);
        imvPose = frg.findViewById(R.id.frg_verify_identity_imb_pose);
        imvPoseSamll = frg.findViewById(R.id.frg_verify_identity_imb_pose_small);
        imvUser = frg.findViewById(R.id.frg_verify_identity_imb_user);
        llTakeSelfie = frg.findViewById(R.id.frg_verify_identity_ll_take_selfie);
        txvHeader.setText("Welcome " + AppConfig.getInstance().mUser.FullName);

        imvPose.setRadius(14.0f);

        llTakeSelfie.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callImagePicker();
            }
        });
    }

    void callImagePicker() {
        ImagePicker.with(getActivity())
                .compress(1024)            //Final image size will be less than 1 MB(Optional)
                .maxResultSize(1080, 1080)    //Final image resolution will be less than 1080 x 1080(Optional)
                .start();
    }

    public void requestGetPose() {
        showProgDialog();
        Home_WebHit_GET_getPose homeWebHitGetGetPose = new Home_WebHit_GET_getPose();
        homeWebHitGetGetPose.getHome(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showGetPoseResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showGetPoseResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    void showGetPoseResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            if (Home_WebHit_GET_getPose.responseObject != null &&
                    Home_WebHit_GET_getPose.responseObject.getData() != null) {

                String imagePath = AppConfig.getInstance().getBaseUrlImage() + Home_WebHit_GET_getPose.responseObject.getData().getName();
                Log.d("LOG_C", "pose image: " + imagePath);
               /* Picasso.get().load(FileUtil.getRightAngleImage(imagePath)).rotate(FileUtil.getCameraPhotoOrientation(imagePath)).placeholder(R.drawable.ic_user_placholder).into(imvPose);
                Picasso.get().load(FileUtil.getRightAngleImage(imagePath)).rotate(FileUtil.getCameraPhotoOrientation(imagePath)).placeholder(R.drawable.ic_user_placholder).into(imvPoseSamll);
*/
                Glide.with(getActivity()).load(FileUtil.getRightAngleImage(imagePath)).placeholder(R.drawable.ic_user_placholder).into(imvPose);
                Glide.with(getActivity()).load(FileUtil.getRightAngleImage(imagePath)).placeholder(R.drawable.ic_user_placholder).into(imvPoseSamll);
                strPoseImageId = Home_WebHit_GET_getPose.responseObject.getData().getId() + "";

            }

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }

//        ImagePicker.with(getActivity())
//                .crop()
//                .maxResultSize(1080, 1080, true)	//Final image resolution will be less than 1080 x 1080(Optional)
//                .start();
    }

    public void requestAddPoseImage() {
        if (file != null) {

            showProgDialog();
            Intro_WebHit_Post_addPoseImage introWebHitPostAddPoseImage = new Intro_WebHit_Post_addPoseImage();
            introWebHitPostAddPoseImage.addPoseImage(new IWebCallback() {
                @Override
                public void onWebResult(boolean isSuccess, String strMsg) {
                    showAddPoseImageResults(isSuccess, strMsg);
                }

                @Override
                public void onWebException(Exception ex) {
                    showAddPoseImageResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
                }
            }, file, strPoseImageId);
        } else {
            CustomToast.showToastMessage(getActivity(), "Please add your image for verification",
                    Toast.LENGTH_SHORT);
        }
    }

    void showAddPoseImageResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            if (Intro_WebHit_Post_addPoseImage.responseObject != null) {
                if(getActivity()!=null){
                    ((MainActivity)getActivity()).navToLiveFeedFragment();
                }

            }

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }

//        ImagePicker.with(getActivity())
//                .crop()
//                .maxResultSize(1080, 1080, true)	//Final image resolution will be less than 1080 x 1080(Optional)
//                .start();
    }

    public void updateImage(Uri uri, File _file) {
        imvUser.setVisibility(View.VISIBLE);
        imvPose.setVisibility(View.GONE);
        imvPoseSamll.setVisibility(View.VISIBLE);
        file = _file;

        Log.d("LOG_C", "updateImage 2 called");

        imvUser.setImageURI(uri);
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

    private void navToSignUpFragment() {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new SignupFragment();
        ft.add(R.id.act_intro_content_frg, frgSignIn, AppConstt.FragTag.FN_SignUpFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_SignUpFragment);
        ft.hide(this);
        ft.commit();
    }

    private void navToForgotPasswordFragment() {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new ForgotPasswordFragment();
        ft.add(R.id.act_intro_content_frg, frgSignIn, AppConstt.FragTag.FN_ForgotPasswordFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_ForgotPasswordFragment);
        ft.hide(this);
        ft.commit();
    }

    private void navToSubscriptionPlansFragment() {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new SubscriptionPlansFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_SubscriptionPlansFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_SubscriptionPlansFragment);
        ft.hide(this);
        ft.commit();
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.frg_signup_number_rl_back_cntnr:
                if (getActivity() != null)
                    getActivity().getSupportFragmentManager().popBackStack();
                break;
            case R.id.frg_signin_txv_forgetpassword:
                AppConfig.getInstance().isComingFromForgotPassword = true;
                navToForgotPasswordFragment();
                break;
            case R.id.frg_signin_txv_signup:
                AppConfig.getInstance().isComingFromForgotPassword = false;
                navToSignUpFragment();
                break;
            default:
                break;
        }
    }
}

