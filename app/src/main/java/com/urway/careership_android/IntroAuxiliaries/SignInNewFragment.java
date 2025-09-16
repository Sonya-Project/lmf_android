package com.urway.careership_android.IntroAuxiliaries;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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

import com.urway.careership_android.AppConfig;
import com.urway.careership_android.IntroActivity;
import com.urway.careership_android.IntroAuxiliaries.WebServices.Intro_WebHit_Post_SignIn;
import com.urway.careership_android.MainActivity;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.IWebCallback;


public class SignInNewFragment extends Fragment implements View.OnClickListener {
    TextView txvHeader, txvForgetPassword, txvSignup;
    EditText edtEmail, edtPassword;
    Button btnNext;
    RelativeLayout rlBack;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_signin_new, container, false);
        init();
        bindViews(frg);
        return frg;
    }

    void init() {

    }

    void bindViews(View frg) {

        txvHeader = frg.findViewById(R.id.frg_phone_number_txv_frg_title);
        txvForgetPassword = frg.findViewById(R.id.frg_signin_txv_forgetpassword);
        txvSignup = frg.findViewById(R.id.frg_signin_txv_signup);
       rlBack = frg.findViewById(R.id.frg_signup_number_rl_back_cntnr);
        edtEmail = frg.findViewById(R.id.frg_signin_edt_email);
        edtPassword = frg.findViewById(R.id.frg_signin_edt_password);

        btnNext = frg.findViewById(R.id.frg_signin_btn_next);

        btnNext.setOnClickListener(this);
       rlBack.setOnClickListener(this);
        txvForgetPassword.setOnClickListener(this);
        txvSignup.setOnClickListener(this);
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

    public void requestSignin() {
        showProgDialog();
        Intro_WebHit_Post_SignIn intro_webHit_post_signIn = new Intro_WebHit_Post_SignIn();
        intro_webHit_post_signIn.signIn(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showSignInResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showSignInResults(false, ex.toString());
            }
        }, edtEmail.getText().toString(), edtPassword.getText().toString());
    }

    public void showSignInResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
            if (getActivity()!=null)
                ((IntroActivity)getActivity()).navToMain();
            CustomToast.showToastMessage(getActivity(), "Login Success", Toast.LENGTH_SHORT);

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    private void showProfile() {

//        Log.d("SERVER_TOKEN", AppConfig.getInstance().mUser.Authorization);
        Intent intent = new Intent();
//        if (AppConfig.getInstance().mUser.Type == AppConstt.UserType.CUSTOMER)
        intent.setClass(getActivity(), MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
        startActivity(intent);

//        getActivity().overridePendingTransition(0, 0);
        getActivity().finish();//Not required in the backstack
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

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.frg_signup_number_rl_back_cntnr:
                if (getActivity() != null)
                    getActivity().getSupportFragmentManager().popBackStack();
                break;
            case R.id.frg_signin_btn_next:
                if (edtEmail.getText().toString().length() > 0) {
                    if (edtPassword.getText().toString().length() > 0) {
                        requestSignin();
                    } else
                        CustomToast.showToastMessage(getActivity(), "Please enter valid Password",
                                Toast.LENGTH_SHORT);
                } else {
                    CustomToast.showToastMessage(getActivity(), "Please enter valid Email Address",
                            Toast.LENGTH_LONG);
                }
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

