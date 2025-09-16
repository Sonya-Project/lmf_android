package com.urway.careership_android.ConnectAuxiliries;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import androidx.viewpager.widget.ViewPager;

import com.appbroker.roundedimageview.RoundedImageView;
import com.bumptech.glide.Glide;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;
import com.urway.careership_android.ActivitesAuxiliries.EventDetailsFragment;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.WebServices.Explore_WebHit_GET_homeApi;
import com.urway.careership_android.HomeAuxiliries.AllCoursesFragment;
import com.urway.careership_android.HomeAuxiliries.AllPodcastFragment;
import com.urway.careership_android.HomeAuxiliries.BlogDetailsFragment;
import com.urway.careership_android.HomeAuxiliries.CategoriesAdapter;
import com.urway.careership_android.HomeAuxiliries.CategoriesFragment;
import com.urway.careership_android.HomeAuxiliries.CourseDetailFragment;
import com.urway.careership_android.HomeAuxiliries.CourseRecyAdapter;
import com.urway.careership_android.HomeAuxiliries.DModel_Categories;
import com.urway.careership_android.HomeAuxiliries.DModel_Courses;
import com.urway.careership_android.HomeAuxiliries.DModel_Events;
import com.urway.careership_android.HomeAuxiliries.DModel_Testimonials;
import com.urway.careership_android.HomeAuxiliries.EventsFragment;
import com.urway.careership_android.HomeAuxiliries.EventsRecyAdapter;
import com.urway.careership_android.HomeAuxiliries.InterestTagsAdapter;
import com.urway.careership_android.HomeAuxiliries.PodcastDetailFragment;
import com.urway.careership_android.HomeAuxiliries.QuotesPagerAdapter;
import com.urway.careership_android.HomeAuxiliries.RecentlyJoinedFragment;
import com.urway.careership_android.HomeAuxiliries.RecentlyJoinedRecyAdapter;
import com.urway.careership_android.HomeAuxiliries.SubscriptionPlansFragment;
import com.urway.careership_android.HomeAuxiliries.TestimonialsRecyAdapter;
import com.urway.careership_android.HomeAuxiliries.WebServices.DModel_InterestTags;
import com.urway.careership_android.HomeAuxiliries.WebServices.DModel_RecentlyJoined;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_defaults;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_getMySubscription;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_Post_addInterestTags;
import com.urway.careership_android.IntroAuxiliaries.ForgotPasswordFragment;
import com.urway.careership_android.IntroAuxiliaries.SignupFragment;
import com.urway.careership_android.IntroAuxiliaries.WebServices.Intro_WebHit_Post_SignIn;
import com.urway.careership_android.MainActivity;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.ExpandableHeightGridView;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IBadgeUpdateListener;
import com.urway.careership_android.Utils.IWebCallback;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;


public class ExploreFragment extends Fragment implements View.OnClickListener {
    TextView txvName, txvForgetPassword, txvSignup;
    EditText edtEmail, edtPassword, edtFindCourse;
    Button btnNext;
    RoundedImageView imvUser;
    RelativeLayout rlBack, rlSearch;
    RecyclerView rcvInterestTags;
    InterestTagsAdapter adapter;
    ArrayList<DModel_InterestTags> listData;
    ArrayList<DModel_Categories> listCategories;
    ArrayList<DModel_Courses> listCourses, listPodcast;
    ArrayList<DModel_Events> listEvents;
    ArrayList<DModel_RecentlyJoined> listRecentlyJoined;
    ArrayList<DModel_Testimonials> listTestimonials;
    ArrayList<DModel_Categories> listQoutes;
    ArrayList<DModel_Courses> listBlogs;
    ArrayList<String> listTags;


    ExpandableHeightGridView grvCategories;
    RecyclerView rcvCourses, rcvEvents, rcvRecentlyJoined, rcvTestimonials, rcvBlogs, rcvPodcasts;

    CategoriesAdapter categoriesAdapter;
    CourseRecyAdapter coursesAdapter;
    EventsRecyAdapter eventsRecyAdapter;
    RecentlyJoinedRecyAdapter recentlyJoinedRecyAdapter;
    TestimonialsRecyAdapter testimonialsRecyAdapter;

    LinearLayout llViewAllCategories, llViewAllCourses, llViewAllEvents, llViewAllUsers, llViewAllPodcast;

    ViewPager viewPager;
    DotsIndicator dotsIndicator;

    IBadgeUpdateListener iBadgeUpdateListener;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_explore, container, false);
        init();
        bindViews(frg);
//        requestDefaukts();
        requestHome();
