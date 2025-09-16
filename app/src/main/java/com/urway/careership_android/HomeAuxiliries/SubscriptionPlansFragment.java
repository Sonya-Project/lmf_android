package com.urway.careership_android.HomeAuxiliries;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.flexbox.FlexDirection;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.flexbox.JustifyContent;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.WebServices.Connect_WebHit_Post_freetrial;
import com.urway.careership_android.HomeAuxiliries.WebServices.DModel_InterestTags;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_getMySubscription;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_viewInterestTags;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_Post_addInterestTags;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_Post_useAccessCode;
import com.urway.careership_android.HomeAuxiliries.WebServices.Settings_WebHit_GET_getSubscriptionPlans;
import com.urway.careership_android.IntroAuxiliaries.ForgotPasswordFragment;
import com.urway.careership_android.IntroAuxiliaries.SignupFragment;
import com.urway.careership_android.IntroAuxiliaries.WebServices.Intro_WebHit_Post_SignIn;
import com.urway.careership_android.MainActivity;
import com.urway.careership_android.MoreAuxiliaries.WebServices.Setting_WebHit_Post_createSubscription;
import com.urway.careership_android.MoreAuxiliaries.WebviewFragment;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IWebCallback;

import java.util.ArrayList;


public class SubscriptionPlansFragment extends Fragment implements View.OnClickListener {
    TextView txvHeader, txvForgetPassword, txvSignup;
    LinearLayout llAccessCode, llMonthly, llYearly, llFreeTrial, llEditAccessccode,
            llParentCntnr;
    TextView txvAccessCode, txvMonthly, txvMonthlyPrice, txvYearly, txvYearlyPrice,
            txvUseFreeTrial, txvTitle;

