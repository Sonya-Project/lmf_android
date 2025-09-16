package com.urway.careership_android.ConnectAuxiliries;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.media.Image;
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
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;
import com.urway.careership_android.ActivitesAuxiliries.EventDetailsFragment;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.WebServices.Connect_WebHit_Post_viewMenteeRequests;
import com.urway.careership_android.ConnectAuxiliries.WebServices.Connect_WebHit_Post_viewSuggestedMentors;
import com.urway.careership_android.HomeAuxiliries.AllCoursesFragment;
import com.urway.careership_android.HomeAuxiliries.CourseDetailFragment;
import com.urway.careership_android.HomeAuxiliries.EventsFragment;
import com.urway.careership_android.HomeAuxiliries.PodcastDetailFragment;
import com.urway.careership_android.HomeAuxiliries.SubscriptionPlansFragment;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_defaults;
import com.urway.careership_android.HomeAuxiliries.WebServices.Quiz_WebHit_GET_viewQuiz;
import com.urway.careership_android.IntroAuxiliaries.SignupFragment;
import com.urway.careership_android.LiveFeeds.ChatFragment;
import com.urway.careership_android.LiveFeeds.UserProfileFragment;
import com.urway.careership_android.MainActivity;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.ExpandableHeightGridView;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IBadgeUpdateListener;
import com.urway.careership_android.Utils.IWebCallback;

import java.util.ArrayList;

public class ConnectFragment extends Fragment {
    ExpandableHeightGridView lsvSuggestions;
    LinearLayout llNoRole;
    Button btnJoin;
    EditText edtSearch;
    ImageView imvFilter;
    ArrayList<DModelSuggestions> listData;
    String type = "";
    IBadgeUpdateListener iBadgeUpdateListener;
    TabLayout tabLayout;
    TextView txvApproval;
    ViewPager viewPager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_connect, container, false);
        init();
        bindViews(frg);


        return frg;
    }

    void init() {
        iBadgeUpdateListener = (IBadgeUpdateListener) getActivity();
        iBadgeUpdateListener.setBottomTabVisiblity(View.VISIBLE);
        listData = new ArrayList<>();
    }

    void bindViews(View frg) {
        lsvSuggestions = frg.findViewById(R.id.frg_connect_lsv_suggestions);
        edtSearch = frg.findViewById(R.id.frg_connect_edt_search);
        imvFilter = frg.findViewById(R.id.frg_connect_imv_filte);
        llNoRole = frg.findViewById(R.id.frg_motreship_ll_no_role_container);
        btnJoin = frg.findViewById(R.id.frg_live_feeds_btn_connect);
        txvApproval = frg.findViewById(R.id.frg_connect_txv_approval);

        btnJoin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AppConfig.getInstance().mTempMentorForm = new DModel_MentorForm();
//                AppConfig.getInstance().mTempMentorForm.setType("mentor");
                navToMentorSingupFragmenet();
            }
        });

        tabLayout = (TabLayout) frg.findViewById(R.id.frg_home_tablayout);
        viewPager = (ViewPager) frg.findViewById(R.id.viewPager);




        //TODO check this when new flow is implemented
