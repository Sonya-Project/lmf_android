package com.urway.careership_android.MoreAuxiliaries;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.DModel_MentorForm;
import com.urway.careership_android.ConnectAuxiliries.MentorProfileFragment;
import com.urway.careership_android.ConnectAuxiliries.MentoringProgramOneFragment;
import com.urway.careership_android.MoreAuxiliaries.WebServices.Setting_WebHit_Post_constactUs;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.IWebCallback;

public class ContactUsFragment extends Fragment implements View.OnClickListener {

    EditText edtEmail, edtDescription;
    Button btnSubmit;
    RelativeLayout rlContactUs;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.frg_contact_us, container, false);
        init();
        bindViews(frg);


        return frg;
    }

    void init() {

    }

    void bindViews(View frg) {
        edtEmail = frg.findViewById(R.id.frg_contactus_edt_email);
        edtDescription = frg.findViewById(R.id.frg_contactus_edt_desc);
        btnSubmit = frg.findViewById(R.id.frg_contactus_btn_submit);
        rlContactUs = frg.findViewById(R.id.frg_contactus_rl_back);

        edtEmail.setText(AppConfig.getInstance().mUser.Email);

        rlContactUs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().getSupportFragmentManager().popBackStack();
            }
        });

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (edtDescription.getText().toString().length() > 0) {

                    requestContactUs(edtEmail.getText().toString(), edtDescription.getText().toString());

                } else {
                    CustomToast.showToastMessage(getActivity(), "Please enter description",
                            Toast.LENGTH_SHORT);
                }

            }
        });

    }

    void requestContactUs(String email, String desc) {
        showProgDialog();
        Setting_WebHit_Post_constactUs setting_webHit_post_constactUs = new Setting_WebHit_Post_constactUs();
        setting_webHit_post_constactUs.contactUs(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showContactUsResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showContactUsResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, email, desc);
    }

    void showContactUsResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
            CustomToast.showToastMessage(getActivity(), "Message send successfully", Toast.LENGTH_SHORT);
            getActivity().getSupportFragmentManager().popBackStack();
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


    public void showMentorDialog() {
        Dialog dlgMentor;


        dlgMentor = new Dialog(getActivity());
        dlgMentor.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dlgMentor.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        dlgMentor.setContentView(R.layout.dlg_mentor);
        dlgMentor.setCancelable(true);
        dlgMentor.show();


        Button btnMentor = dlgMentor.findViewById(R.id.dlg_mentor_btn_mentor);
        Button btnMentee = dlgMentor.findViewById(R.id.dlg_mentor_btn_mentee);


        btnMentor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (dlgMentor != null)
                    dlgMentor.dismiss();
                AppConfig.getInstance().mTempMentorForm = new DModel_MentorForm();
                AppConfig.getInstance().mTempMentorForm.setType("mentor");
                navToMentorSingupFragmenet();
            }
        });

        btnMentee.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (dlgMentor != null)
                    dlgMentor.dismiss();
                AppConfig.getInstance().mTempMentorForm = new DModel_MentorForm();
                AppConfig.getInstance().mTempMentorForm.setType("mentee");
                navToMentorSingupFragmenet();

            }
        });

    }


    private void navToMentorSingupFragmenet() {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new MentoringProgramOneFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_MentorSignupOneFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_MentorSignupOneFragment);
        ft.hide(this);
        ft.commit();
    }


    private void navToMentorProfileFragment(Bundle args) {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new MentorProfileFragment();
        frgSignIn.setArguments(args);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_MentorProfileFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_MentorProfileFragment);
        ft.hide(this);
        ft.commit();
    }


    @Override
    public void onClick(View view) {
        switch (view.getId()) {

            default:
                break;

        }
    }
}
