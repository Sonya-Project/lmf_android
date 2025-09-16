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
import com.urway.careership_android.IntroAuxiliaries.WebServices.Intro_WebHit_Post_ResendVerifyCode;
import com.urway.careership_android.IntroAuxiliaries.WebServices.Intro_WebHit_Post_Signup;
import com.urway.careership_android.IntroAuxiliaries.WebServices.Intro_WebHit_Post_VerifyCode;
import com.urway.careership_android.MainActivity;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.IWebCallback;
import com.urway.careership_android.Utils.PinEntryView;


public class OTPVerificationFragment extends Fragment implements View.OnClickListener {
    TextView txvHeader, txvResend;
    EditText edtName, edtEmail, edtPassword, edtConfPassword;
    PinEntryView pinEntryView;

    Button btnNext;
    RelativeLayout rlBack;
    ImageView imvHidePassword, imvHideConfPassword;

    String pinCode ="";
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_otp_verification, container, false);
        init();
        bindViews(frg);
        return frg;
    }

    void init() {

    }

    void bindViews(View frg) {
        txvResend = frg.findViewById(R.id.frg_otp_txv_resend);
        rlBack = frg.findViewById(R.id.frg_otp_rl_back);
        pinEntryView = frg.findViewById(R.id.frg_otpverification_pin_entry);

        btnNext = frg.findViewById(R.id.frg_signin_btn_next);

        btnNext.setOnClickListener(this);
        rlBack.setOnClickListener(this);
        txvResend.setOnClickListener(this);

        pinEntryView.setOnPinEnteredListener(new PinEntryView.OnPinEnteredListener() {
            @Override
            public void onPinEntered(String pin) {
                if(pin.length() ==6){
                    pinCode = pin;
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

    public void requestVerifyCode() {
//        AppConfig.getInstance().mTempNewUser.VerfctnCode = pinCode;
        showProgDialog();
        Intro_WebHit_Post_VerifyCode intro_webHit_post_verifyCode = new Intro_WebHit_Post_VerifyCode();
        intro_webHit_post_verifyCode.verifyCode(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showVerifyCodeResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showVerifyCodeResults(false, ex.toString());
            }
        }, pinCode);
    }

    public void showVerifyCodeResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
//            if (getActivity()!=null)
//                ((IntroActivity)getActivity()).navToMain();
            if(AppConfig.getInstance().isComingFromForgotPassword){
                navToUpdatePasswordFragment();
            }else {
//                navToUpdatePasswordFragment();
                ((IntroActivity)getActivity()).navToMain();
            }

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    public void requestResend() {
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


    private void navToUpdatePasswordFragment() {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new UpdatePasswordFragment();
        ft.add(R.id.act_intro_content_frg, frgSignIn, AppConstt.FragTag.FN_ChangePasswordFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_ChangePasswordFragment);
        ft.hide(this);
        ft.commit();
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.frg_otp_rl_back:
                if (getActivity() != null)
                    getActivity().getSupportFragmentManager().popBackStack();
                break;
            case R.id.frg_signin_btn_next:
                if(pinEntryView.getText().toString().length() >3){
                    requestVerifyCode();
                }else {
                    CustomToast.showToastMessage(getActivity(), "Please enter valid Pin Code",
                            Toast.LENGTH_LONG);
                }

                break;
            case R.id.frg_otp_txv_resend:
                requestResend();
                break;
            default:
                break;
        }
    }
}

