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
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.urway.careership_android.AppConfig;
import com.urway.careership_android.IntroAuxiliaries.WebServices.Intro_WebHit_Post_ResendVerifyCode;
import com.urway.careership_android.IntroAuxiliaries.WebServices.Intro_WebHit_Post_SignIn;
import com.urway.careership_android.MainActivity;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.IWebCallback;


public class ForgotPasswordFragment extends Fragment implements View.OnClickListener {
    TextView txvLogin;
    EditText edtEmail;
    Button btnNext;
    RelativeLayout rlBack;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_forgot_password, container, false);
        init();
        bindViews(frg);
        return frg;
    }

    void init() {

    }

    void bindViews(View frg) {
        txvLogin = frg.findViewById(R.id.frg_forgotpasswr_txv_signin);
        rlBack = frg.findViewById(R.id.frg_signup_number_rl_back_cntnr);
        edtEmail = frg.findViewById(R.id.frg_forgotpasswr_edt_email);

        btnNext = frg.findViewById(R.id.frg_forgotpasswr_btn_next);

        btnNext.setOnClickListener(this);
        rlBack.setOnClickListener(this);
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

    public void requestResend() {
        AppConfig.getInstance().mTempNewUser.Email = edtEmail.getText().toString();
        showProgDialog();
        Intro_WebHit_Post_ResendVerifyCode intro_webHit_post_resendVerifyCode = new Intro_WebHit_Post_ResendVerifyCode();
        intro_webHit_post_resendVerifyCode.verifyCode(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showResendCodeResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showResendCodeResults(false, ex.toString());
            }
        });
    }

    public void showResendCodeResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
//            if (getActivity()!=null)
//                ((IntroActivity)getActivity()).navToMain();
            navtoOTPVerificationFragment();
            CustomToast.showToastMessage(getActivity(), "Verification code has been sent to your email", Toast.LENGTH_LONG);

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



    private void navtoOTPVerificationFragment() {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new OTPVerificationFragment();
        ft.add(R.id.act_intro_content_frg, frgSignIn, AppConstt.FragTag.FN_VerificationFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_VerificationFragment);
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
            case R.id.frg_forgotpasswr_btn_next:
                if (edtEmail.getText().toString().length() > 0 &&
                edtEmail.getText().toString().matches(AppConstt.EMAIL_PATTERN)) {
                    AppConfig.getInstance().isComingFromForgotPassword =true;
                       requestResend();
                   // navtoOTPVerificationFragment();
                } else {
                    CustomToast.showToastMessage(getActivity(), "Please enter valid Email Address",
                            Toast.LENGTH_LONG);
                }
                break;
            case R.id.frg_forgotpasswr_txv_signin:

                break;
            default:
                break;
        }
    }
}

