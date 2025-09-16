package com.urway.careership_android.MoreAuxiliaries;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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

import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.MentoringProgramOneFragment;
import com.urway.careership_android.HomeAuxiliries.AllCoursesAdapter;
import com.urway.careership_android.HomeAuxiliries.DModel_Courses;
import com.urway.careership_android.HomeAuxiliries.PodcastDetailFragment;
import com.urway.careership_android.HomeAuxiliries.WebServices.Podcast_WebHit_GET_viewAllPodCasts;
import com.urway.careership_android.MoreAuxiliaries.WebServices.Favourit_WebHit_GET_viewAllFavouritPodCasts;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.ExpandableHeightGridView;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IWebCallback;

import java.util.ArrayList;

public class AllFavouritFragment extends Fragment {
    ExpandableHeightGridView lsvSuggestions;
    EditText edtSearch;
    ImageView imvFilter;
    ArrayList<DModel_Courses> listData;
    AllCoursesAdapter coursesAdapter;

    ImageView imvBookmark;

    String search ="";

    TextView txvHeader;
    RelativeLayout rlBack;
    RelativeLayout rlBookmark;
//    Button btnNext;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_saved_items, container, false);
        init();
        bindHeader(frg);
        bindViews(frg);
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

    void bindHeader(View frg) {
        txvHeader = frg.findViewById(R.id.header_txv_header_text);
        rlBack = frg.findViewById(R.id.header_rl_back);
        rlBookmark = frg.findViewById(R.id.header_rl_right_button);
        imvBookmark = frg.findViewById(R.id.header_imv_bookmark);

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


    void requestAllCourses() {
        showProgDialog();
        Favourit_WebHit_GET_viewAllFavouritPodCasts home_webHit_post_viewAllInterestBaseCourseList = new Favourit_WebHit_GET_viewAllFavouritPodCasts();
        home_webHit_post_viewAllInterestBaseCourseList.getAllPodcast(new IWebCallback() {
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
        dismissProgDialog();
        if (isSuccess) {
            updateData();
        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    void updateData() {
        if (Favourit_WebHit_GET_viewAllFavouritPodCasts.responseObject != null &&
                Favourit_WebHit_GET_viewAllFavouritPodCasts.responseObject.getData() != null &&
                Favourit_WebHit_GET_viewAllFavouritPodCasts.responseObject.getData().getPodcasts() != null &&
                Favourit_WebHit_GET_viewAllFavouritPodCasts.responseObject.getData().getPodcasts().size() > 0) {

            listData = new ArrayList<>();

            for (int i = 0; i < Favourit_WebHit_GET_viewAllFavouritPodCasts.responseObject.getData().getPodcasts().size(); i++) {

                String id = Favourit_WebHit_GET_viewAllFavouritPodCasts.responseObject.getData().getPodcasts().get(i).getId() + "";
                String name = Favourit_WebHit_GET_viewAllFavouritPodCasts.responseObject.getData().getPodcasts().get(i).getTitle() + "";
                String description = Favourit_WebHit_GET_viewAllFavouritPodCasts.responseObject.getData().getPodcasts().get(i).getDescription() + "";
                String video = Favourit_WebHit_GET_viewAllFavouritPodCasts.responseObject.getData().getPodcasts().get(i).getVideo() + "";
                String duration = Favourit_WebHit_GET_viewAllFavouritPodCasts.responseObject.getData().getPodcasts().get(i).getDuration() + "";
                String image = Favourit_WebHit_GET_viewAllFavouritPodCasts.responseObject.getData().getPodcasts().get(i).getImage() + "";

                listData.add(new DModel_Courses(id, name, description, image,duration, video));
            }


                coursesAdapter = new AllCoursesAdapter(new IAdapterCallback() {
                    @Override
                    public void onAdapterEventFired(int eventId, int position) {
                        switch (eventId){
                            case IAdapterCallback.EVENT_A:
                                Bundle bundle = new Bundle();
                                bundle.putString("key_video_detail_id", listData.get(position).getId());
                                bundle.putString("key_video_detail_link", listData.get(position).getVideo());
                                bundle.putString("key_video_description", listData.get(position).getDescription());
                                bundle.putString("key_video_detail_title", listData.get(position).getName());
                                bundle.putString("key_video_detail_duration", listData.get(position).getTime());
                                navToPodcastDetailFragment(bundle);
                        }

                    }
                }, getActivity(), listData);

                lsvSuggestions.setAdapter(coursesAdapter);
                lsvSuggestions.setExpanded(true);
        }
    }

    private void navToPodcastDetailFragment(Bundle args) {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new PodcastDetailFragment();
        frgSignIn.setArguments(args);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_PodcastDetailFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_PodcastDetailFragment);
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
