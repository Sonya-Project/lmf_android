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
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.MentoringProgramOneFragment;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_Post_viewAllInterestBaseCourseList;
import com.urway.careership_android.HomeAuxiliries.WebServices.Podcast_WebHit_GET_viewAllPodCasts;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.ExpandableHeightGridView;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IWebCallback;

import java.util.ArrayList;

public class AllPodcastFragment extends Fragment {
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
        View frg = inflater.inflate(R.layout.fragment_all_podcast, container, false);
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
        Podcast_WebHit_GET_viewAllPodCasts home_webHit_post_viewAllInterestBaseCourseList = new Podcast_WebHit_GET_viewAllPodCasts();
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
        if (Podcast_WebHit_GET_viewAllPodCasts.responseObject != null &&
                Podcast_WebHit_GET_viewAllPodCasts.responseObject.getData() != null &&
                Podcast_WebHit_GET_viewAllPodCasts.responseObject.getData().getPodcasts() != null &&
                Podcast_WebHit_GET_viewAllPodCasts.responseObject.getData().getPodcasts().size() > 0) {

            listData = new ArrayList<>();

            for (int i = 0; i < Podcast_WebHit_GET_viewAllPodCasts.responseObject.getData().getPodcasts().size(); i++) {

                String id = Podcast_WebHit_GET_viewAllPodCasts.responseObject.getData().getPodcasts().get(i).getId() + "";
                String name = Podcast_WebHit_GET_viewAllPodCasts.responseObject.getData().getPodcasts().get(i).getTitle() + "";
                String description = Podcast_WebHit_GET_viewAllPodCasts.responseObject.getData().getPodcasts().get(i).getDescription() + "";
                String video = Podcast_WebHit_GET_viewAllPodCasts.responseObject.getData().getPodcasts().get(i).getVideo() + "";
                String duration = Podcast_WebHit_GET_viewAllPodCasts.responseObject.getData().getPodcasts().get(i).getDuration() + "";
                String image = Podcast_WebHit_GET_viewAllPodCasts.responseObject.getData().getPodcasts().get(i).getImage() + "";

                listData.add(new DModel_Courses(id, name, description, image,duration, video));
            }


                coursesAdapter = new AllCoursesAdapter(new IAdapterCallback() {
                    @Override
                    public void onAdapterEventFired(int eventId, int position) {
                        switch (eventId){
                            case IAdapterCallback.EVENT_A:
//                                Bundle bundle = new Bundle();
//                                bundle.putString("key_course_id", listCourses.get(position).getId());
//                                bundle.putString("key_course_name", listCourses.get(position).getName());
//                                navToCourseDetailFragment(bundle);
//                                break;
                        }

                    }
                }, getActivity(), listData);

                lsvSuggestions.setAdapter(coursesAdapter);
                lsvSuggestions.setExpanded(true);
        }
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
