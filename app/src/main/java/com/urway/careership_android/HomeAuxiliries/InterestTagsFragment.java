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
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.flexbox.FlexDirection;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.flexbox.JustifyContent;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.HomeAuxiliries.WebServices.DModel_InterestTags;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_viewInterestTags;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_Post_addInterestTags;
import com.urway.careership_android.IntroAuxiliaries.ForgotPasswordFragment;
import com.urway.careership_android.IntroAuxiliaries.SignupFragment;
import com.urway.careership_android.IntroAuxiliaries.WebServices.Intro_WebHit_Post_SignIn;
import com.urway.careership_android.MainActivity;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IWebCallback;

import java.util.ArrayList;


public class InterestTagsFragment extends Fragment implements View.OnClickListener {
    TextView txvHeader, txvForgetPassword, txvSignup;
    EditText edtEmail, edtPassword;
    Button btnNext;
    RelativeLayout rlBack;
    RecyclerView rcvInterestTags;
    InterestTagsAdapter adapter;
    ArrayList<DModel_InterestTags> listData;
    ArrayList<String> listTags;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_user_interests, container, false);
        init();
        bindViews(frg);
        requestViewInterestTags();
        return frg;
    }

    void init() {
        listData = new ArrayList<>();
        listTags = new ArrayList<>();
    }

    void bindViews(View frg) {
        rcvInterestTags = frg.findViewById(R.id.frg_interests_rcv_tags);
        btnNext = frg.findViewById(R.id.frg_interests_btn_next);

        btnNext.setOnClickListener(this);
    }

    public void requestViewInterestTags() {
        showProgDialog();
        Home_WebHit_GET_viewInterestTags home_webHit_get_viewInterestTags = new Home_WebHit_GET_viewInterestTags();
        home_webHit_get_viewInterestTags.viewInterestTags(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showViewInterestTagsResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showViewInterestTagsResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    public void showViewInterestTagsResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            updateData();

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    void updateData() {
        if (Home_WebHit_GET_viewInterestTags.responseObject != null &&
                Home_WebHit_GET_viewInterestTags.responseObject.getData() != null &&
                Home_WebHit_GET_viewInterestTags.responseObject.getData().getInterestTags() != null &&
                Home_WebHit_GET_viewInterestTags.responseObject.getData().getInterestTags().size() > 0) {

            for (int i = 0; i < Home_WebHit_GET_viewInterestTags.responseObject.getData().getInterestTags().size(); i++) {
                String id = Home_WebHit_GET_viewInterestTags.responseObject.getData().getInterestTags().get(i).getId() + "";
                String name = Home_WebHit_GET_viewInterestTags.responseObject.getData().getInterestTags().get(i).getName() + "";
                String image = Home_WebHit_GET_viewInterestTags.responseObject.getData().getInterestTags().get(i).getImage() + "";

                DModel_InterestTags dModel_interestTags = new DModel_InterestTags();
                dModel_interestTags.setId(id);
                dModel_interestTags.setName(name);
                dModel_interestTags.setImage(image);
                dModel_interestTags.setSelected(false);
                listData.add(dModel_interestTags);
            }
            if (adapter == null) {

                adapter = new InterestTagsAdapter(new IAdapterCallback() {
                    @Override
                    public void onAdapterEventFired(int eventId, int position) {
                        switch (eventId) {
                            case IAdapterCallback.EVENT_A:
                                if (listData.get(position).isSelected()) {
                                    listData.get(position).setSelected(false);

                                    for (int i = 0; i < listTags.size(); i++) {
                                        if (listTags.get(i).equalsIgnoreCase(listData.get(position).getId())) {
                                            listTags.remove(i);
                                            break;
                                        }
                                    }
                                } else {
                                    listData.get(position).setSelected(true);
                                    listTags.add(listData.get(position).getId());
                                }
                                Log.d("LOG_C", "onAdapterEventFired: " + listTags.toString());
                                adapter.notifyDataSetChanged();
                                break;
                            default:
                                break;
                        }

                    }
                }, getActivity(), listData);

                FlexboxLayoutManager layoutManager = new FlexboxLayoutManager(getActivity());
                layoutManager.setFlexDirection(FlexDirection.ROW);
                layoutManager.setJustifyContent(JustifyContent.FLEX_START);
                rcvInterestTags.setLayoutManager(layoutManager);

                rcvInterestTags.setAdapter(adapter);
            } else
                adapter.notifyDataSetChanged();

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

    void requestAddTags() {
        showProgDialog();
        Home_WebHit_Post_addInterestTags home_webHit_post_addInterestTags = new Home_WebHit_Post_addInterestTags();
        home_webHit_post_addInterestTags.addTags(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showAddTagsResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showAddTagsResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, getActivity(),listTags);
    }

    void showAddTagsResults(boolean isSuccess, String strMSg) {
        dismissProgDialog();
        if (isSuccess) {
            CustomToast.showToastMessage(getActivity(), "Interest Tags Added", Toast.LENGTH_SHORT);
            AppConfig.getInstance().mUser.interestTags ="added";
            AppConfig.getInstance().saveUserProfile();

        } else {
            CustomToast.showToastMessage(getActivity(), strMSg, Toast.LENGTH_SHORT);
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

    public boolean callAddTags(){

        boolean flag = false;

        if (listTags.size()> 0) {
            flag = true;
            requestAddTags();

        } else {
            flag = false;
            CustomToast.showToastMessage(getActivity(), "Please select any interest tags",
                    Toast.LENGTH_LONG);
        }
        return flag;
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.frg_signup_number_rl_back_cntnr:
                if (getActivity() != null)
                    getActivity().getSupportFragmentManager().popBackStack();
                break;
            case R.id.frg_interests_btn_next:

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

