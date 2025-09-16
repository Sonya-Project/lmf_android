package com.urway.careership_android.ConnectAuxiliries;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.urway.careership_android.AppConfig;
import com.urway.careership_android.IntroAuxiliaries.WebServices.Intro_WebHit_GET_getListOfValues;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomSpinnerAdapter;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.IWebCallback;

import java.util.ArrayList;

public class MentoringProgramTwoFragment extends Fragment {
    EditText edtOther, edtUrl;
    RadioGroup rdbGender, rdbCurrentlyDo;
    Button btnContinue, btnPrevious;
    View frg;
    String identity = "Female";
    String country = "Female";
    String currentlyDo = "Work";
    String strCountry;
    ArrayList<String> listCountries;
    Spinner sprCountry;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        frg = inflater.inflate(R.layout.fragment_mentoring_program_identity, container, false);
        init();
        bindViews(frg);
        requestGetValues();

        return frg;
    }

    void init() {
    }

    void bindViews(View frg) {
        edtOther = frg.findViewById(R.id.frg_mentoring_identity_edt_other);
        edtUrl = frg.findViewById(R.id.frg_mentoring_identity_edt_url);
        sprCountry = frg.findViewById(R.id.frg_personalinfo_spr_country);
        rdbGender = frg.findViewById(R.id.frg_mentoring_identity_rdb_grp_gender);
        rdbCurrentlyDo = frg.findViewById(R.id.frg_mentoring_identity_rdb_grp_currently_do);

        btnPrevious = frg.findViewById(R.id.frg_mentoring_identity_btn_previos);
        btnContinue = frg.findViewById(R.id.frg_mentoring_identity_btn_next);


        Spinner spProvince = frg.findViewById(R.id.frg_mentorship_spr_currently_do);
        Spinner sprIdentity = frg.findViewById(R.id.frg_mentorship_spr_identify);
        ArrayList<String> provinceList = new ArrayList<>();
        ArrayList<String> identityList = new ArrayList<>();


        provinceList.add("Work");
        provinceList.add("Study");
        provinceList.add("Looking for a job");
        provinceList.add("In between jobs");
        provinceList.add("Run my own business");
        provinceList.add("Unemployed");
        provinceList.add("Other");


        identityList.add("Female");
        identityList.add("Male");
        identityList.add("Non binary");
        identityList.add("Gender Fluid");
        identityList.add("Other");

        CustomSpinnerAdapter adapter = new CustomSpinnerAdapter(getActivity(), provinceList);
        spProvince.setAdapter(adapter);

        spProvince.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                currentlyDo = provinceList.get(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        CustomSpinnerAdapter adapter2 = new CustomSpinnerAdapter(getActivity(), identityList);
        sprIdentity.setAdapter(adapter2);


        sprIdentity.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                identity = identityList.get(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        btnPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getActivity().getSupportFragmentManager().popBackStack();
            }
        });

        btnContinue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                performContinue();

            }
        });

        rdbGender.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {

            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                int id = group.getCheckedRadioButtonId();
                RadioButton rb = (RadioButton) frg.findViewById(id);

                identity = rb.getText().toString();


            }
        });

        rdbCurrentlyDo.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {

            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                int id = group.getCheckedRadioButtonId();
                RadioButton rb = (RadioButton) frg.findViewById(id);

                currentlyDo = rb.getText().toString();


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

    void performContinue() {
        if (strCountry.length() > 0) {
            if (edtUrl.getText().toString().length() > 0) {

                AppConfig.getInstance().mTempMentorForm.setLinkedinUrl(edtUrl.getText().toString());
                AppConfig.getInstance().mTempMentorForm.setCoountry(strCountry);
                AppConfig.getInstance().mTempMentorForm.setIdentity(identity);
                AppConfig.getInstance().mTempMentorForm.setCurrentlyDo(currentlyDo);

                navToMentorThreeFragment();
            } else
                CustomToast.showToastMessage(getActivity(), "Please enter Linkedin Url",
                        Toast.LENGTH_SHORT);
        } else
            CustomToast.showToastMessage(getActivity(), "Please enter your country",
                    Toast.LENGTH_SHORT);


    }

    private void navToMentorThreeFragment() {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new MentoringProgramThreeFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_MentorSignupTwoFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_MentorSignupThreeFragment);
        ft.hide(this);
        ft.commit();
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
}
