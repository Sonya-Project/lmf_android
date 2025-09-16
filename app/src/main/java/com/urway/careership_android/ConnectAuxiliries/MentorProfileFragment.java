package com.urway.careership_android.ConnectAuxiliries;

import android.app.Dialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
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

import com.bumptech.glide.Glide;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.WebServices.Connect_WebHit_Post_connectToMonetor;
import com.urway.careership_android.ConnectAuxiliries.WebServices.Connect_WebHit_Post_updateMenteeRequest;
import com.urway.careership_android.ConnectAuxiliries.WebServices.Connect_WebHit_Post_viewMenteeRequests;
import com.urway.careership_android.ConnectAuxiliries.WebServices.Connect_WebHit_Post_viewSuggestedMentors;
import com.urway.careership_android.HomeAuxiliries.CourseRecyAdapter;
import com.urway.careership_android.HomeAuxiliries.DModel_Courses;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_defaults;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_homeApi;
import com.urway.careership_android.MainActivity;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CircleImageView;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.ExpandableHeightGridView;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IWebCallback;

import java.util.ArrayList;
import java.util.List;

public class MentorProfileFragment extends Fragment {
    CircleImageView imvUser;
    LinearLayout llBottombtns, llBtmLables;
    TextView txvName, txvDescription, txvUniversity, txvRole, txvDate, txvMonths,
            txvAbout, txvGuide, txvTerms, txvHeader, txvCourse;
    Button btnAccept, btnReject, btnConnect, btnFollow;
    ArrayList<DModelSuggestions> listData;
    String selectedIndex = "";
    int index = -1;
    String type = "";
//    Button btnNext;

