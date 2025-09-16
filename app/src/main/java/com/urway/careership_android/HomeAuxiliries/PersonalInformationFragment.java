package com.urway.careership_android.HomeAuxiliries;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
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

import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.HomeAuxiliries.WebServices.DModel_InterestTags;
import com.urway.careership_android.IntroAuxiliaries.ForgotPasswordFragment;
import com.urway.careership_android.IntroAuxiliaries.SignupFragment;
import com.urway.careership_android.IntroAuxiliaries.WebServices.Intro_WebHit_GET_getListOfValues;
import com.urway.careership_android.MoreAuxiliaries.WebServices.Setting_WebHit_Post_updateProfile;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomSpinnerAdapter;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.IWebCallback;

import java.util.ArrayList;


public class PersonalInformationFragment extends Fragment implements View.OnClickListener {
    TextView txvHeader, txvForgetPassword, txvSignup;
    EditText edtLocation, edtPassword;
    Button btnNext;
    RelativeLayout rlBack;
    RecyclerView rcvInterestTags;
    InterestTagsAdapter adapter;
    ArrayList<DModel_InterestTags> listData;
    ArrayList<String> listTags;

    private DotsIndicator circlePageIndicator;

    ArrayAdapter<String> arrayAdapter;
    Spinner sprExistingPersonalLoan, sprIdentify, sprCurrentlyDo, sprCountry;

    String strEthnicity, strIdentify, strCurrentlyDo, strCountry;
    ArrayList<String> listCountries;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_personal_info, container, false);
        init();
        bindViews(frg);
        requestGetValues();
        return frg;
    }

    void init() {
        listData = new ArrayList<>();
        listTags = new ArrayList<>();
    }

    void bindViews(View frg) {
        txvHeader = frg.findViewById(R.id.frg_phone_number_txv_frg_title);
        sprExistingPersonalLoan = frg.findViewById(R.id.frg_personalloan_spr_existing);
        sprIdentify = frg.findViewById(R.id.frg_personalinfo_spr_identify);
        sprCurrentlyDo = frg.findViewById(R.id.frg_personalinfo_spr_currently_do);
        sprCountry = frg.findViewById(R.id.frg_personalinfo_spr_country);
        edtLocation = frg.findViewById(R.id.frg_personalinfo_edt_country);

        txvHeader.setText("Welcome " + AppConfig.getInstance().mUser.FullName);

        ArrayList<String> listEthnicity = new ArrayList<>();
        listEthnicity.add("White (Eg: German, Irish, English, Italian, Polish, French, etc)");
        listEthnicity.add("Hispanic, Latino or Spanish origin (Eg: Mexican or Mexican American, Puerto Rican, Cuban, Salvadoran, Dominican, Colombian, etc)");
        listEthnicity.add("Black or African (Eg: African American, Jamaican, Haitian, Nigerian, Ethiopian, Somalian, etc)");
        listEthnicity.add("Asian (Eg: Chinese, Filipino, Asian Indian, Pakistani, Vietnamese, Korean, Japanese, etc)");
        listEthnicity.add("Middle Eastern or North African (Eg: Lebanese, Iranian, Egyptian, Syrian, Moroccan, Algerian, etc)");
        listEthnicity.add("Native Hawaiian or Other Pacific Islander (Eg: Native Hawaiian, Samoan, Chamorro, Tongan, Fijian, etc)");
        listEthnicity.add("Mixed or dual heritage");
        listEthnicity.add("Some other race, ethnicity or origin");
        listEthnicity.add("Prefer not to say");
        listEthnicity.add("Other");

        strEthnicity = "White (Eg: German, Irish, English, Italian, Polish, French, etc)";
        CustomSpinnerAdapter adapter = new CustomSpinnerAdapter(getActivity(), listEthnicity);
        sprExistingPersonalLoan.setAdapter(adapter);
        /*arrayAdapter = new ArrayAdapter<String>(
                getActivity(),
                R.layout.spinner_list_item,
                listEthnicity);
                sprExistingPersonalLoan.setAdapter(arrayAdapter);*/

        sprExistingPersonalLoan.setAdapter(adapter);

        sprExistingPersonalLoan.setPrompt("Choose an ethnicity");
        sprExistingPersonalLoan.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                strEthnicity = listEthnicity.get(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        ArrayList<String> listIdentify = new ArrayList<>();
        listIdentify.add("Female");
        listIdentify.add("Male");
        listIdentify.add("Non Binary");
        listIdentify.add("Gender Fluid");
        listIdentify.add("Other");

        strIdentify = "Female";


        ArrayAdapter<String> arrayAdapter1 = new ArrayAdapter<String>(
                getActivity(),
                R.layout.spinner_list_item,
                listIdentify);
        sprIdentify.setAdapter(arrayAdapter1);

        sprIdentify.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                strIdentify = listIdentify.get(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });


        ArrayList<String> listCurrentlyDo = new ArrayList<>();
        listCurrentlyDo.add("Work");
        listCurrentlyDo.add("Study");
        listCurrentlyDo.add("Looking for a Job");
        listCurrentlyDo.add("In between Jobs");
        listCurrentlyDo.add("Run my own business");
        listCurrentlyDo.add("Unemployed");
        listCurrentlyDo.add("Other");

        strCurrentlyDo = "Work";


        ArrayAdapter<String> arrayAdapter2 = new ArrayAdapter<String>(
                getActivity(),
                R.layout.spinner_list_item,
                listCurrentlyDo);
        sprCurrentlyDo.setAdapter(arrayAdapter2);

        sprCurrentlyDo.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                strCurrentlyDo = listCurrentlyDo.get(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        sprCountry.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                strCountry = listCountries.get(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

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

    public void requestGetValues() {
        showProgDialog();
        Intro_WebHit_GET_getListOfValues setting_webHit_post_updateProfile = new Intro_WebHit_GET_getListOfValues();
        setting_webHit_post_updateProfile.getHome(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showGetValuesResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showGetValuesResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    void showGetValuesResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
            if (Intro_WebHit_GET_getListOfValues.responseObject != null &&
                    Intro_WebHit_GET_getListOfValues.responseObject.getData() != null &&
                    Intro_WebHit_GET_getListOfValues.responseObject.getData().size() > 0) {

                ArrayList<String> listEthnicty = new ArrayList<>();
                ArrayList<String> listIdentify = new ArrayList<>();
                ArrayList<String> listCurrentlyDo = new ArrayList<>();
                listCountries = new ArrayList<>();

                for (int i = 0; i < Intro_WebHit_GET_getListOfValues.responseObject.getData().size(); i++) {
                    String type = Intro_WebHit_GET_getListOfValues.responseObject.getData().get(i).getType();
                    if (type.equalsIgnoreCase("country")) {
                        listCountries.add(Intro_WebHit_GET_getListOfValues.responseObject.getData().get(i).getValues());

                    }
                }

                ArrayAdapter<String> arrayAdapter2 = new ArrayAdapter<String>(
                        getActivity(),
                        R.layout.spinner_list_item,
                        listCountries);
                sprCountry.setAdapter(arrayAdapter2);
            }

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    public void requestUpdateProfile() {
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
                                                        }, "", "", null, null,
                "", strIdentify, strEthnicity, strCurrentlyDo, edtLocation.getText().toString(), "", "", null);
    }

    void showUpdateProfileResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
//            CustomToast.showToastMessage(getActivity(), "Profile Updated Successfully", Toast.LENGTH_SHORT);

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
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

