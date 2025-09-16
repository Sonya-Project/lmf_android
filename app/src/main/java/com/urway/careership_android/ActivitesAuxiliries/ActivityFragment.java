package com.urway.careership_android.ActivitesAuxiliries;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.urway.careership_android.ActivitesAuxiliries.WebServices.Activities_WebHit_GET_viewMyActivities;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.DModel_MentorForm;
import com.urway.careership_android.ConnectAuxiliries.MentorProfileFragment;
import com.urway.careership_android.ConnectAuxiliries.MentoringProgramOneFragment;
import com.urway.careership_android.HomeAuxiliries.DModel_Events;
import com.urway.careership_android.HomeAuxiliries.EventsRecyAdapter;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IWebCallback;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class ActivityFragment extends Fragment implements View.OnClickListener {
    RecyclerView rcvCourses, rcvEvents;
    ActivityCoursesRecyAdapter activityCoursesRecyAdapter;
    EventsRecyAdapter eventsRecyAdapter;
    ArrayList<DModel_ActivityCourses> listCourses;
    ArrayList<DModel_Events> listEvents;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_activities, container, false);
        init();
        bindViews(frg);
        requestActivities();


        return frg;
    }

    void init() {
        listCourses = new ArrayList<>();
        listEvents = new ArrayList<>();

    }

    void bindViews(View frg) {
        rcvCourses = frg.findViewById(R.id.frg_activities_rcv_my_course);
        rcvEvents = frg.findViewById(R.id.frg_activities_rcv_my_events);

    }

    void requestActivities(){
        showProgDialog();
        Activities_WebHit_GET_viewMyActivities activities_webHit_get_viewMyActivities = new Activities_WebHit_GET_viewMyActivities();
        activities_webHit_get_viewMyActivities.getMentors(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showActivitiesResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showActivitiesResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    void showActivitiesResults(boolean isSuccess, String strMsg){
        dismissProgDialog();
        if (isSuccess){

            updateData();

        }else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    void updateData(){
        if(Activities_WebHit_GET_viewMyActivities.responseObject!=null &&
        Activities_WebHit_GET_viewMyActivities.responseObject.getData()!=null){

            for (int i=0; i<Activities_WebHit_GET_viewMyActivities.responseObject.getData().getCourses().size(); i++){
                String id = Activities_WebHit_GET_viewMyActivities.responseObject.getData().getCourses().get(i).getId()+"";
                String name = Activities_WebHit_GET_viewMyActivities.responseObject.getData().getCourses().get(i).getCourse().getName()+"";
                String desc = Activities_WebHit_GET_viewMyActivities.responseObject.getData().getCourses().get(i).getCourse().getCategories().get(0).getName()+"";
                String image = Activities_WebHit_GET_viewMyActivities.responseObject.getData().getCourses().get(i).getCourse().getImage()+"";

                int watchedVideos = Activities_WebHit_GET_viewMyActivities.responseObject.getData().getCourses().get(i).getCourse_progress().getTotal_pass_video();
                int totalVideos = Activities_WebHit_GET_viewMyActivities.responseObject.getData().getCourses().get(i).getCourse_progress().getTotal_videos();

                int percentage =( watchedVideos/totalVideos) * 100;

                String progress = percentage+"";

                listCourses.add(new DModel_ActivityCourses(id, image,name, desc, progress, percentage));

            }

            activityCoursesRecyAdapter = new ActivityCoursesRecyAdapter(new IAdapterCallback() {
                @Override
                public void onAdapterEventFired(int eventId, int position) {

                }
            }, getActivity(), listCourses);
            rcvCourses.setAdapter(activityCoursesRecyAdapter);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false);
            rcvCourses.setLayoutManager(linearLayoutManager);


            for (int i=0; i<Activities_WebHit_GET_viewMyActivities.responseObject.getData().getMyEvents().size(); i++){
                String id = Activities_WebHit_GET_viewMyActivities.responseObject.getData().getMyEvents().get(i).getEvent_id()+"";
                String name = Activities_WebHit_GET_viewMyActivities.responseObject.getData().getMyEvents().get(i).getEvent().getName()+"";
                String desc = Activities_WebHit_GET_viewMyActivities.responseObject.getData().getMyEvents().get(i).getEvent().getDescription()+"";
                String image = Activities_WebHit_GET_viewMyActivities.responseObject.getData().getMyEvents().get(i).getEvent().getImage()+"";
                String date = formatDate(Activities_WebHit_GET_viewMyActivities.responseObject.getData().getMyEvents().get(i).getUpdated_at())+"";
                String time = formatTime(Activities_WebHit_GET_viewMyActivities.responseObject.getData().getMyEvents().get(i).getUpdated_at())+"";
                listEvents.add(new DModel_Events(id, name, desc, image, date, time, ""));
            }

            eventsRecyAdapter = new EventsRecyAdapter(new IAdapterCallback() {
                @Override
                public void onAdapterEventFired(int eventId, int position) {
                    switch (eventId){
                        case IAdapterCallback.EVENT_A:
                            Bundle bundle = new Bundle();
                            bundle.putString("key_event_id", listEvents.get(position).getId());
                            navToEventDetailsFragment(bundle);
                            break;
                    }
                }
            }, getActivity(), listEvents);
            rcvEvents.setAdapter(eventsRecyAdapter);
            LinearLayoutManager linearLayoutManager1 = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
            rcvEvents.setLayoutManager(linearLayoutManager1);

        }
    }

    public String formatDate(String datetime){
        try {
            SimpleDateFormat spf=new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
            Date newDate= null;
            try {
                newDate = spf.parse(datetime);
            } catch (ParseException e) {
                e.printStackTrace();
            }
            spf= new SimpleDateFormat("dd/MM/yyyy");
            String date = spf.format(newDate);
            return  date;
        }catch (Exception e){
            return  "-";
        }
    }

    public String formatTime(String datetime){
        try {
            SimpleDateFormat spf=new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
            Date newDate= null;
            try {
                newDate = spf.parse(datetime);
            } catch (ParseException e) {
                e.printStackTrace();
            }
            spf= new SimpleDateFormat("hh:mm aaa");
            String date = spf.format(newDate);
            return  date;
        }catch (Exception e){
            return "-";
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

    private void navToEventDetailsFragment(Bundle args) {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new EventDetailsFragment();
        frgSignIn.setArguments(args);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_EventDetailFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_EventDetailFragment);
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
        switch (view.getId()){


        }
    }
}
