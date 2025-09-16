package com.urway.careership_android.IntroAuxiliaries;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.urway.careership_android.AppConfig;
import com.urway.careership_android.IntroAuxiliaries.WebServices.Intro_WebHit_Post_SignIn;
import com.urway.careership_android.IntroAuxiliaries.WebServices.Intro_WebHit_Post_Signup;
import com.urway.careership_android.MainActivity;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.IWebCallback;

import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class SignupFragment extends Fragment implements View.OnClickListener {
    TextView txvHeader, txvLogin;
    EditText edtName, edtEmail, edtPassword, edtConfPassword;
    Button btnNext;
    RelativeLayout rlBack;
    ImageView imvHidePassword, imvHideConfPassword, iv_back;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_signup_email, container, false);
        init();
        bindViews(frg);
        return frg;
    }

    void init() {

    }

    void bindViews(View frg) {
        txvHeader = frg.findViewById(R.id.frg_phone_number_txv_frg_title);
        txvLogin = frg.findViewById(R.id.frg_signin_txv_signup);
        rlBack = frg.findViewById(R.id.frg_signup_number_rl_back_cntnr);
        edtName = frg.findViewById(R.id.frg_signup_edt_name);
        edtEmail = frg.findViewById(R.id.frg_signup_edt_email);
        edtPassword = frg.findViewById(R.id.frg_signin_edt_password);
        edtConfPassword = frg.findViewById(R.id.frg_signin_edt_cnf_password);

        btnNext = frg.findViewById(R.id.frg_signin_btn_next);

        imvHidePassword = frg.findViewById(R.id.frg_signup_imv_hide);
        imvHideConfPassword = frg.findViewById(R.id.frg_signup_imv_conf_password_hide);
        iv_back = frg.findViewById(R.id.iv_back);

        btnNext.setOnClickListener(this);
        rlBack.setOnClickListener(this);
        txvLogin.setOnClickListener(this);
        imvHidePassword.setOnClickListener(this);
        imvHideConfPassword.setOnClickListener(this);
        iv_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().getSupportFragmentManager().popBackStack();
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

    public void requestRegister() {
        showProgDialog();
        Intro_WebHit_Post_Signup intro_webHit_post_signup = new Intro_WebHit_Post_Signup();
        intro_webHit_post_signup.postRegister(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showSignupResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showSignupResults(false, ex.toString());
            }
        });
    }

    public void showSignupResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
//            if (getActivity()!=null)
//                ((IntroActivity)getActivity()).navToMain();
            AppConfig.getInstance().mTempNewUser.Email = edtEmail.getText().toString();
            navToOTPVerificationFragment();
            CustomToast.showToastMessage(getActivity(), "Verification code has been send to your email.", Toast.LENGTH_LONG);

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


    private void navToOTPVerificationFragment() {
        AppConfig.getInstance().isComingFromForgotPassword = false;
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

    void performRegisterUser() {
        if (edtName.getText().toString().length() > 0) {
            if (edtEmail.getText().toString().length() > 0 &&
                    edtEmail.getText().toString().matches(AppConstt.EMAIL_PATTERN)) {
                if (edtPassword.getText().toString().length() > 0 && validatePassword(edtPassword.getText().toString())) {
                    if (edtConfPassword.getText().toString().length() > 0) {
                        if (edtPassword.getText().toString().equalsIgnoreCase(edtConfPassword.getText().toString())) {
                            AppConfig.getInstance().mTempNewUser = new DModelNewUser();
                            AppConfig.getInstance().mTempNewUser.Name = edtName.getText().toString();
                            AppConfig.getInstance().mTempNewUser.Email = edtEmail.getText().toString();
                            AppConfig.getInstance().mTempNewUser.Password = edtPassword.getText().toString();
                            requestRegister();
                        } else
                            CustomToast.showToastMessage(getActivity(), "Password and confirm password mismatched",
                                    Toast.LENGTH_SHORT);
                    } else
                        CustomToast.showToastMessage(getActivity(), "Please enter valid Confirm Password",
                                Toast.LENGTH_SHORT);
                } else
                {
                    CustomToast.showToastMessage(getActivity(), "Please enter valid Password",
                            Toast.LENGTH_SHORT);
                    edtPassword.setError("Password must contain at least one uppercase, one lowercase, one digit, one special character (@#$%^&+=!), and be 8 to 20 characters long.");
                }

            } else {
                CustomToast.showToastMessage(getActivity(), "Please enter valid Email Address",
                        Toast.LENGTH_LONG);
            }
        } else {
            CustomToast.showToastMessage(getActivity(), "Please enter valid Name",
                    Toast.LENGTH_LONG);
        }
    }

    private void navToSigninScreen() {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new SignInNewFragment();
        ft.add(R.id.act_intro_content_frg, frgSignIn, AppConstt.FragTag.FN_SignInFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_SignInFragment);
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
                performRegisterUser();
//                navToOTPVerificationFragment();
                break;
            case R.id.frg_signin_txv_signup:
                navToSigninScreen();
                break;
            case R.id.frg_signup_imv_hide:
                if (edtPassword.getTransformationMethod().equals(PasswordTransformationMethod.getInstance())) {
                    imvHidePassword.setImageResource(R.drawable.ic_show);
                    //Show Password
                    edtPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                } else {

                    //Hide Password
                    imvHidePassword.setImageResource(R.drawable.ic_hide);
                    edtPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
                break;
            case R.id.frg_signup_imv_conf_password_hide:
                if (edtConfPassword.getTransformationMethod().equals(PasswordTransformationMethod.getInstance())) {
                    imvHideConfPassword.setImageResource(R.drawable.ic_show);
                    //Show Password
                    edtConfPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                } else {

                    //Hide Password
                    imvHideConfPassword.setImageResource(R.drawable.ic_hide);
                    edtConfPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
                break;
            default:
                break;
        }
    }

    public void navigateBack() {
        FragmentManager fragmentManager = requireActivity().getSupportFragmentManager();
        if (fragmentManager.getBackStackEntryCount() > 0) {
            fragmentManager.popBackStack();
        } else {
            requireActivity().onBackPressed();
        }
    }

    private Boolean validatePassword(String password) {
        Boolean check = false;
        // Minimum and maximum length of the password
        int minLength = 8;
        int maxLength = 20;

        // Regular expression to enforce password complexity
        String passwordPattern = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{" + minLength + "," + maxLength + "}$";
        Pattern pattern = Pattern.compile(passwordPattern);
        Matcher matcher = pattern.matcher(password);
        if (matcher.matches())
            check = true;
        else
            check = false;
        return check;
    }
}

