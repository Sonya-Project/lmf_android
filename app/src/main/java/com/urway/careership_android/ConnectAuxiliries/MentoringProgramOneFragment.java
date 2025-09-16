package com.urway.careership_android.ConnectAuxiliries;

import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.chivorn.smartmaterialspinner.SmartMaterialSpinner;
import com.jaredrummler.materialspinner.MaterialSpinner;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomSpinnerAdapter;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.IBadgeUpdateListener;

import java.util.ArrayList;
import java.util.List;

public class MentoringProgramOneFragment extends Fragment {
    EditText edtFullName, edtEmail;
    RadioGroup rdbEthnicity;
    RadioGroup rdbSelectType;
    Button btnContinue;
    View frg;
    String ethnicity = "White (Eg: German, Irish, English, Italian, Polish,"+" French, etc)";
    String selectionType = "mentee";

    private Spinner spProvince;
    private SmartMaterialSpinner<String> spEmptyItem;
    private List<String> provinceList;

    IBadgeUpdateListener iBadgeUpdateListener;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        frg = inflater.inflate(R.layout.fragment_mentoring_program_about, container, false);
        init();
        bindViews(frg);

        return frg;
    }

    void init() {
        iBadgeUpdateListener = (IBadgeUpdateListener) getActivity();
        iBadgeUpdateListener.setBottomTabVisiblity(View.GONE);
    }

    void bindViews(View frg) {
        edtFullName = frg.findViewById(R.id.frg_mentoring_one_edt_name);
        edtEmail = frg.findViewById(R.id.frg_mentoring_one_edt_email);
        rdbEthnicity = frg.findViewById(R.id.frg_mentoring_one_edt_rdb_ethnicity);
        rdbSelectType = frg.findViewById(R.id.frg_mentoring_one_edt_rdb_select_type);
        btnContinue = frg.findViewById(R.id.frg_mentoring_one_btn_continue);

        spProvince = frg.findViewById(R.id.frg_personalloan_spr_existing);
        provinceList = new ArrayList<>();

        provinceList.add("White (Eg: German, Irish, English, Italian, Polish, French, etc)");
        provinceList.add("Hispanic, Latino or Spanish origin (Eg: Mexican or Mexican American, Puerto Rican, Cuban, Salvadoran, Dominican, Colombian, etc)");
        provinceList.add("Black or African (Eg: African American, Jamaican, Haitian, Nigerian, Ethiopian, Somalian, etc)");
        provinceList.add("Asian (Eg: Chinese, Filipino, Asian Indian, Pakistani, Vietnamese, Korean, Japanese, etc)");
        provinceList.add("Middle Eastern or North African (Eg: Lebanese, Iranian, Egyptian, Syrian, Moroccan, Algerian, etc)");
        provinceList.add("Native Hawaiian or Other Pacific Islander (Eg: Native Hawaiian, Samoan, Chamorro, Tongan, Fijian, etc)");
        provinceList.add("Mixed or dual heritage");
        provinceList.add("Some other race, ethnicity or origin");
        provinceList.add("Prefer not to say");
        provinceList.add("Other");

        CustomSpinnerAdapter adapter = new CustomSpinnerAdapter(getActivity(), provinceList);
        spProvince.setAdapter(adapter);

        spProvince.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                ethnicity = provinceList.get(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        edtFullName.setEnabled(false);
        edtEmail.setEnabled(false);

        edtFullName.setText(AppConfig.getInstance().mUser.FullName);
        edtEmail.setText(AppConfig.getInstance().mUser.Email);

        btnContinue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                performContinue();
            }
        });

        rdbEthnicity.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {

            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                int id = group.getCheckedRadioButtonId();
                RadioButton rb = (RadioButton) frg.findViewById(id);

                ethnicity = rb.getText().toString();


            }
        });

        rdbSelectType.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {

            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                int id = group.getCheckedRadioButtonId();
                RadioButton rb = (RadioButton) frg.findViewById(id);

                String selection = rb.getText().toString();

                if(selection.equalsIgnoreCase("Become a mentee")){
                    selectionType = "mentee";
                }else {
                    selectionType = "mentor";
                }


            }
        });

    }


    void performContinue() {
        AppConfig.getInstance().mTempMentorForm.setType(selectionType);

        if (edtFullName.getText().toString().length() > 0) {
            if (edtEmail.getText().toString().length() > 0 &&
                    edtEmail.getText().toString().matches(AppConstt.EMAIL_PATTERN)) {

                AppConfig.getInstance().mTempMentorForm.setName(edtFullName.getText().toString());
                AppConfig.getInstance().mTempMentorForm.setEmail(edtEmail.getText().toString());
                AppConfig.getInstance().mTempMentorForm.setEthnicity(ethnicity);

                Log.d("LOG_C", "ethnicity: "+AppConfig.getInstance().mTempMentorForm.ethnicity);
                navToMentorTwoFragment();

            } else {
                CustomToast.showToastMessage(getActivity(), "Please enter valid email",
                        Toast.LENGTH_SHORT);
            }
        } else {
            CustomToast.showToastMessage(getActivity(), "Please enter full name",
                    Toast.LENGTH_SHORT);
        }

    }

    private void navToMentorTwoFragment() {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new MentoringProgramTwoFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_MentorSignupTwoFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_MentorSignupTwoFragment);
        ft.hide(this);
        ft.commit();
    }



}
