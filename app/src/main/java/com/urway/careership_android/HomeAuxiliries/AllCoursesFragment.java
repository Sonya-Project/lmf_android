package com.urway.careership_android.HomeAuxiliries;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.MentoringProgramOneFragment;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_Post_viewAllInterestBaseCourseList;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.ExpandableHeightGridView;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IWebCallback;

import java.util.ArrayList;

public class AllCoursesFragment extends Fragment {
    ExpandableHeightGridView lsvSuggestions;
    RelativeLayout rlBack;
    EditText edtSearch;
    ImageView imvFilter;
    ArrayList<DModel_Courses> listData;
    AllCoursesAdapter coursesAdapter;

    String search ="";
//    Button btnNext;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_courses, container, false);
        init();
        bindViews(frg);
        initToolbar(frg);
        requestAllCourses();

        return frg;
    }

    void init() {
        listData = new ArrayList<>();

        Bundle bundle = this.getArguments();
        if(bundle!=null){
            search = bundle.getString("key_search","");
        }
    }

    void initToolbar(View frg) {
//        RelativeLayout rlBack = frg.findViewById(R.id.toolbar_back);
//        rlBack.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                getActivity().getSupportFragmentManager().popBackStack();
//            }
//        });
    }

    void bindViews(View frg) {
        lsvSuggestions = frg.findViewById(R.id.frg_home_grv_categories);
        rlBack = frg.findViewById(R.id.header_rl_back);
        edtSearch = frg.findViewById(R.id.frg_connect_edt_search);
        imvFilter = frg.findViewById(R.id.frg_connect_imv_filte);

        if(search.length()>0){
            edtSearch.setText(search);
        }

        imvFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                search = edtSearch.getText().toString();
                requestAllCourses();
            }
        });

        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getActivity().getSupportFragmentManager().popBackStack();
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


    void requestAllCourses() {
        showProgDialog();
        Home_WebHit_Post_viewAllInterestBaseCourseList home_webHit_post_viewAllInterestBaseCourseList = new Home_WebHit_Post_viewAllInterestBaseCourseList();
        home_webHit_post_viewAllInterestBaseCourseList.getCourses(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showMentorsResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showMentorsResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        },search);
    }

    void showMentorsResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
            updateData();
        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    void updateData() {
        if (Home_WebHit_Post_viewAllInterestBaseCourseList.responseObject != null &&
                Home_WebHit_Post_viewAllInterestBaseCourseList.responseObject.getData() != null &&
                Home_WebHit_Post_viewAllInterestBaseCourseList.responseObject.getData().getInterestBaseCourseList() != null &&
                Home_WebHit_Post_viewAllInterestBaseCourseList.responseObject.getData().getInterestBaseCourseList().size() > 0) {

            listData = new ArrayList<>();

            for (int i = 0; i < Home_WebHit_Post_viewAllInterestBaseCourseList.responseObject.getData().getInterestBaseCourseList().size(); i++) {

                String id = Home_WebHit_Post_viewAllInterestBaseCourseList.responseObject.getData().getInterestBaseCourseList().get(i).getCourse_id() + "";
                String name = Home_WebHit_Post_viewAllInterestBaseCourseList.responseObject.getData().getInterestBaseCourseList().get(i).getCategory_name() + "";
                String description = Home_WebHit_Post_viewAllInterestBaseCourseList.responseObject.getData().getInterestBaseCourseList().get(i).getCourse_name() + "";
                String image = Home_WebHit_Post_viewAllInterestBaseCourseList.responseObject.getData().getInterestBaseCourseList().get(i).getCourse_image() + "";

                listData.add(new DModel_Courses(id, name, description, image,null));
            }


                coursesAdapter = new AllCoursesAdapter(new IAdapterCallback() {
                    @Override
                    public void onAdapterEventFired(int eventId, int position) {
                        switch (eventId){
                            case IAdapterCallback.EVENT_A:
                                Bundle bundle = new Bundle();
                                bundle.putString("key_course_id", listData.get(position).getId());
                                bundle.putString("key_course_name", listData.get(position).getName());
                                navToCourseDetailFragment(bundle);
                                break;
                        }

                    }
                }, getActivity(), listData);

                lsvSuggestions.setAdapter(coursesAdapter);
                lsvSuggestions.setExpanded(true);
        }


    }

    private void navToCourseDetailFragment(Bundle args) {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new CourseDetailFragment();
        frgSignIn.setArguments(args);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_CourseDetailFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_ForgotPasswordFragment);
        ft.hide(this);
        ft.commit();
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


}