    EditText edtEmail, edtPassword, edtAccessCode;
    Button btnSubscribe;
    RelativeLayout rlBack;
    RecyclerView rcvInterestTags;
    InterestTagsAdapter adapter;
    ArrayList<DModel_InterestTags> listData;
    ArrayList<String> listTags;
    String selectedPackageId = "";


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_subscriptions_plans, container, false);
        init();
        bindViews(frg);
        requestSubscriptionPlans();
        AppConfig.getInstance().isSubscriptionScreenOpened = true;
        return frg;
    }

    void init() {
        listData = new ArrayList<>();
        listTags = new ArrayList<>();
    }

    void bindViews(View frg) {
        llAccessCode = frg.findViewById(R.id.frg_subscription_plan_ll_access_code);
        llMonthly = frg.findViewById(R.id.frg_subscription_plan_ll_monthly);
        llYearly = frg.findViewById(R.id.frg_subscription_plan_ll_yearly);
        llFreeTrial = frg.findViewById(R.id.frg_subscription_plan_ll_free_trial);
        llEditAccessccode = frg.findViewById(R.id.frg_subscription_plan_ll_edit_access_code);
        llParentCntnr = frg.findViewById(R.id.frg_subscription_ll_parent_cntnr);

        edtAccessCode = frg.findViewById(R.id.frg_subscription_plan_edt_access_code);

        txvAccessCode = frg.findViewById(R.id.frg_subscription_plan_txv_use_access_code);
        txvMonthly = frg.findViewById(R.id.frg_subscription_plan_txv_monthly);
        txvYearly = frg.findViewById(R.id.frg_subscription_plan_txv_yearly);
        txvUseFreeTrial = frg.findViewById(R.id.frg_subscription_plan_txv_free_trial);
        txvMonthlyPrice = frg.findViewById(R.id.frg_subscription_plan_txv_monthly_amount);
        txvYearlyPrice = frg.findViewById(R.id.frg_subscription_plan_txv_yearly_amount);
        txvTitle = frg.findViewById(R.id.frg_subscription_txv_title);


        btnSubscribe = frg.findViewById(R.id.frg_subscription_btn_subscribe);
//        btnNext = frg.findViewById(R.id.frg_interests_btn_next);
//
        llAccessCode.setOnClickListener(this);
        llMonthly.setOnClickListener(this);
        llYearly.setOnClickListener(this);
        llFreeTrial.setOnClickListener(this);
        btnSubscribe.setOnClickListener(this);

        if (Home_WebHit_GET_getMySubscription.responseObject != null &&
                Home_WebHit_GET_getMySubscription.responseObject.getData() != null) {

            if (Home_WebHit_GET_getMySubscription.responseObject.getData().getStatus().equalsIgnoreCase("activate")) {

                llParentCntnr.setVisibility(View.GONE);
                txvTitle.setText("You are already Subscribed");
            }


        } else {
            if (Home_WebHit_GET_getMySubscription.responseObject != null &&
                    Home_WebHit_GET_getMySubscription.responseObject.getStatusCode() == 404) {
                llParentCntnr.setVisibility(View.VISIBLE);
            }
        }
    }

    void requestFreeTrial() {
        showProgDialog();
        Connect_WebHit_Post_freetrial connectWebHitPostFreetrial = new Connect_WebHit_Post_freetrial();
        connectWebHitPostFreetrial.freetrial(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showFreeTrailResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showFreeTrailResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));

            }
        });
    }

    void showFreeTrailResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            CustomToast.showToastMessage(getActivity(), "Congratulations, You are on free trial now",
                    Toast.LENGTH_LONG);

            if (getActivity() != null)
                ((MainActivity) getActivity()).navToConnectFragment();

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    public void updateAccessCode() {
        btnSubscribe.setText("Subscribe");
        llEditAccessccode.setVisibility(View.VISIBLE);
        llAccessCode.setBackgroundResource(R.drawable.shp_rounded_blue);
        llMonthly.setBackgroundResource(R.drawable.shp_rounded_white_yellow_border);
        llYearly.setBackgroundResource(R.drawable.shp_rounded_white_yellow_border);
        llFreeTrial.setBackgroundResource(R.drawable.shp_rounded_white_yellow_border);

        txvAccessCode.setTextColor(getContext().getResources().getColor(R.color.white));
        txvMonthly.setTextColor(getContext().getResources().getColor(R.color.black));
        txvYearly.setTextColor(getContext().getResources().getColor(R.color.black));
        txvUseFreeTrial.setTextColor(getContext().getResources().getColor(R.color.black));
        txvMonthlyPrice.setTextColor(getContext().getResources().getColor(R.color.black));
        txvYearlyPrice.setTextColor(getContext().getResources().getColor(R.color.black));

    }

    public void updateMonthly() {
        btnSubscribe.setText("Subscribe");
        llEditAccessccode.setVisibility(View.GONE);
        llAccessCode.setBackgroundResource(R.drawable.shp_rounded_white_yellow_border);
        llMonthly.setBackgroundResource(R.drawable.shp_rounded_blue);
        llYearly.setBackgroundResource(R.drawable.shp_rounded_white_yellow_border);
        llFreeTrial.setBackgroundResource(R.drawable.shp_rounded_white_yellow_border);

        txvAccessCode.setTextColor(getContext().getResources().getColor(R.color.black));
        txvMonthly.setTextColor(getContext().getResources().getColor(R.color.white));
        txvYearly.setTextColor(getContext().getResources().getColor(R.color.black));
        txvUseFreeTrial.setTextColor(getContext().getResources().getColor(R.color.black));
        txvMonthlyPrice.setTextColor(getContext().getResources().getColor(R.color.white));
        txvYearlyPrice.setTextColor(getContext().getResources().getColor(R.color.black));

    }

    public void updateYearly() {
        btnSubscribe.setText("Subscribe");
        llEditAccessccode.setVisibility(View.GONE);
        llAccessCode.setBackgroundResource(R.drawable.shp_rounded_white_yellow_border);
        llMonthly.setBackgroundResource(R.drawable.shp_rounded_white_yellow_border);
        llYearly.setBackgroundResource(R.drawable.shp_rounded_blue);
        llFreeTrial.setBackgroundResource(R.drawable.shp_rounded_white_yellow_border);

        txvAccessCode.setTextColor(getContext().getResources().getColor(R.color.black));
        txvMonthly.setTextColor(getContext().getResources().getColor(R.color.black));
        txvYearly.setTextColor(getContext().getResources().getColor(R.color.white));
        txvUseFreeTrial.setTextColor(getContext().getResources().getColor(R.color.black));
        txvMonthlyPrice.setTextColor(getContext().getResources().getColor(R.color.black));
        txvYearlyPrice.setTextColor(getContext().getResources().getColor(R.color.white));

    }

    public void updateFreeTrial() {
        btnSubscribe.setText("Done");
        llEditAccessccode.setVisibility(View.GONE);
        llAccessCode.setBackgroundResource(R.drawable.shp_rounded_white_yellow_border);
        llMonthly.setBackgroundResource(R.drawable.shp_rounded_white_yellow_border);
        llYearly.setBackgroundResource(R.drawable.shp_rounded_white_yellow_border);
        llFreeTrial.setBackgroundResource(R.drawable.shp_rounded_blue);

        txvAccessCode.setTextColor(getContext().getResources().getColor(R.color.black));
        txvMonthly.setTextColor(getContext().getResources().getColor(R.color.black));
        txvYearly.setTextColor(getContext().getResources().getColor(R.color.black));
        txvUseFreeTrial.setTextColor(getContext().getResources().getColor(R.color.white));
        txvMonthlyPrice.setTextColor(getContext().getResources().getColor(R.color.black));
        txvYearlyPrice.setTextColor(getContext().getResources().getColor(R.color.black));

    }

    public void requestSubscriptionPlans() {
        showProgDialog();
        Settings_WebHit_GET_getSubscriptionPlans settings_webHit_get_getSubscriptionPlans = new Settings_WebHit_GET_getSubscriptionPlans();
        settings_webHit_get_getSubscriptionPlans.getHome(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showSubscriptionResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showSubscriptionResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    void showSubscriptionResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            updateData();
        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    public void requestCreateSubscription() {
        showProgDialog();
        Setting_WebHit_Post_createSubscription setting_webHit_post_createSubscription = new Setting_WebHit_Post_createSubscription();
        setting_webHit_post_createSubscription.createSubscription(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showCreateSubscriptionResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showCreateSubscriptionResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, selectedPackageId);
    }

    void showCreateSubscriptionResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            if (Setting_WebHit_Post_createSubscription.responseObject != null &&
                    Setting_WebHit_Post_createSubscription.responseObject.getData() != null) {

                if (Setting_WebHit_Post_createSubscription.responseObject.getData().getLinks() != null &&
                        Setting_WebHit_Post_createSubscription.responseObject.getData().getLinks().size() > 0) {

//                    ((MainActivity)getActivity()).setFirstFragment();
                    String paypalUrl = Setting_WebHit_Post_createSubscription.responseObject.getData().getLinks().get(0).getHref();
                    Bundle bundle = new Bundle();
                    bundle.putString("key_url", paypalUrl);
                    navToWebviewFragment(bundle);
                } else {

                }
            }


        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    void updateData() {
        if (Settings_WebHit_GET_getSubscriptionPlans.responseObject != null &&
                Settings_WebHit_GET_getSubscriptionPlans.responseObject.getData() != null &&
                Settings_WebHit_GET_getSubscriptionPlans.responseObject.getData().size() > 0) {

            txvMonthly.setText(Settings_WebHit_GET_getSubscriptionPlans.responseObject.getData().get(0).getName());
            txvMonthlyPrice.setText("$ " + Settings_WebHit_GET_getSubscriptionPlans.responseObject.getData().get(0).getValue());

            try {
                txvYearly.setText(Settings_WebHit_GET_getSubscriptionPlans.responseObject.getData().get(1).getName());
                txvYearlyPrice.setText("$ " + Settings_WebHit_GET_getSubscriptionPlans.responseObject.getData().get(1).getValue());

            } catch (Exception e) {
                e.printStackTrace();
            }

        }
    }

    public void requestUseAccessCode() {
        showProgDialog();
        Home_WebHit_Post_useAccessCode home_webHit_post_useAccessCode = new Home_WebHit_Post_useAccessCode();
        home_webHit_post_useAccessCode.useAccessCode(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showAccessCodeResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showAccessCodeResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, edtAccessCode.getText().toString());
    }

    void showAccessCodeResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
            if (Home_WebHit_Post_useAccessCode.responseObject != null &&
                    Home_WebHit_Post_useAccessCode.responseObject.getData() != null) {
                CustomToast.showToastMessage(getActivity(), "Congratulations, You are now subscribed",
                        Toast.LENGTH_LONG);
                if (getActivity() != null)
                    ((MainActivity) getActivity()).navToConnectFragment();

            }
        } else {
            CustomToast.showToastMessage(getActivity(), "Invalid Access Code, Please try again", Toast.LENGTH_SHORT);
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
//            if (getActivity()!=null)
//                ((IntroActivity)getActivity()).navToMain();
            CustomToast.showToastMessage(getActivity(), "Login Success", Toast.LENGTH_SHORT);

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }


    private void navToWebviewFragment(Bundle args) {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new WebviewFragment();
        frgSignIn.setArguments(args);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_WebPageFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_WebPageFragment);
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
            case R.id.frg_subscription_plan_ll_access_code:
                updateAccessCode();
                selectedPackageId = "access_code";
                break;
            case R.id.frg_subscription_plan_ll_monthly:
                updateMonthly();
                selectedPackageId = Settings_WebHit_GET_getSubscriptionPlans.responseObject.getData().get(0).getPaypal_plan_id();
                break;
            case R.id.frg_subscription_plan_ll_yearly:
                updateYearly();

                selectedPackageId = Settings_WebHit_GET_getSubscriptionPlans.responseObject.getData().get(1).getPaypal_plan_id();
                break;
            case R.id.frg_subscription_plan_ll_free_trial:
                selectedPackageId = "free_trial";
                updateFreeTrial();

                break;
            case R.id.frg_subscription_btn_subscribe:

                if (selectedPackageId.equalsIgnoreCase("access_code")) {
                    if (edtAccessCode.getText().toString().length() > 0) {
                        requestUseAccessCode();
                    } else {
                        CustomToast.showToastMessage(getActivity(), "Please enter a valid access code",
                                Toast.LENGTH_SHORT);
                    }

                } else if (selectedPackageId.equalsIgnoreCase("free_trial")) {
                    requestFreeTrial();
                } else {
                    requestCreateSubscription();
                }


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

