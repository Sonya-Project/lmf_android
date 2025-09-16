package com.urway.careership_android.ConnectAuxiliries;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.urway.careership_android.AppConfig;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomSpinnerAdapter;

import java.util.ArrayList;

public class MentoringProgramThreeFragment extends Fragment {

    RadioGroup rdbGender, rdbCurrentlyDo;
    Button btnContinue, btnPrevious;
    String experties = "Marketing";
    String support = "Public Speaking";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_mentoring_program_three, container, false);
        init();
        bindViews(frg);

        return frg;
    }

    void init(){
    }

    void bindViews(View frg){

        rdbGender = frg.findViewById(R.id.frg_mentoring_three_rdb_grp_experties);
        rdbCurrentlyDo = frg.findViewById(R.id.frg_mentoring_three_rdb_grp_support);

        btnPrevious = frg.findViewById(R.id.frg_mentoring_three_btn_previos);
        btnContinue = frg.findViewById(R.id.frg_mentoring_three_btn_next);



        Spinner spProvince = frg.findViewById(R.id.frg_mentorship_spr_experties);
        Spinner sprIdentity = frg.findViewById(R.id.frg_mentorship_spr_support);
        ArrayList<String> provinceList= new ArrayList<>();
        ArrayList<String>  identityList = new ArrayList<>();


        provinceList.add("Marketing");
        provinceList.add("Technology");
        provinceList.add("Digital");
        provinceList.add("Entrepreneurship/Business");
        provinceList.add("Creative");
        provinceList.add("Media/Arts");
        provinceList.add("Politics");
        provinceList.add("Bankin/Finance");
        provinceList.add("Law");
        provinceList.add("Education");
        provinceList.add("Social Charity/Enterprise");
        provinceList.add("Academia");
        provinceList.add("Wellness/Health");
        provinceList.add("Coaching");
        provinceList.add("Consultancy");
        provinceList.add("Fashion/Lifestyle/Beauty");
        provinceList.add("Data");
        provinceList.add("Accounting");
        provinceList.add("Other");


        identityList.add("Public Speaking");
        identityList.add("Overall Confidence");
        identityList.add("Entering in workplace");
        identityList.add("Interview Skills and CV Best Practice");
        identityList.add("Navigating the workplace");
        identityList.add("Applying for your next role");
        identityList.add("Changing industry");
        identityList.add("Industry knowledge");
        identityList.add("Starting a business");
        identityList.add("Other");

        CustomSpinnerAdapter adapter = new CustomSpinnerAdapter(getActivity(), provinceList);
        spProvince.setAdapter(adapter);

        spProvince.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                experties = provinceList.get(position);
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
                support = identityList.get(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });


        rdbGender.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {

            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                int id = group.getCheckedRadioButtonId();
                RadioButton rb = (RadioButton) frg.findViewById(id);

                experties = rb.getText().toString();


            }
        });

        rdbCurrentlyDo.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {

            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                int id = group.getCheckedRadioButtonId();
                RadioButton rb = (RadioButton) frg.findViewById(id);

                support = rb.getText().toString();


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

    }

    void performContinue() {

        AppConfig.getInstance().mTempMentorForm.setExperience(experties);
        AppConfig.getInstance().mTempMentorForm.setSupport(support);

        navToMentorFourFragment();


    }

    private void navToMentorFourFragment() {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new MentoringProgramFourFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_MentorSignupTwoFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_MentorSignupFourFragment);
        ft.hide(this);
        ft.commit();
    }




}
