package com.urway.careership_android.ActivitesAuxiliries;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.appbroker.roundedimageview.RoundedImageView;
import com.bumptech.glide.Glide;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.ActivitesAuxiliries.WebServices.Activities_WebHit_GET_viewMyActivities;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.DModel_MentorForm;
import com.urway.careership_android.ConnectAuxiliries.MentorProfileFragment;
import com.urway.careership_android.ConnectAuxiliries.MentoringProgramOneFragment;
import com.urway.careership_android.HomeAuxiliries.WebServices.DModel_RecentlyJoined;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_eventDetail;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_Post_addRsvp;
import com.urway.careership_android.LiveFeeds.ConnectionsAdapter;
import com.urway.careership_android.LiveFeeds.DModel_Connections;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.ExpandableHeightGridView;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IWebCallback;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class EventDetailsFragment extends Fragment implements View.OnClickListener {

    RoundedImageView imvImage;
    TextView txvCategoryName, txvDescription, txvLocation, txvTime, txvDetails, txvAttendees,tvLinktoJoin;
    ExpandableHeightGridView gridView;
    Button btnJoin;
    ArrayList<DModel_Connections> listData;
    ConnectionsAdapter adapter;

    int index = 0;
    String navigation = "";
    String eventId = "";


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_event_details, container, false);
        init();
        bindViews(frg);
        initToolbar(frg);

