package com.urway.careership_android.HomeAuxiliries;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.urway.careership_android.ActivitesAuxiliries.EventDetailsFragment;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.DModel_MentorForm;
import com.urway.careership_android.ConnectAuxiliries.MentorProfileFragment;
import com.urway.careership_android.ConnectAuxiliries.MentoringProgramOneFragment;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_homeApi;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_viewAllEvents;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IWebCallback;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class EventsFragment extends Fragment implements View.OnClickListener {
    RecyclerView rcvEvents;
    ArrayList<DModel_Events> listData;
    EventsRecyAdapter eventsRecyAdapter;

    RelativeLayout rlBack;





    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.frg_all_events, container, false);
        init();
        bindViews(frg);
        initToolbar(frg);
        requestEvents();

        return frg;
    }

    void init() {
listData = new ArrayList<>();
    }

    void initToolbar(View frg) {
        RelativeLayout rlBack = frg.findViewById(R.id.header_rl_back);
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getActivity().getSupportFragmentManager().popBackStack();
            }
        });
    }

    void bindViews(View frg) {
        rcvEvents = frg.findViewById(R.id.frg_events_rcv_events);
    }

    void requestEvents(){
        showProgDialog();
        Home_WebHit_GET_viewAllEvents home_webHit_get_viewAllEvents = new Home_WebHit_GET_viewAllEvents();
        home_webHit_get_viewAllEvents.getAllEvents(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showEventsResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
            showEventsResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    void showEventsResults(boolean isSuccess, String strMsg){
        dismissProgDialog();
        if(isSuccess){

            updateData();

        }else{
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    void updateData(){
        if(Home_WebHit_GET_viewAllEvents.responseObject!=null &&
        Home_WebHit_GET_viewAllEvents.responseObject.getData()!=null &&
        Home_WebHit_GET_viewAllEvents.responseObject.getData().getEvents()!=null &&
        Home_WebHit_GET_viewAllEvents.responseObject.getData().getEvents().size()>0){

            for (int i=0; i< Home_WebHit_GET_viewAllEvents.responseObject.getData().getEvents().size(); i++){

                String id = Home_WebHit_GET_viewAllEvents.responseObject.getData().getEvents().get(i).getId() + "";
                String name = Home_WebHit_GET_viewAllEvents.responseObject.getData().getEvents().get(i).getName() + "";
                String description = Home_WebHit_GET_viewAllEvents.responseObject.getData().getEvents().get(i).getDescription() + "";
                String image = Home_WebHit_GET_viewAllEvents.responseObject.getData().getEvents().get(i).getImage() + "";
                String date = formatDate(Home_WebHit_GET_viewAllEvents.responseObject.getData().getEvents().get(i).getStart_date());
                String time = formatTime( Home_WebHit_GET_viewAllEvents.responseObject.getData().getEvents().get(i).getStart_date()) + "";
//                    String count = Home_WebHit_GET_homeApi.responseObject.getData().getUpcomingEvents().get(i).get() + "";

                listData.add(new DModel_Events(id, name, description, image, date, time, "0"));
            }

            if (eventsRecyAdapter == null) {
                eventsRecyAdapter = new EventsRecyAdapter(new IAdapterCallback() {
                    @Override
                    public void onAdapterEventFired(int eventId, int position) {
                        switch (eventId) {
                            case IAdapterCallback.EVENT_A:
                                Bundle bundle = new Bundle();
                                bundle.putString("key_event_id", listData.get(position).getId());
                                navToEventDetailsFragment(bundle);
                                break;
                        }

                    }
                }, getActivity(), listData);
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
                rcvEvents.setLayoutManager(linearLayoutManager);

                rcvEvents.setAdapter(eventsRecyAdapter);
            }
        }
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

            default:
                break;

        }
    }
}
