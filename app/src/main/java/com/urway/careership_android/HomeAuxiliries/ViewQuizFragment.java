package com.urway.careership_android.HomeAuxiliries;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.HomeAuxiliries.WebServices.Quiz_WebHit_GET_viewQuiz;
import com.urway.careership_android.IntroAuxiliaries.ForgotPasswordFragment;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.IBadgeUpdateListener;
import com.urway.careership_android.Utils.IWebCallback;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;


public class ViewQuizFragment extends Fragment implements View.OnClickListener {
    TextView txvName, txvGrade;
    Button btnStartQuiz;

    IBadgeUpdateListener iBadgeUpdateListener;
    String quizId="";
    Bundle bundle;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_view_quiz, container, false);
        init();
        initToolbar(frg);
        bindViews(frg);
        requestViewQuiz(quizId);
        return frg;
    }

    void init() {
        bundle = this.getArguments();
        quizId = bundle.getString("key_video_detail_id", "");

        iBadgeUpdateListener = (IBadgeUpdateListener) getActivity();
        iBadgeUpdateListener.setBottomTabVisiblity(View.GONE);

    }

    void initToolbar(View frg){
        RelativeLayout rlBack = frg.findViewById(R.id.toolbar_back);
        TextView txvTitle = frg.findViewById(R.id.toolbar_title);
        txvTitle.setText("Practice Quiz");

        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getActivity().getSupportFragmentManager().popBackStack();
            }
        });
    }
    void bindViews(View frg) {
        txvName = frg.findViewById(R.id.frg_view_quiz_title);
        txvGrade = frg.findViewById(R.id.frg_view_quiz_txv_grade_percentage);
        btnStartQuiz = frg.findViewById(R.id.frg_view_quiz_btn_next);

        txvName.setText("");

        btnStartQuiz.setOnClickListener(this);


    }

    public void requestViewQuiz(String id){
        showProgDialog();
        Quiz_WebHit_GET_viewQuiz quiz_webHit_get_viewQuiz = new Quiz_WebHit_GET_viewQuiz();
        quiz_webHit_get_viewQuiz.getHome(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showQuizResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
        showQuizResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, id);
    }

    void showQuizResults(boolean isSuccess, String strMsg){
        dismissProgDialog();
        if (isSuccess){

            updateData();

        }else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_LONG);
        }
    }

    void updateData(){
        if(Quiz_WebHit_GET_viewQuiz.responseObject!=null &&
        Quiz_WebHit_GET_viewQuiz.responseObject.getData()!=null &&
        Quiz_WebHit_GET_viewQuiz.responseObject.getData().getQuiz()!=null &&
        Quiz_WebHit_GET_viewQuiz.responseObject.getData().getQuiz().size()>0){


            txvName.setText(Quiz_WebHit_GET_viewQuiz.responseObject.getData().getQuiz().get(0).getTitle());


            double passingMarks = Double.valueOf(Quiz_WebHit_GET_viewQuiz.responseObject.getData().getQuiz().get(0).getPassing_marks());
            double totalMarks = Double.valueOf(Quiz_WebHit_GET_viewQuiz.responseObject.getData().getQuiz().get(0).getTotal_marks());

            double perc = passingMarks/totalMarks;
            double total = perc*100;
            int finalValue = (int) total;

            txvGrade.setText(finalValue+"% or Higher");
        }
    }



    public String formatDate(String datetime) {
        SimpleDateFormat spf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
        Date newDate = null;
        try {
            newDate = spf.parse(datetime);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        spf = new SimpleDateFormat("dd/MM/yyyy");
        String date = spf.format(newDate);
        return date;

    }

    public String formatTime(String datetime) {
        SimpleDateFormat spf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
        Date newDate = null;
        try {
            newDate = spf.parse(datetime);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        spf = new SimpleDateFormat("hh:mm aaa");
        String date = spf.format(newDate);
        return date;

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


    private void navToStartQuizFragment() {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new StartQuizFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_StartQuizFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_StartQuizFragment);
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
            case R.id.frg_view_quiz_btn_next:
                navToStartQuizFragment();
                break;

        }
    }
}

