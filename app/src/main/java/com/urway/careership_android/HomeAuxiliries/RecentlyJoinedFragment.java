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
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.urway.careership_android.ActivitesAuxiliries.AttendeesAdapter;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.DModel_MentorForm;
import com.urway.careership_android.ConnectAuxiliries.MentoringProgramOneFragment;
import com.urway.careership_android.HomeAuxiliries.WebServices.DModel_RecentlyJoined;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_homeApi;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_Post_viewAllCategories;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_Post_viewAllRecentlyJoined;
import com.urway.careership_android.LiveFeeds.ConnectionsAdapter;
import com.urway.careership_android.LiveFeeds.DModel_Connections;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.ExpandableHeightGridView;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IWebCallback;

import java.util.ArrayList;

public class RecentlyJoinedFragment extends Fragment {
    ExpandableHeightGridView lsvSuggestions;
    EditText edtSearch;
    ImageView imvFilter;
    ArrayList<DModel_Connections> listData;
    ConnectionsAdapter adapter;

    TextView txvHeader;
    RelativeLayout rlBack;
    RelativeLayout rlBookmark;
    String search ="";
//    Button btnNext;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_recently_joined, container, false);
        init();
        bindHeader(frg);
        bindViews(frg);
        requestCategories();

        return frg;
    }
    void bindHeader(View frg) {
        txvHeader = frg.findViewById(R.id.header_txv_header_text);
        rlBack = frg.findViewById(R.id.header_rl_back);
        rlBookmark = frg.findViewById(R.id.header_rl_right_button);
//        imvBookmark = frg.findViewById(R.id.header_imv_bookmark);

        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().getSupportFragmentManager().popBackStack();
            }
        });
    }


    void initToolbar(View frg) {
        RelativeLayout rlBack = frg.findViewById(R.id.toolbar_back);
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getActivity().getSupportFragmentManager().popBackStack();
            }
        });
    }

    void init() {
        listData = new ArrayList<>();
    }

    void bindViews(View frg) {
        lsvSuggestions = frg.findViewById(R.id.frg_home_grv_categories);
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


    void requestCategories() {
            showProgDialog();
        Home_WebHit_Post_viewAllRecentlyJoined home_webHit_post_viewAllRecentlyJoined = new Home_WebHit_Post_viewAllRecentlyJoined();
        home_webHit_post_viewAllRecentlyJoined.getRecentlyJoind(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showMentorsResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showMentorsResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, search);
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
        if (Home_WebHit_Post_viewAllRecentlyJoined.responseObject != null &&
                Home_WebHit_Post_viewAllRecentlyJoined.responseObject.getData() != null &&
                Home_WebHit_Post_viewAllRecentlyJoined.responseObject.getData().getUsers() != null &&
                Home_WebHit_Post_viewAllRecentlyJoined.responseObject.getData().getUsers().size() > 0) {

            listData = new ArrayList<>();
            for (int i = 0; i < Home_WebHit_Post_viewAllRecentlyJoined.responseObject.getData().getUsers().size(); i++) {

                String id = Home_WebHit_Post_viewAllRecentlyJoined.responseObject.getData().getUsers().get(i).getId() + "";
                String name = Home_WebHit_Post_viewAllRecentlyJoined.responseObject.getData().getUsers().get(i).getFull_name() + "";
                String image = Home_WebHit_Post_viewAllRecentlyJoined.responseObject.getData().getUsers().get(i).getImage() + "";
                String currentlyDo = Home_WebHit_Post_viewAllRecentlyJoined.responseObject.getData().getUsers().get(i).getCurrently_do();


                DModel_Connections dModelConnections = new DModel_Connections();
                dModelConnections.setId(id);
                dModelConnections.setName(name);
                dModelConnections.setImage(image);
                dModelConnections.setDescription(currentlyDo);
                listData.add(dModelConnections);
            }

            Log.d("LOG_C", "updateData: "+listData.size()+"");

                adapter = new ConnectionsAdapter(new IAdapterCallback() {
                    @Override
                    public void onAdapterEventFired(int eventId, int position) {

                    }
                }, getActivity(), listData, true);
                lsvSuggestions.setAdapter(adapter);
                lsvSuggestions.setExpanded(true);

        }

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


}