//        requestMySubscription();

        Log.d("FCMSERVICE", "onCreateView: " + AppConfig.getInstance().loadFCMDeviceToken());
        return frg;
    }

    void init() {
        listData = new ArrayList<>();
        listTags = new ArrayList<>();
        listCategories = new ArrayList<>();
        listQoutes = new ArrayList<>();
        listCourses = new ArrayList<>();
        listPodcast = new ArrayList<>();
        listEvents = new ArrayList<>();
        listBlogs = new ArrayList<>();
        listRecentlyJoined = new ArrayList<>();
        listTestimonials = new ArrayList<>();

        iBadgeUpdateListener = (IBadgeUpdateListener) getActivity();

        iBadgeUpdateListener.setBottomTabVisiblity(View.VISIBLE);
    }


    void bindViews(View frg) {
        grvCategories = frg.findViewById(R.id.frg_home_grv_categories);
        rcvCourses = frg.findViewById(R.id.frg_home_rcv_courses);
        rcvEvents = frg.findViewById(R.id.frg_home_rcv_events);
        rcvRecentlyJoined = frg.findViewById(R.id.frg_home_rcv_recently_joined);
        rcvTestimonials = frg.findViewById(R.id.frg_home_rcv_testimonials);
        rcvBlogs = frg.findViewById(R.id.frg_home_rcv_blogs);
        rcvPodcasts = frg.findViewById(R.id.frg_home_rcv_podcasts);
        llViewAllCategories = frg.findViewById(R.id.frg_home_txv_view_all_categories);
        llViewAllCourses = frg.findViewById(R.id.frg_home_txv_view_all_courses);
        llViewAllEvents = frg.findViewById(R.id.frg_home_txv_view_all_events);
        llViewAllUsers = frg.findViewById(R.id.frg_home_ll_view_all_users);
        llViewAllPodcast = frg.findViewById(R.id.frg_home_txv_view_all_podcasts);
        edtFindCourse = frg.findViewById(R.id.frg_home_edt_search);
        rlSearch = frg.findViewById(R.id.frg_home_rl_search);
        dotsIndicator = frg.findViewById(R.id.dots_indicator);

        viewPager = frg.findViewById(R.id.frg_home_viewpagr_qoute);

        txvName = frg.findViewById(R.id.frg_home_txv_username);
        imvUser = frg.findViewById(R.id.header_imv_user);
//        btnNext = frg.findViewById(R.id.frg_interests_btn_next);
//
//        btnNext.setOnClickListener(this);
        txvName.setText(AppConfig.getInstance().mUser.FullName);

        if (AppConfig.getInstance().mUser.Image != null) {
         /*   Picasso.get().
                    load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + AppConfig.getInstance().mUser.Image))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage() + AppConfig.getInstance().mUser.Image))
                    .into(imvUser);*/

            Glide.with(getActivity()).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + AppConfig.getInstance().mUser.Image))
                    .placeholder(R.drawable.image_placeholder).into(imvUser);
            imvUser.setRadius(10);
            imvUser.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {

        }

        rlSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (edtFindCourse.getText().toString().length() > 0) {

                    Bundle bundle = new Bundle();
                    bundle.putString("key_search", edtFindCourse.getText().toString());
                    navtoAllCourseFragment(bundle);
                }
            }
        });

        imvUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

        llViewAllCategories.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navToCourseCategoriesFragment();
            }
        });

        llViewAllUsers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navToViewAllUsersFragment();
            }
        });

        llViewAllCourses.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Bundle bundle = new Bundle();
                bundle.putString("key_search", "");


                Fragment parentFragment = getParentFragment();

                if (parentFragment instanceof ConnectFragment) {
                    ((ConnectFragment) parentFragment).navtoAllCourseFragment(bundle);
                }

            }
        });

        llViewAllEvents.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Fragment parentFragment = getParentFragment();

                if (parentFragment instanceof ConnectFragment) {
                    ((ConnectFragment) parentFragment).navToAllEventsFragment();
                }
            }
        });

        llViewAllPodcast.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navToAllPodcastFragment();
            }
        });
    }

    private void navToAllPodcastFragment() {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new AllPodcastFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_AllPodcastFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_AllPodcastFragment);
        ft.hide(this);
        ft.commit();
    }

    public void requestDefaukts() {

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

        if (isSuccess) {

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }


    public void requestHome() {
        showProgDialog();
        Explore_WebHit_GET_homeApi Explore_WebHit_GET_homeApi = new Explore_WebHit_GET_homeApi();
        Explore_WebHit_GET_homeApi.getHome(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showHomeResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showHomeResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    public void showHomeResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            updateData();

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    void updateData() {
        if (Explore_WebHit_GET_homeApi.responseObject != null &&
                Explore_WebHit_GET_homeApi.responseObject.getData() != null) {


//            Explore_WebHit_GET_homeApi.responseObject.getData().ge


            if (Explore_WebHit_GET_homeApi.responseObject.getData().getQuotes() != null &&
                    Explore_WebHit_GET_homeApi.responseObject.getData().getQuotes().size() > 0) {

                for (int i = 0; i < Explore_WebHit_GET_homeApi.responseObject.getData().getQuotes().size(); i++) {

                    String id = Explore_WebHit_GET_homeApi.responseObject.getData().getQuotes().get(i).getId() + "";
                    String status = Explore_WebHit_GET_homeApi.responseObject.getData().getQuotes().get(i).getStatus() + "";
                    String image = Explore_WebHit_GET_homeApi.responseObject.getData().getQuotes().get(i).getImage() + "";

                    listQoutes.add(new DModel_Categories(id, status, image));
                }

                QuotesPagerAdapter adapter = new QuotesPagerAdapter(getActivity(), listQoutes);
                viewPager.setAdapter(adapter);
                dotsIndicator.setViewPager(viewPager);

            }


            if (Explore_WebHit_GET_homeApi.responseObject.getData().getResources() != null &&
                    Explore_WebHit_GET_homeApi.responseObject.getData().getResources().size() > 0) {

                for (int i = 0; i < Explore_WebHit_GET_homeApi.responseObject.getData().getResources().size(); i++) {
                    String id = Explore_WebHit_GET_homeApi.responseObject.getData().getResources().get(i).getId() + "";
                    String title = Explore_WebHit_GET_homeApi.responseObject.getData().getResources().get(i).getTitle();
                    String descrtiption = Explore_WebHit_GET_homeApi.responseObject.getData().getResources().get(i).getDescription() + "";
                    String image = Explore_WebHit_GET_homeApi.responseObject.getData().getResources().get(i).getImage() + "";
                    String duration = "";
                    if(Explore_WebHit_GET_homeApi.responseObject.getData().getResources().get(i).getResources_attachments()!=null &&
                            Explore_WebHit_GET_homeApi.responseObject.getData().getResources().get(i).getResources_attachments().size()>0){
                         duration = Explore_WebHit_GET_homeApi.responseObject.getData().getResources().get(i).getResources_attachments().get(0).getAttachment() + "";

                   }
//                    String video = Explore_WebHit_GET_homeApi.responseObject.getData().getResources().get(i).getVideo() + "";

                    if (title == null) {
                        title = "--";
                    }
                    listPodcast.add(new DModel_Courses(id, title, descrtiption, image, duration));
                }

                Log.d("LOG_LMF", "updateData: " + listPodcast.size() + "");


                CourseRecyAdapter coursesAdapter = new CourseRecyAdapter(new IAdapterCallback() {
                    @Override
                    public void onAdapterEventFired(int eventId, int position) {
                        switch (eventId) {
                            case IAdapterCallback.EVENT_A:
                                try {
                                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(AppConfig.getInstance().getBaseUrlImage() + listPodcast.get(position).getTime())));
                                } catch (Exception e) {
                                    e.getStackTrace();
                                }

                               /* Bundle bundle = new Bundle();
                                bundle.putString("key_video_detail_id", listPodcast.get(position).getId());
                                bundle.putString("key_video_detail_link", listPodcast.get(position).getVideo());
                                bundle.putString("key_video_description", listPodcast.get(position).getDescription());
                                bundle.putString("key_video_detail_title", listPodcast.get(position).getName());
                                bundle.putString("key_video_detail_duration", listPodcast.get(position).getTime());
                                navToPodcastDetailFragment(bundle);*/
                                break;
                        }

                    }
                }, getActivity(), listPodcast);
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false);
                rcvPodcasts.setLayoutManager(linearLayoutManager);

                rcvPodcasts.setAdapter(coursesAdapter);

            }

            if (Explore_WebHit_GET_homeApi.responseObject.getData().getInterestBaseCourseList() != null &&
                    Explore_WebHit_GET_homeApi.responseObject.getData().getInterestBaseCourseList().size() > 0) {

                for (int i = 0; i < Explore_WebHit_GET_homeApi.responseObject.getData().getInterestBaseCourseList().size(); i++) {

                    String id = Explore_WebHit_GET_homeApi.responseObject.getData().getInterestBaseCourseList().get(i).getCourse_id() + "";
                    String name = Explore_WebHit_GET_homeApi.responseObject.getData().getInterestBaseCourseList().get(i).getCategory_name() + "";
                    String description = Explore_WebHit_GET_homeApi.responseObject.getData().getInterestBaseCourseList().get(i).getCourse_name() + "";
                    String image = Explore_WebHit_GET_homeApi.responseObject.getData().getInterestBaseCourseList().get(i).getCourse_image() + "";

                    listCourses.add(new DModel_Courses(id, name, description, image, null));
                }

                if (coursesAdapter == null) {
                    coursesAdapter = new CourseRecyAdapter(new IAdapterCallback() {
                        @Override
                        public void onAdapterEventFired(int eventId, int position) {
                            switch (eventId) {
                                case IAdapterCallback.EVENT_A:
                                    Bundle bundle = new Bundle();
                                    bundle.putString("key_course_id", listCourses.get(position).getId());
                                    bundle.putString("key_course_name", listCourses.get(position).getName());

                                    Fragment parentFragment = getParentFragment();

                                    if (parentFragment instanceof ConnectFragment) {
                                        ((ConnectFragment) parentFragment).navToCourseDetailFragment(bundle);
                                    }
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
            } else {

            }


            //Events

            if (Explore_WebHit_GET_homeApi.responseObject.getData().getUpcomingEvents() != null &&
                    Explore_WebHit_GET_homeApi.responseObject.getData().getUpcomingEvents().size() > 0) {

                for (int i = 0; i < Explore_WebHit_GET_homeApi.responseObject.getData().getUpcomingEvents().size(); i++) {

                    String id = Explore_WebHit_GET_homeApi.responseObject.getData().getUpcomingEvents().get(i).getId() + "";
                    String name = Explore_WebHit_GET_homeApi.responseObject.getData().getUpcomingEvents().get(i).getName() + "";
                    String description = Explore_WebHit_GET_homeApi.responseObject.getData().getUpcomingEvents().get(i).getDescription() + "";
                    String image = Explore_WebHit_GET_homeApi.responseObject.getData().getUpcomingEvents().get(i).getImage() + "";
                    String date = formatDate(Explore_WebHit_GET_homeApi.responseObject.getData().getUpcomingEvents().get(i).getStart_date());
                    String time = formatTime(Explore_WebHit_GET_homeApi.responseObject.getData().getUpcomingEvents().get(i).getStart_date()) + "";
//                    String count = Explore_WebHit_GET_homeApi.responseObject.getData().getUpcomingEvents().get(i).get() + "";

                    listEvents.add(new DModel_Events(id, name, description, image, date, time, "0"));
                }

                if (eventsRecyAdapter == null) {
                    eventsRecyAdapter = new EventsRecyAdapter(new IAdapterCallback() {
                        @Override
                        public void onAdapterEventFired(int eventId, int position) {
                            switch (eventId) {
                                case IAdapterCallback.EVENT_A:
                                    Bundle bundle = new Bundle();
                                    bundle.putString("key_event_id", listEvents.get(position).getId());
                                    Fragment parentFragment = getParentFragment();
                                    if (parentFragment instanceof ConnectFragment) {
                                        ((ConnectFragment) parentFragment).navToEventDetailsFragment(bundle);
                                    }

                                    break;
                            }

                        }
                    }, getActivity(), listEvents);
                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
                    rcvEvents.setLayoutManager(linearLayoutManager);

                    rcvEvents.setAdapter(eventsRecyAdapter);

                } else {
                    eventsRecyAdapter.notifyDataSetChanged();
                }

            } else {

            }

            //Recently joined


        }
    }

    public void requestMySubscription() {
        Home_WebHit_GET_getMySubscription home_webHit_get_getMySubscription = new Home_WebHit_GET_getMySubscription();
        home_webHit_get_getMySubscription.getMySubscription(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showMySubscriptionResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showMySubscriptionResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    public void showMySubscriptionResults(boolean isSUccess, String strMsg) {
        if (isSUccess) {

        } else {
            if (Home_WebHit_GET_getMySubscription.responseObject != null &&
                    Home_WebHit_GET_getMySubscription.responseObject.getStatusCode() == 404) {

                if (!AppConfig.getInstance().isSubscriptionScreenOpened) {
                    navToSubscriptonPlanFragment();
                }


            } else {
                CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);

            }
        }
    }

    private void navToBlogDetailsFragment(Bundle bundle) {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new BlogDetailsFragment();
        frgSignIn.setArguments(bundle);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_BlogDetailFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_BlogDetailFragment);
        ft.hide(this);
        ft.commit();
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

    public String formatDate(String datetime) {
        try {
            SimpleDateFormat spf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
            Date newDate = null;
            try {
                newDate = spf.parse(datetime);
            } catch (ParseException e) {
                e.printStackTrace();
            }
            spf = new SimpleDateFormat("dd/MM/yyyy");
            String date = spf.format(newDate);
            return date;
        } catch (Exception e) {
            return "-";
        }
    }

    public String formatTime(String datetime) {
        try {
            SimpleDateFormat spf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
            Date newDate = null;
            try {
                newDate = spf.parse(datetime);
            } catch (ParseException e) {
                e.printStackTrace();
            }
            spf = new SimpleDateFormat("hh:mm aaa");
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

    public void requestSignin() {
        showProgDialog();
        Intro_WebHit_Post_SignIn intro_webHit_post_signIn = new Intro_WebHit_Post_SignIn();
        intro_webHit_post_signIn.signIn(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showSignInResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showSignInResults(false, ex.toString());
            }
        }, edtEmail.getText().toString(), edtPassword.getText().toString());
    }

    public void showSignInResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
//            if (getActivity()!=null)
//                ((IntroActivity)getActivity()).navToMain();
            CustomToast.showToastMessage(getActivity(), "Login Success", Toast.LENGTH_SHORT);

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    void requestAddTags() {
        showProgDialog();
        Home_WebHit_Post_addInterestTags home_webHit_post_addInterestTags = new Home_WebHit_Post_addInterestTags();
        home_webHit_post_addInterestTags.addTags(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showAddTagsResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showAddTagsResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, getActivity(), listTags);
    }

    void showAddTagsResults(boolean isSuccess, String strMSg) {
        dismissProgDialog();
        if (isSuccess) {
            CustomToast.showToastMessage(getActivity(), "Interest Tags Added", Toast.LENGTH_SHORT);
        } else {
            CustomToast.showToastMessage(getActivity(), strMSg, Toast.LENGTH_SHORT);
        }
    }

    private void showProfile() {

//        Log.d("SERVER_TOKEN", AppConfig.getInstance().mUser.Authorization);
        Intent intent = new Intent();
//        if (AppConfig.getInstance().mUser.Type == AppConstt.UserType.CUSTOMER)
        intent.setClass(getActivity(), MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
        startActivity(intent);

//        getActivity().overridePendingTransition(0, 0);
        getActivity().finish();//Not required in the backstack
    }

    private void navToEventDetailsFragment(Bundle args) {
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


    private void navToSignUpFragment() {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new SignupFragment();
        ft.add(R.id.act_intro_content_frg, frgSignIn, AppConstt.FragTag.FN_SignUpFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_SignUpFragment);
        ft.hide(this);
        ft.commit();
    }

    private void navToForgotPasswordFragment() {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new ForgotPasswordFragment();
        ft.add(R.id.act_intro_content_frg, frgSignIn, AppConstt.FragTag.FN_ForgotPasswordFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_ForgotPasswordFragment);
        ft.hide(this);
        ft.commit();
    }

    private void navToCourseDetailFragment(Bundle args) {
        FragmentManager fm = getChildFragmentManager();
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

    private void navToCourseCategoriesFragment() {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new CategoriesFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_CategoriesFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_CategoriesFragment);
        ft.hide(this);
        ft.commit();
    }

    private void navToViewAllUsersFragment() {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new RecentlyJoinedFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_RecentlyJoinedFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_RecentlyJoinedFragment);
        ft.hide(this);
        ft.commit();
    }

    private void navtoAllCourseFragment(Bundle bundle) {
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

    private void navToAllEventsFragment() {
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
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.frg_signup_number_rl_back_cntnr:
                if (getActivity() != null)
                    getActivity().getSupportFragmentManager().popBackStack();
                break;
            case R.id.frg_interests_btn_next:
                if (listTags.size() > 0) {
                    requestAddTags();

                } else {
                    CustomToast.showToastMessage(getActivity(), "Please select any interest tags",
                            Toast.LENGTH_LONG);
                }
                break;
            case R.id.frg_signin_txv_forgetpassword:
                AppConfig.getInstance().isComingFromForgotPassword = true;
                navToForgotPasswordFragment();
                break;
            case R.id.frg_signin_txv_signup:
                AppConfig.getInstance().isComingFromForgotPassword = false;
                navToSignUpFragment();
                break;
            default:
                break;
        }
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!isHidden()) {
            iBadgeUpdateListener.setBottomTabVisiblity(View.VISIBLE);
        }
    }
}

