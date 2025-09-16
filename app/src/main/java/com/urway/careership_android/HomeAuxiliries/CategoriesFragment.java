package com.urway.careership_android.HomeAuxiliries;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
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
import com.urway.careership_android.ConnectAuxiliries.DModelSuggestions;
import com.urway.careership_android.ConnectAuxiliries.DModel_MentorForm;
import com.urway.careership_android.ConnectAuxiliries.MentoringProgramOneFragment;
import com.urway.careership_android.ConnectAuxiliries.SuggestionsAdapter;
import com.urway.careership_android.ConnectAuxiliries.WebServices.Connect_WebHit_Post_viewSuggestedMentors;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_defaults;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_homeApi;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_Post_viewAllCategories;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.ExpandableHeightGridView;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IWebCallback;

import java.util.ArrayList;

public class CategoriesFragment extends Fragment {
    ExpandableHeightGridView lsvSuggestions;
    EditText edtSearch;
    ImageView imvFilter;
    ArrayList<DModel_Categories> listData;
    CategoriesAdapter categoriesAdapter;
//    Button btnNext;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_categories, container, false);
        init();
        initToolbar(frg);
        bindViews(frg);
        requestCategories();

        return frg;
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
        edtSearch = frg.findViewById(R.id.frg_connect_edt_search);
        imvFilter = frg.findViewById(R.id.frg_connect_imv_filte);

    }


    void requestCategories() {
        Home_WebHit_Post_viewAllCategories home_webHit_post_viewAllCategories = new Home_WebHit_Post_viewAllCategories();
        home_webHit_post_viewAllCategories.getCategories(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showMentorsResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showMentorsResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    void showMentorsResults(boolean isSuccess, String strMsg) {
        if (isSuccess) {
            updateData();
        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    void updateData() {
        if (Home_WebHit_Post_viewAllCategories.responseObject != null &&
                Home_WebHit_Post_viewAllCategories.responseObject.getData() != null &&
                Home_WebHit_Post_viewAllCategories.responseObject.getData().getCategories() != null &&
                Home_WebHit_Post_viewAllCategories.responseObject.getData().getCategories().size() > 0) {

            for (int i = 0; i < Home_WebHit_GET_homeApi.responseObject.getData().getCategories().size(); i++) {

                String id = Home_WebHit_Post_viewAllCategories.responseObject.getData().getCategories().get(i).getId() + "";
                String name = Home_WebHit_Post_viewAllCategories.responseObject.getData().getCategories().get(i).getName() + "";
                String image = Home_WebHit_Post_viewAllCategories.responseObject.getData().getCategories().get(i).getImage() + "";

                listData.add(new DModel_Categories(id, name, image));
            }

            if (categoriesAdapter == null) {
                categoriesAdapter = new CategoriesAdapter(new IAdapterCallback() {
                    @Override
                    public void onAdapterEventFired(int eventId, int position) {

                    }
                }, getActivity(), listData);
                lsvSuggestions.setAdapter(categoriesAdapter);
                lsvSuggestions.setExpanded(true);
            } else {
                categoriesAdapter.notifyDataSetChanged();
            }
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