//        if(navigation.equalsIgnoreCase("my_events")){
//            updateMyEventsData();
//        }else {
//
//        }

        requestEventDetail(eventId);


        return frg;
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

    void init() {
        listData = new ArrayList<>();
        Bundle bundle = this.getArguments();
        if (bundle != null) {
            eventId = bundle.getString("key_event_id", "");
        }

    }

    void bindViews(View frg) {
        imvImage = frg.findViewById(R.id.frg_event_detail_imv_image);
        txvCategoryName = frg.findViewById(R.id.frg_event_detail_txv_design);
        txvLocation = frg.findViewById(R.id.frg_event_detail_txv_location);
        txvTime = frg.findViewById(R.id.frg_event_detail_txv_timedate);
        txvDetails = frg.findViewById(R.id.frg_event_detail_txv_details);
        txvAttendees = frg.findViewById(R.id.frg_event_detail_txv_attendees);
        tvLinktoJoin = frg.findViewById(R.id.frg_event_linktojoin_txv);
        gridView = frg.findViewById(R.id.frg_event_detail_grv_attendees);
        btnJoin = frg.findViewById(R.id.frg_event_detail_btn_join);
        txvDescription = frg.findViewById(R.id.frg_event_detail_txv_desc);

        btnJoin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (Home_WebHit_GET_eventDetail.responseObject != null &&
                        Home_WebHit_GET_eventDetail.responseObject.getData() != null &&
                        Home_WebHit_GET_eventDetail.responseObject.getData().getEvents() != null &&
                        Home_WebHit_GET_eventDetail.responseObject.getData().getEvents().size() > 0) {

                    String eventId = Home_WebHit_GET_eventDetail.responseObject.getData().getEvents().get(0).getId() + "";
                    String userId = AppConfig.getInstance().mUser.User_Id + "";
                    requestAddRsvp(eventId, userId);
                }
            }
        });
    }

    void requestAddRsvp(String eventId, String userId) {
        showProgDialog();
        Home_WebHit_Post_addRsvp home_webHit_post_addRsvp = new Home_WebHit_Post_addRsvp();
        home_webHit_post_addRsvp.addRsvp(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showAddRsvpResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showAddRsvpResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, eventId, userId);
    }

    void showAddRsvpResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
            requestEventDetail(eventId);
            CustomToast.showToastMessage(getActivity(), "Event Joined Successfully", Toast.LENGTH_SHORT);

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    void requestEventDetail(String id) {
        showProgDialog();
        Home_WebHit_GET_eventDetail home_webHit_get_eventDetail = new Home_WebHit_GET_eventDetail();
        home_webHit_get_eventDetail.getAllEvents(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showEventDetailsResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showEventDetailsResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, id);
    }

    void showEventDetailsResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            updateMyEventsData();

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    void updateMyEventsData() {
        if (Home_WebHit_GET_eventDetail.responseObject != null &&
                Home_WebHit_GET_eventDetail.responseObject.getData() != null &&
                Home_WebHit_GET_eventDetail.responseObject.getData().getEvents() != null &&
                Home_WebHit_GET_eventDetail.responseObject.getData().getEvents().size() > 0) {

            String image = Home_WebHit_GET_eventDetail.responseObject.getData().getEvents().get(index).getImage();

            imvImage.setRadius(14);
            if (image != null &&
                    image.length() > 0) {
               /* Picasso.get()
                        .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + image))
                        .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage() + image))
                        .into(imvImage);*/
                Glide.with(getActivity()).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + image))
                        .placeholder(R.drawable.ic_user_placholder).into(imvImage);
            }

            txvCategoryName.setText(Home_WebHit_GET_eventDetail.responseObject.getData().getEvents().get(index).getName());
            txvDescription.setText(Home_WebHit_GET_eventDetail.responseObject.getData().getEvents().get(index).getDescription());
            txvLocation.setText(Home_WebHit_GET_eventDetail.responseObject.getData().getEvents().get(index).getTag_category());
            txvDetails.setText(Home_WebHit_GET_eventDetail.responseObject.getData().getEvents().get(index).getDescription());
            txvTime.setText(formatDate(Home_WebHit_GET_eventDetail.responseObject.getData().getEvents().get(index).getUpdated_at()));
            txvAttendees.setText("Attendees (" + Home_WebHit_GET_eventDetail.responseObject.getData().getEvents().get(index).getUser_rsvp().size() + ")");

            if (Home_WebHit_GET_eventDetail.responseObject.getData().getEvents().get(index).getMeeting_link()==null||Home_WebHit_GET_eventDetail.responseObject.getData().getEvents().get(index).getMeeting_link().equalsIgnoreCase("")) {
                tvLinktoJoin.setVisibility(View.GONE);
            } else {
                tvLinktoJoin.setVisibility(View.VISIBLE);
            }
            if (Home_WebHit_GET_eventDetail.responseObject.getData().getEvents().get(index).getMyRSVP().equalsIgnoreCase("yes")) {
                btnJoin.setVisibility(View.GONE);
            } else {
                btnJoin.setVisibility(View.VISIBLE);
            }

            if (Home_WebHit_GET_eventDetail.responseObject.getData().getEvents().get(index).getUser_rsvp() != null &&
                    Home_WebHit_GET_eventDetail.responseObject.getData().getEvents().get(index).getUser_rsvp().size() > 0) {

                for (int i = 0; i < Home_WebHit_GET_eventDetail.responseObject.getData().getEvents().get(index).getUser_rsvp().size(); i++) {
                    String id = Home_WebHit_GET_eventDetail.responseObject.getData().getEvents().get(index).getUser_rsvp().get(i).getUser().getId()+ "";
                    String name = Home_WebHit_GET_eventDetail.responseObject.getData().getEvents().get(index).getUser_rsvp().get(i) .getUser().getFull_name()+ "";
                    String _image = Home_WebHit_GET_eventDetail.responseObject.getData().getEvents().get(index).getUser_rsvp().get(i).getUser().getImage() + "";
                    String currentlyDo = "--";


                    DModel_Connections dModelConnections = new DModel_Connections();
                    dModelConnections.setId(id);
                    dModelConnections.setName(name);
                    dModelConnections.setImage(_image);
                    dModelConnections.setDescription(currentlyDo);
                    listData.add(dModelConnections);
                }

                adapter = new ConnectionsAdapter(new IAdapterCallback() {
                    @Override
                    public void onAdapterEventFired(int eventId, int position) {

                    }
                }, getActivity(), listData, true);
                gridView.setAdapter(adapter);
                gridView.setExpanded(true);
            }
        }
    }

    public String formatDate(String datetime) {
        try {
            SimpleDateFormat spf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
            Date newDate = null;
            try {
                newDate = spf.parse(datetime);
            } catch (ParseException e) {
                e.printStackTrace();
            }
            spf = new SimpleDateFormat("dd MMM yyyy hh:mm aaa");
            String date = spf.format(newDate);
            return date;
        } catch (Exception e) {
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
        switch (view.getId()) {

            default:
                break;

        }
    }
}
