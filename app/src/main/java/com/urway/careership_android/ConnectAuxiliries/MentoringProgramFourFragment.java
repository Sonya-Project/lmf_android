package com.urway.careership_android.ConnectAuxiliries;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.WebServices.Connect_WebHit_Post_addMenteeForm;
import com.urway.careership_android.ConnectAuxiliries.WebServices.Connect_WebHit_Post_addMentorForm;
import com.urway.careership_android.MainActivity;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.IWebCallback;

import javax.crypto.CipherSpi;

public class MentoringProgramFourFragment extends Fragment {
    EditText edtTypeOne, edtTwo;
    RadioGroup rdbGender, rdbCurrentlyDo;
    Button btnContinue, btnPrevious;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_mentoring_program_four, container, false);
        init();
        bindViews(frg);

        return frg;
    }

    void init(){
    }

    void bindViews(View frg){
        edtTypeOne = frg.findViewById(R.id.frg_mentoring_four_edt_type_one);
        edtTwo = frg.findViewById(R.id.frg_mentoring_four_edt_two);
       btnContinue = frg.findViewById(R.id.frg_mentoring_four_btn_continue);



        btnContinue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
            performContinue();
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


    public void requestAddMentorForm(){
        showProgDialog();
        Connect_WebHit_Post_addMentorForm connect_webHit_post_addMentorForm = new Connect_WebHit_Post_addMentorForm();
        connect_webHit_post_addMentorForm.addMentorForm(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showAddMentorResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showAddMentorResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    public void showAddMentorResults(boolean isSuccess, String strMsg){
        dismissProgDialog();
        if (isSuccess){
            CustomToast.showToastMessage(getActivity(), "You request has been submitted successfully", Toast.LENGTH_LONG);

            ((MainActivity)getActivity()).setFirstFragment();

        }else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    public void requestAddMenteeForm(){
        showProgDialog();
        Connect_WebHit_Post_addMenteeForm connect_webHit_post_addMenteeForm = new Connect_WebHit_Post_addMenteeForm();
        connect_webHit_post_addMenteeForm.addMenteeForm(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showAddMenteeResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showAddMenteeResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    public void showAddMenteeResults(boolean isSuccess, String strMsg){
        dismissProgDialog();
        if (isSuccess){

            CustomToast.showToastMessage(getActivity(), "You request has been submitted successfully", Toast.LENGTH_LONG);

            ((MainActivity)getActivity()).setFirstFragment();

        }else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    void performContinue() {

        if(edtTypeOne.getText().toString().length()>0){

            if(edtTwo.getText().toString().length()>0){
                AppConfig.getInstance().mTempMentorForm.setCurrentlyWork(edtTypeOne.getText().toString());
                AppConfig.getInstance().mTempMentorForm.setProgramm(edtTwo.getText().toString());

                if(AppConfig.getInstance().mTempMentorForm.getType().equalsIgnoreCase("mentor")){
                    requestAddMentorForm();
                }else {
                    requestAddMenteeForm();
                }

            }else {
                CustomToast.showToastMessage(getActivity(), "Please enter required fields",
                        Toast.LENGTH_SHORT);
            }
        }else {
            CustomToast.showToastMessage(getActivity(), "Please enter required fields",
                    Toast.LENGTH_SHORT);
        }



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