    ArrayList<DModel_Courses> listCourses;
    RecyclerView rcvCourses, rcvEvents, rcvRecentlyJoined, rcvTestimonials;
    CourseRecyAdapter coursesAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_mentor_profile, container, false);
        init();
        initToolbar(frg);
        bindViews(frg);


        return frg;
    }

    void init() {
        listData = new ArrayList<>();

        Bundle bundle = this.getArguments();

        if (bundle != null) {
            selectedIndex = bundle.getString("key_selection_index", "");
            type = bundle.getString("key_type", "");
            index = Integer.parseInt(selectedIndex);
        }
    }

    void initToolbar(View frg){
        RelativeLayout relativeLayout = frg.findViewById(R.id.toolbar_back);
        relativeLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(getActivity()!=null)
                getActivity().getSupportFragmentManager().popBackStack();
            }
        });
    }

    void bindViews(View frg) {

        imvUser = frg.findViewById(R.id.frg_mentor_profile_imv_image);
        txvName = frg.findViewById(R.id.frg_mentor_profile_txv_name);
        txvDescription = frg.findViewById(R.id.frg_mentor_profile_txv_desc);
        txvUniversity = frg.findViewById(R.id.frg_mentor_profile_txv_university);
        txvRole = frg.findViewById(R.id.frg_mentor_profile_txv_role);
        txvDate = frg.findViewById(R.id.frg_mentor_profile_txv_date);
        txvMonths = frg.findViewById(R.id.frg_mentor_profile_txv_time);
        txvAbout = frg.findViewById(R.id.frg_mentore_profile_txv_about);
        txvGuide = frg.findViewById(R.id.frg_mentore_profile_txv_mentoring_guide);
        txvTerms = frg.findViewById(R.id.frg_mentore_profile_txv_terms);
        txvCourse = frg.findViewById(R.id.frg_mentoe_profile_txv_course);
        txvHeader = frg.findViewById(R.id.frg_mentoe_profile_txv_header);
        rcvCourses = frg.findViewById(R.id.frg_mentor_profle_rcv_courses);

        llBottombtns = frg.findViewById(R.id.frg_mentoe_profile_ll_btm_btns);
        llBtmLables = frg.findViewById(R.id.frg_mentoe_profile_ll_btm_labels);

        btnReject = frg.findViewById(R.id.frg_mentoe_profile_btn_reject);
        btnAccept = frg.findViewById(R.id.frg_mentoe_profile_btn_accept);
        btnConnect = frg.findViewById(R.id.frg_mentoe_profile_btn_connect);
        btnFollow = frg.findViewById(R.id.frg_mentor_profile_btn_follow);


        btnFollow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(type.equalsIgnoreCase("mentor")){
                    String url = Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(index).getMentee_request_form().getLinked_url();
                    naviagateLinkedInAoo(url);
                }
                else if(type.equalsIgnoreCase("mentee")){
                    String url = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(index).getLinked_url();
                    naviagateLinkedInAoo(url);
                }
            }
        });
        btnReject.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                if (Connect_WebHit_Post_viewMenteeRequests.responseObject != null) {
                    String id = Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(index).getId() + "";

                    requestUpdateMenteeStatus("reject", id);
                }
            }
        });

        btnAccept.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (Connect_WebHit_Post_viewMenteeRequests.responseObject != null) {
                    String id = Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(index).getId() + "";

                    requestUpdateMenteeStatus("approve", id);
                }
            }
        });

        btnConnect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (Connect_WebHit_Post_viewSuggestedMentors.responseObject != null) {
                    String id = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(index).getId() + "";

                    requestConnectToMentor(id);
                }
            }
        });

        if (Home_WebHit_GET_defaults.responseObject.getData().getUser().getRole().equalsIgnoreCase("mentor")) {
            if (!Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(index).getStatus().equalsIgnoreCase("approve")) {
                llBottombtns.setVisibility(View.VISIBLE);
            } else {
                llBottombtns.setVisibility(View.GONE);
            }


        } else {
            if (Home_WebHit_GET_defaults.responseObject.getData().getUser().getMentorRequestStatus() !=null &&
            Home_WebHit_GET_defaults.responseObject.getData().getUser().getMentorRequestStatus().length()>0) {
                btnConnect.setVisibility(View.GONE);

            } else {
                btnConnect.setVisibility(View.VISIBLE);
            }

        }

        updateProfileData();
    }

    void updateProfileData() {

        if (type.equalsIgnoreCase("mentor")) {

            txvHeader.setText("Mentee Profile");

            txvName.setText(Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(index).getMentee_request_form().getFull_name());
            txvDescription.setText(Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(index).getMentee_request_form().getIndustry());
            txvUniversity.setText(Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(index).getMentee_request_form().getProgramme());
            txvRole.setText(Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(index).getMentee_request_form().getCountry());
            txvDate.setText(Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(index).getMentee_request_form().getIndustry());
            txvMonths.setText(Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(index).getMentee_request_form().getCurrently_do());
            txvAbout.setText(Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(index).getMentee_request_form().getEthnicity());

            txvCourse.setText("Support: "+Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(index).getMentee_request_form().getSupport());

            llBtmLables.setVisibility(View.GONE);

            if(Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(index).getMentee_request_form().getUser()!=null &&
                    Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(index).getMentee_request_form().getUser().getImage()!=null &&
                    Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(index).getMentee_request_form().getUser().getImage().length()>0){
           /*     Picasso.get()
                        .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(index).getMentee_request_form().getUser().getImage()))
                        .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(index).getMentee_request_form().getUser().getImage()))
                        .into(imvUser);*/
                Glide.with(getActivity()).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(index).getMentee_request_form().getUser().getImage()))
                        .placeholder(R.drawable.image_placeholder).into(imvUser);
            }

        } else {

            txvHeader.setText("Mentor Profile");

            txvName.setText(Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(index).getFull_name());
            txvDescription.setText(Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(index).getSupport());
            txvUniversity.setText(Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(index).getUniversity());
            txvRole.setText(Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(index).getProgramme());
            txvDate.setText(Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(index).getLast_date());
            txvMonths.setText(Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(index).getDuration());
            txvAbout.setText(Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(index).getEthnicity());
            txvGuide.setText(Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(index).getMentoring_guide());
            txvTerms.setText(Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(index).getTerms_condition());

            if(Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(index).getImage()!=null &&
                    Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(index).getImage().length()>0){
             /*   Picasso.get()
                        .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(index).getImage()))
                        .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(index).getImage()))
                        .into(imvUser);*/
                Glide.with(getActivity()).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(index).getImage()))
                        .placeholder(R.drawable.image_placeholder).into(imvUser);
            }

            listCourses = new ArrayList<>();
            if (Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData() != null &&
                    Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData()!=null) {

                for (int i = 0; i < Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().size(); i++) {

                    String id = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getId() + "";
                    String name = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getVideos().get(0).getCourse().getName() + "";
                    String description = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getVideos().get(0).getCourse().getCategories().get(0).getName() + "";
                    String image = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getVideos().get(0).getCourse().getImage() + "";

                    listCourses.add(new DModel_Courses(id, name, description, image, null));
                }

                if (coursesAdapter == null) {
                    coursesAdapter = new CourseRecyAdapter(new IAdapterCallback() {
                        @Override
                        public void onAdapterEventFired(int eventId, int position) {
                            switch (eventId){
                                case IAdapterCallback.EVENT_A:
//                                    Bundle bundle = new Bundle();
//                                    bundle.putString("key_course_id", listCourses.get(position).getId());
//                                    bundle.putString("key_course_name", listCourses.get(position).getName());
//                                    navToCourseDetailFragment(bundle);
                                    break;
                            }

                        }
                    }, getActivity(), listCourses);
                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false);
                    rcvCourses.setLayoutManager(linearLayoutManager);

                    rcvCourses.setAdapter(coursesAdapter);

                } else {
                    coursesAdapter.notifyDataSetChanged();
                }
            }else {

            }
        }
    }

    void naviagateLinkedInAoo(String url){
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        final PackageManager packageManager = getContext().getPackageManager();
        final List<ResolveInfo> list = packageManager.queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY);
        if (list.isEmpty()) {
            intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        }
        startActivity(intent);
    }

    void requestConnectToMentor(String id) {
        showProgDialog();
        Connect_WebHit_Post_connectToMonetor connect_webHit_post_connectToMonetor = new Connect_WebHit_Post_connectToMonetor();
        connect_webHit_post_connectToMonetor.connectToMentor(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showConnectMentorResults(isSuccess, strMsg);

            }

            @Override
            public void onWebException(Exception ex) {
                showConnectMentorResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, id,"");
    }

    void showConnectMentorResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            CustomToast.showToastMessage(getActivity(), "Your request to connect with mentor has been sent successfully",
                    Toast.LENGTH_LONG);

            ((MainActivity) getContext()).setFirstFragment();

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    void requestUpdateMenteeStatus(String status, String id) {
        showProgDialog();
        Connect_WebHit_Post_updateMenteeRequest connect_webHit_post_updateMenteeRequest = new Connect_WebHit_Post_updateMenteeRequest();
        connect_webHit_post_updateMenteeRequest.updateMenteeRequestStatus(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showUpdateMenteeStatusResults(isSuccess, strMsg);

            }

            @Override
            public void onWebException(Exception ex) {
                showUpdateMenteeStatusResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, status, id);
    }

    void showUpdateMenteeStatusResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            CustomToast.showToastMessage(getActivity(), "Request Accepted",
                    Toast.LENGTH_SHORT);

            ((MainActivity) getContext()).setFirstFragment();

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
