package com.urway.careership_android.HomeAuxiliries;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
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

import com.urway.careership_android.AppConfig;
import com.urway.careership_android.HomeAuxiliries.WebServices.Quiz_WebHit_GET_viewQuiz;
import com.urway.careership_android.IntroAuxiliaries.ForgotPasswordFragment;
import com.urway.careership_android.IntroAuxiliaries.SignupFragment;
import com.urway.careership_android.MainActivity;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IBadgeUpdateListener;
import com.urway.careership_android.Utils.IWebCallback;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;


public class StartQuizFragment extends Fragment implements View.OnClickListener {
    TextView txvQuestionCount, txvTitle;
    Button btnNext;
    RecyclerView rcvOptions;

    QuizOptionsRecyAdapter optionsRecyAdapter;
    ArrayList<DModel_QuizOptions> listData;

    IBadgeUpdateListener iBadgeUpdateListener;
    String quizId="";
    Bundle bundle;
    int totalCount, currIndex, correctCount;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_quiz, container, false);
        init();
        initToolbar(frg);
        bindViews(frg);
        updateData();
        return frg;
    }

    void init() {
        listData= new ArrayList<>();
        bundle = this.getArguments();
//        quizId = bundle.getString("key_video_detail_id", "");
        currIndex =0;
        totalCount =0;
        correctCount = 0;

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
        txvTitle = frg.findViewById(R.id.frg_quiz_txv_question_title);
        txvQuestionCount = frg.findViewById(R.id.frg_quiz_txv_curr_question);
        btnNext = frg.findViewById(R.id.frg_view_quiz_btn_next);
        rcvOptions = frg.findViewById(R.id.frg_quiz_rcv_quiz_options);

        btnNext.setOnClickListener(this);


    }



    void updateData(){
        if(Quiz_WebHit_GET_viewQuiz.responseObject!=null &&
        Quiz_WebHit_GET_viewQuiz.responseObject.getData()!=null &&
        Quiz_WebHit_GET_viewQuiz.responseObject.getData().getQuiz()!=null &&
        Quiz_WebHit_GET_viewQuiz.responseObject.getData().getQuiz().size()>0){


            txvTitle.setText(Quiz_WebHit_GET_viewQuiz.responseObject.getData().getQuiz().get(currIndex).getQuestion());
            totalCount = Quiz_WebHit_GET_viewQuiz.responseObject.getData().getQuiz().size();
            String count = String.valueOf(currIndex +1);
            txvQuestionCount.setText("Question "+count+"/"+totalCount+"");

            for (int i=0; i<Quiz_WebHit_GET_viewQuiz.responseObject.getData().getQuiz().get(currIndex).getQuiz_mcqs().size(); i++){
                String id = Quiz_WebHit_GET_viewQuiz.responseObject.getData().getQuiz().get(currIndex).getQuiz_mcqs().get(i).getId()+"";
                String title = Quiz_WebHit_GET_viewQuiz.responseObject.getData().getQuiz().get(currIndex).getQuiz_mcqs().get(i).getChoices()+"";
                String correct = Quiz_WebHit_GET_viewQuiz.responseObject.getData().getQuiz().get(currIndex).getQuiz_mcqs().get(i).getIs_correct()+"";

                DModel_QuizOptions dModel_quizOptions = new DModel_QuizOptions();
                dModel_quizOptions.setId(id);
                dModel_quizOptions.setName(title);
                dModel_quizOptions.setIsCorrect(correct);
                if(i ==0){
                    dModel_quizOptions.setSelected(true);
                }else {
                    dModel_quizOptions.setSelected(false);
                }
                listData.add(dModel_quizOptions);

            }

            if(listData.size()>0){
                if(optionsRecyAdapter == null){
                    optionsRecyAdapter = new QuizOptionsRecyAdapter(new IAdapterCallback() {
                        @Override
                        public void onAdapterEventFired(int eventId, int position) {
                            switch (eventId){
                                case IAdapterCallback.EVENT_A:
                                    updateOptions(position);
                                    break;
                            }
                        }
                    }, getActivity(), listData);
                    rcvOptions.setAdapter(optionsRecyAdapter);
                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
                    rcvOptions.setLayoutManager(linearLayoutManager);
                }else {
                    optionsRecyAdapter.notifyDataSetChanged();
                }
            }
        }
    }

    void updateOptions(int position){
        for (int i=0; i< listData.size(); i++){
            if(i == position){
                listData.get(i).setSelected(true);
            }else {
                listData.get(i).setSelected(false);
            }
        }
        optionsRecyAdapter.notifyDataSetChanged();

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


    private void navToSignUpFragment() {
        ((MainActivity)getActivity()).clearMyBackStack();
        Bundle bundle = new Bundle();
        bundle.putString("key_video_detail_id", Quiz_WebHit_GET_viewQuiz.responseObject.getData().getQuiz().get(0).getVideo_detail_id()+"");
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new ViewQuizFragment();
        frgSignIn.setArguments(bundle);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_ViewQuizFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_ViewQuizFragment);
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

    public void showResultDialog() {
        try{
        Dialog dlgCurrencyConverter;


        dlgCurrencyConverter = new Dialog(getActivity());
        dlgCurrencyConverter.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dlgCurrencyConverter.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        dlgCurrencyConverter.setContentView(R.layout.dlg_missing_documents);
        dlgCurrencyConverter.setCancelable(true);
        dlgCurrencyConverter.show();

        TextView txvLabel = dlgCurrencyConverter.findViewById(R.id.dlg_quiz_result_txv_label);
        TextView txvGrade = dlgCurrencyConverter.findViewById(R.id.dlg_quiz_result_txv_grade);
        Button btnRetry = dlgCurrencyConverter.findViewById(R.id.dlg_quiz_result_btn_retry);
        Button btnHome = dlgCurrencyConverter.findViewById(R.id.dlg_quiz_result_btn_home);

        double passingMarks = Double.valueOf(Quiz_WebHit_GET_viewQuiz.responseObject.getData().getQuiz().get(0).getPassing_marks());
        double totalMarks = Double.valueOf(Quiz_WebHit_GET_viewQuiz.responseObject.getData().getQuiz().get(0).getTotal_marks());

        double perc = passingMarks/totalMarks;
        double total = perc*100;
        int finalRequirePassing = (int) total;

        double result = correctCount/totalCount;
        double result1 = result * 100;

        int resultFinal = (int) result1;

        if(resultFinal < finalRequirePassing){
            txvLabel.setText("Sorry, You have failed in Quiz!");
            txvGrade.setText(": "+resultFinal+"%");
        }else {
            txvLabel.setText("Congratulations, You have Passed!");
            txvGrade.setText(": "+resultFinal+"%");
        }



        btnRetry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               if(dlgCurrencyConverter!=null)
                   dlgCurrencyConverter.dismiss();
                ((MainActivity)getActivity()).setFirstFragment();
            }
        });

        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(dlgCurrencyConverter!=null)
                    dlgCurrencyConverter.dismiss();
                ((MainActivity)getActivity()).setFirstFragment();

            }
        });
        }catch (Exception e)
        {
            e.printStackTrace();
        }
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.frg_view_quiz_btn_next:
                int total = totalCount -1;
                currIndex = currIndex +1;
                Log.d("LOG_C", "total: "+total);
                Log.d("LOG_C", "curr: "+currIndex);
                if(currIndex < total|| currIndex == total){

                    if(listData.get(currIndex).getIsCorrect().equalsIgnoreCase("yes")){
                        correctCount = correctCount +1;
                    }

                    optionsRecyAdapter = null;
                    if(listData.size()>0){
                        listData.clear();
                    }
                    updateData();
                }else {
                    showResultDialog();
                }
               break;

        }
    }
}