//        checkInitialData();

        requestDefaukts();


    }

    public void checkInitialData() {

        if (Home_WebHit_GET_defaults.responseObject != null &&
                Home_WebHit_GET_defaults.responseObject.getData() != null) {

            boolean isSubscribed = false;

//            if (Home_WebHit_GET_defaults.responseObject.getData().getUser().getRole() == null) {
            Log.d("LOG_LMF", "checkInitialData: " + Home_WebHit_GET_defaults.responseObject.getData().getUser().getIsRequestedForm());
            if (Home_WebHit_GET_defaults.responseObject.getData().getUser().getIsRequestedForm().equalsIgnoreCase("no")) {
                llNoRole.setVisibility(View.VISIBLE);
            } else {
                llNoRole.setVisibility(View.GONE);


                if (Home_WebHit_GET_defaults.responseObject.getData().getUser().getRole() == null) {

                    txvApproval.setVisibility(View.VISIBLE);

                } else {

                    txvApproval.setVisibility(View.GONE);

                    if (Home_WebHit_GET_defaults.responseObject.getData().getUser().getRole().equalsIgnoreCase("mentor")) {

                        type = "mentor";

//
//                    requestMenteeRequests();

//
                    } else if (Home_WebHit_GET_defaults.responseObject.getData().getUser().getRole() != null &&
                            Home_WebHit_GET_defaults.responseObject.getData().getUser().getRole().equalsIgnoreCase("mentee")) {

                        if (Home_WebHit_GET_defaults.responseObject.getData().getUser().isSubscriptionStatus()) {
                            isSubscribed = true;
                        } else {
                            isSubscribed = false;
                        }

                        type = "mentee";
                    } else {
                        CustomToast.showToastMessage(getActivity(), "our mentorship request has been sent to admin for approval.",
                                Toast.LENGTH_LONG);
                    }

                    Log.d("LOG_CT", "mentor connection status: "+Home_WebHit_GET_defaults.responseObject.getData().getUser().getMentorRequestStatus());
                    boolean isMentorMenteeApproved = false;
                    if (type.equalsIgnoreCase("mentor")) {
                        tabLayout.addTab(tabLayout.newTab().setText("Explore"));

                        if(Home_WebHit_GET_defaults.responseObject.getData().getUser().getMenteeRequestStatus()!=null &&
                                Home_WebHit_GET_defaults.responseObject.getData().getUser().getMenteeRequestStatus().equalsIgnoreCase("approve")){
                            tabLayout.addTab(tabLayout.newTab().setText("Your Mentee"));
                            isMentorMenteeApproved = true;
                        }else {
                            tabLayout.addTab(tabLayout.newTab().setText("Mentee Requests"));
                        }


                    } else {
                        if(isSubscribed){
                            tabLayout.addTab(tabLayout.newTab().setText("Explore"));

                            if(Home_WebHit_GET_defaults.responseObject.getData().getUser().getMentorRequestStatus()!=null &&
                                    Home_WebHit_GET_defaults.responseObject.getData().getUser().getMentorRequestStatus().equalsIgnoreCase("approve")){
                                tabLayout.addTab(tabLayout.newTab().setText("Your Mentor"));
                                isMentorMenteeApproved = true;
                            }else {
                                tabLayout.addTab(tabLayout.newTab().setText("Find Mentors"));
                                tabLayout.addTab(tabLayout.newTab().setText("Your Requests"));
                            }

                        }else {

                            navToSubscriptonPlanFragment();

                        }

                    }


                    tabLayout.setTabGravity(TabLayout.GRAVITY_FILL);

                    final PagerAdapter adapter = new PagerAdapter(getActivity(), getChildFragmentManager(), tabLayout.getTabCount(), type, isMentorMenteeApproved);
                    viewPager.setAdapter(adapter);
                    viewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));
                    tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
                        @Override
                        public void onTabSelected(TabLayout.Tab tab) {
                            viewPager.setCurrentItem(tab.getPosition());
                        }

                        @Override
                        public void onTabUnselected(TabLayout.Tab tab) {
                        }

                        @Override
                        public void onTabReselected(TabLayout.Tab tab) {
                        }
                    });
                }


            }
        }
    }

    private void navToSubscriptonPlanFragment() {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new SubscriptionPlansFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_SubscriptionPlansFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_SubscriptionPlansFragment);
        ft.hide(this);
        ft.commit();
    }

    public void navToPodcastDetailFragment(Bundle args) {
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

    public void navToChatFragment(String _id) {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new ChatFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_user_id", _id);
        frgSignIn.setArguments(bundle);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_UserChatFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_UserChatFragment);
        ft.hide(this);
        ft.commit();
    }

    public void navToUserProfileFragment(String _id, boolean isMyProfile) {
        boolean isMentor = false;
        if (isMyProfile) {
            isMentor = false;

        } else {
            isMentor = true;
        }
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new UserProfileFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_user_id", _id);
        bundle.putBoolean("key_is_my_profile", isMyProfile);
        bundle.putBoolean("key_is_mentor", isMentor);
        frgSignIn.setArguments(bundle);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_UserProfileFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_UserProfileFragment);
        ft.hide(this);
        ft.commit();
    }

    public void navToCourseDetailFragment(Bundle args) {
        FragmentManager fm = getActivity().getSupportFragmentManager();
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

    public void navToEventDetailsFragment(Bundle args) {
        FragmentManager fm = getChildFragmentManager();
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

    public void navtoAllCourseFragment(Bundle bundle) {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new AllCoursesFragment();
        frgSignIn.setArguments(bundle);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_AllCoursesFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_AllCoursesFragment);
        ft.hide(this);
        ft.commit();
    }


    public void requestDefaukts() {
        showProgDialog();
        Home_WebHit_GET_defaults home_webHit_get_defaults = new Home_WebHit_GET_defaults();
        home_webHit_get_defaults.getHome(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showDefaultsResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showDefaultsResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }


    public void showDefaultsResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            checkInitialData();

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


    void requestSuggestedMentors() {
        Connect_WebHit_Post_viewSuggestedMentors connect_webHit_post_viewSuggestedMentors = new Connect_WebHit_Post_viewSuggestedMentors();
        connect_webHit_post_viewSuggestedMentors.getMentors(new IWebCallback() {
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
        if (Connect_WebHit_Post_viewSuggestedMentors.responseObject != null &&
                Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData() != null &&
                Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData() != null &&
                Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().size() > 0) {


            for (int i = 0; i < Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().size(); i++) {
                String id = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getId() + "";
                String name = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getFull_name() + "";
                String image = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getImage() + "";
                String role = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getIndustry() + "";
                String description = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getSupport() + "";
                String school = Connect_WebHit_Post_viewSuggestedMentors.responseObject.getData().getData().get(i).getUniversity() + "";

                listData.add(new DModelSuggestions(id, image, name, description, role, school));

            }

            SuggestionsAdapter suggestionsAdapter = new SuggestionsAdapter(new IAdapterCallback() {
                @Override
                public void onAdapterEventFired(int eventId, int position) {
                    switch (eventId) {
                        case IAdapterCallback.EVENT_A:
                            Bundle bundle = new Bundle();
                            bundle.putString("key_selection_index", position + "");
                            bundle.putString("key_type", type + "");
                            navToMentorProfileFragment(bundle);
                            break;
                        default:
                            break;
                    }
                }
            }, getActivity(), listData);
            lsvSuggestions.setAdapter(suggestionsAdapter);
        }

    }

    void requestMenteeRequests() {
        showProgDialog();
        Connect_WebHit_Post_viewMenteeRequests connect_webHit_post_viewMenteeRequests = new Connect_WebHit_Post_viewMenteeRequests();
        connect_webHit_post_viewMenteeRequests.getMenteeRequests(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showMenteeRequestResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showMenteeRequestResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    void showMenteeRequestResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
            updateMenteeData();
        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    void updateMenteeData() {
        if (Connect_WebHit_Post_viewMenteeRequests.responseObject != null &&
                Connect_WebHit_Post_viewMenteeRequests.responseObject.getData() != null &&
                Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData() != null &&
                Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().size() > 0) {


            for (int i = 0; i < Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().size(); i++) {
                String id = Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(i).getId() + "";
                String name = Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(i).getMentee_request_form().getFull_name() + "";
                String image = Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(i).getMentee_request_form().getUser().getImage() + "";
                String description = Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(i).getMentee_request_form().getIndustry() + "";
                String role = "--";
                String school = Connect_WebHit_Post_viewMenteeRequests.responseObject.getData().getData().get(i).getMentee_request_form().getSupport() + "";

                listData.add(new DModelSuggestions(id, image, name, description, role, school));

            }

            SuggestionsAdapter suggestionsAdapter = new SuggestionsAdapter(new IAdapterCallback() {
                @Override
                public void onAdapterEventFired(int eventId, int position) {
                    switch (eventId) {
                        case IAdapterCallback.EVENT_A:
                            Bundle bundle = new Bundle();
                            bundle.putString("key_selection_index", position + "");
                            bundle.putString("key_type", type + "");
                            navToMentorProfileFragment(bundle);
                            break;
                        default:
                            break;
                    }
                }
            }, getActivity(), listData);
            lsvSuggestions.setAdapter(suggestionsAdapter);
        } else {
//            CustomToast.showToastMessage(getActivity(), "You will see Mentee rquests");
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

    public void navToAllEventsFragment() {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new EventsFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_AllEventsFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_AllEventsFragment);
        ft.hide(this);
        ft.commit();
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!isHidden()) {
            iBadgeUpdateListener.setBottomTabVisiblity(View.VISIBLE);
//            requestDefaukts();
        }
    }
}
