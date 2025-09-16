package com.urway.careership_android.MoreAuxiliaries;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.bumptech.glide.Glide;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.DModel_MentorForm;
import com.urway.careership_android.ConnectAuxiliries.MentorProfileFragment;
import com.urway.careership_android.ConnectAuxiliries.MentoringProgramOneFragment;
import com.urway.careership_android.MoreAuxiliaries.WebServices.Setting_WebHit_Post_updateProfile;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CircleImageView;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IWebCallback;

public class ProfileFragment extends Fragment {
    EditText edtName, edtEmil, edtPhone, edtAbout;
    CircleImageView imvUser;
    Button btnUpdate;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_profile, container, false);
        init();
        bindViews(frg);


        return frg;
    }

    void init() {

    }

    void bindViews(View frg) {
        edtName = frg.findViewById(R.id.frg_prfile_edt_name);
        edtEmil = frg.findViewById(R.id.frg_prfile_edt_email);
        edtPhone = frg.findViewById(R.id.frg_prfile_edt_phone);
        edtAbout = frg.findViewById(R.id.frg_prfile_edt_about);
        imvUser = frg.findViewById(R.id.frg_profile_imv_user);
        btnUpdate = frg.findViewById(R.id.frg_profile_btn_update);

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(edtName.getText().toString().length()>0){

//                    if(edtPhone.getText().toString().length()>11){

                        requestUpdateProfile();

//                    }else {
//                        CustomToast.showToastMessage(getActivity(), "Please enter valid Phone number",
//                                Toast.LENGTH_SHORT);
//                    }

                }else {
                    CustomToast.showToastMessage(getActivity(), "Please enter valid name",
                            Toast.LENGTH_SHORT);
                }

            }
        });


        edtName.setText(AppConfig.getInstance().mUser.FullName);
        edtEmil.setText(AppConfig.getInstance().mUser.Email);
        edtPhone.setText(AppConfig.getInstance().mUser.Phone);
//        edtName.setText(AppConfig.getInstance().mUser.FullName);


        if (AppConfig.getInstance().mUser.Image!=null &&
                AppConfig.getInstance().mUser.Image.length()>0){

           /* Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+AppConfig.getInstance().mUser.Image))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+AppConfig.getInstance().mUser.Image))
                    .placeholder(R.drawable.shp_circle_gray_gradient)
                    .into(imvUser);*/

            Glide.with(getActivity()).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() +AppConfig.getInstance().mUser.Image))
                    .placeholder(R.drawable.shp_circle_gray_gradient).into(imvUser);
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


    public  void requestUpdateProfile(){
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
        }, edtName.getText().toString(), edtPhone.getText().toString(),null, null,
                "", "", "", "", "", "" , "", null);
    }

    void showUpdateProfileResults(boolean isSuccess, String strMsg){
        dismissProgDialog();
        if (isSuccess){
            CustomToast.showToastMessage(getActivity(), "Profile Updated Successfully", Toast.LENGTH_SHORT);

        }else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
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


    private void navToMentorProfileFragment(Bundle args) {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new MentorProfileFragment();
        frgSignIn.setArguments(args);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_MentorProfileFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_MentorProfileFragment);
        ft.hide(this);
        ft.commit();
    }


}
