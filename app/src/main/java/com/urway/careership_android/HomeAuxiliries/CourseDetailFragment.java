package com.urway.careership_android.HomeAuxiliries;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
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

import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.HomeAuxiliries.WebServices.Course_WebHit_GET_courseDetails;
import com.urway.careership_android.IntroAuxiliaries.ForgotPasswordFragment;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IBadgeUpdateListener;
import com.urway.careership_android.Utils.IWebCallback;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class CourseDetailFragment extends Fragment implements View.OnClickListener {
    TextView txvName, txvDescription, txvCategories, txvRequireedLevel, txvLessonsCount, txvLessonTime,
            txvBeginner, txvSharable, txvBeginerTitle, txvSharableTitle;
    RelativeLayout rlCourseIncludes, rlAchieve, rlLearn;
    LinearLayout llCourseCntrn, llAcheiveCntnr, llLearnCntnr;
    ImageView imvCourse, imvAcheive, imvLearn;
    RecyclerView rcvAcheuve, rcvLearns, rcvInstructors, rcvModules;
    Button btnEnroll;
    LearnRecyAdapter learnRecyAdapter;
    ModuleRecyAdapter moduleRecyAdapter;

    YouTubePlayer mYouTubePlayer;
    ArrayList<DModel_youWillLearn> listLearn;
    ArrayList<DModel_module> listModules;
    Bundle bundle;
    String courseId = "";
    String courseName = "";
    IBadgeUpdateListener iBadgeUpdateListener;
    String videoId = "";
    WebView webview;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragmet_course_details, container, false);
        init();
        bindViews(frg);
        initToolbar(frg);
        requestHome();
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
        listLearn = new ArrayList<>();
        listModules = new ArrayList<>();
        bundle = this.getArguments();
        courseId = bundle.getString("key_course_id", "");
        courseName = bundle.getString("key_course_name", "");
        iBadgeUpdateListener = (IBadgeUpdateListener) getActivity();
        iBadgeUpdateListener.setBottomTabVisiblity(View.VISIBLE);

    }

    void bindViews(View frg) {
        webview = frg.findViewById(R.id.webview);
        txvName = frg.findViewById(R.id.frg_course_details_txv_name);
        txvDescription = frg.findViewById(R.id.frg_course_details_txv_description);
        txvCategories = frg.findViewById(R.id.frg_course_details_txv_category);
        txvRequireedLevel = frg.findViewById(R.id.frg_course_details_txv_level);
        txvLessonsCount = frg.findViewById(R.id.frg_course_details_txv_lessons);
        txvLessonTime = frg.findViewById(R.id.frg_course_details_txv_time);
        txvBeginerTitle = frg.findViewById(R.id.frg_course_details_txv_begginer_title);
        txvBeginner = frg.findViewById(R.id.frg_course_details_txv_begginer);
        txvSharableTitle = frg.findViewById(R.id.frg_course_details_txv_sharable_title);
        txvSharable = frg.findViewById(R.id.frg_course_details_txv_sharable);

        rlAchieve = frg.findViewById(R.id.frg_course_details_rl_achieve_expandable);
        rlCourseIncludes = frg.findViewById(R.id.frg_course_details_rl_course_includes_expandable);
        rlLearn = frg.findViewById(R.id.frg_course_details_rl_learn_expandable);

        llCourseCntrn = frg.findViewById(R.id.frg_course_details_ll_course_includes_cntnr);
        llAcheiveCntnr = frg.findViewById(R.id.frg_course_details_ll_acheive_cntnr);
        imvCourse = frg.findViewById(R.id.frg_course_details_imv_course_includes_expandable);
        imvAcheive = frg.findViewById(R.id.frg_course_details_imv_achieve_expandable);
        imvLearn = frg.findViewById(R.id.frg_course_details_imv_learn_expandable);
//        llAcheiveCntnr = frg.findViewById(R.id.frg_course_details_ll_course_includes_cntnr);

//        rcvAcheuve = frg.findViewById(R.id.frg_course_details_rcv_achive);
        rcvLearns = frg.findViewById(R.id.frg_course_details_rcv_learn);
        rcvInstructors = frg.findViewById(R.id.frg_course_details_rcv_instructors);
        rcvModules = frg.findViewById(R.id.frg_course_details_rcv_modules);

        rlAchieve.setOnClickListener(this);
        rlCourseIncludes.setOnClickListener(this);
        rlLearn.setOnClickListener(this);

        initializeYoutubePlayer(frg);


    }

    private void initializeYoutubePlayer(View frg) {
       /* YouTubePlayerView youTubePlayerView = frg.findViewById(R.id.youtube_player_view);
        getLifecycle().addObserver(youTubePlayerView);

        youTubePlayerView.addYouTubePlayerListener(new AbstractYouTubePlayerListener() {
            @Override
            public void onReady(@NonNull YouTubePlayer youTubePlayer) {
                mYouTubePlayer = youTubePlayer;
                if (mYouTubePlayer != null) {
                    if (videoId != null) {
                        mYouTubePlayer.loadVideo(videoId, 0);
                    }
                }
            }
        });*/
      /*  if (videoIdCompleteUrl != null && !videoIdCompleteUrl.equalsIgnoreCase(""))
            videoId = extractVideoId(videoIdCompleteUrl);
        if (videoId != null)
            loadWebViewData(webview, videoId);*/
    }


    public void requestHome() {
        showProgDialog();
        Course_WebHit_GET_courseDetails course_webHit_get_courseDetails = new Course_WebHit_GET_courseDetails();
        course_webHit_get_courseDetails.getHome(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showHomeResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showHomeResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, courseId);
    }

    public void showHomeResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            updateData();

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    public void updateData() {
        if (Course_WebHit_GET_courseDetails.responseObject != null &&
                Course_WebHit_GET_courseDetails.responseObject.getData() != null &&
                Course_WebHit_GET_courseDetails.responseObject.getData().getVideos() != null &&
                Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().size() > 0) {
            videoId = Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getVideo_link();
           /* if (mYouTubePlayermYouTubePlayer != null) {
                if (videoId != null) {
                    mYouTubePlayer.loadVideo(videoId, 0);
                }
            }*/

            if (videoId != null&& !videoId.equalsIgnoreCase(""))
                loadWebViewData(webview, videoId);

            txvName.setText(Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getName());
            txvDescription.setText(Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getDescription());
            txvRequireedLevel.setText(Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getRequired_level());
            txvCategories.setText(courseName);
            txvLessonsCount.setText(Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getLessons().length() + " Lessons");
            txvLessonTime.setText(Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getDuration());
            txvBeginerTitle.setText(Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getAchieve_title());
            txvBeginner.setText(Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getAchieve_description());
            txvSharableTitle.setText(Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getCertificate_title());
            txvLessonTime.setText(Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getCertificate_description());

            if (Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getYou_will_learn() != null &&
                    Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getYou_will_learn().getData() != null &&
                    Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getYou_will_learn().getData().size() > 0) {

                for (int i = 0; i < Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getYou_will_learn().getData().size();
                     i++) {
                    String name = Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getYou_will_learn().getData().get(i);
                    listLearn.add(new DModel_youWillLearn("", name));
                }
            }
            if (listLearn.size() > 0) {
                learnRecyAdapter = new LearnRecyAdapter(new IAdapterCallback() {
                    @Override
                    public void onAdapterEventFired(int eventId, int position) {

                    }
                }, getActivity(), listLearn);
            }
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
            rcvLearns.setAdapter(learnRecyAdapter);
            rcvLearns.setLayoutManager(linearLayoutManager);


            if (Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getVideo_details() != null &&
                    Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getVideo_details().size() > 0) {

                for (int i = 0; i < Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getVideo_details().size();
                     i++) {
                    String id = Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getVideo_details().get(i).getId() + "";
                    String name = Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getVideo_details().get(i).getTitle();
                    String videoTitle = Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getVideo_details().get(i).getDescription();
                    String videlink = Course_WebHit_GET_courseDetails.responseObject.getData().getVideos().get(0).getVideo_details().get(i).getVideo_link();
                    String videoCount = "1";
                    String quizCount = "1";

                    DModel_module dModel_module = new DModel_module();
                    dModel_module.setId(id);
                    dModel_module.setName(name);
                    dModel_module.setVideoTitle(videoTitle);
                    dModel_module.setVideoCount(videoCount);
                    dModel_module.setQuizCount(quizCount);
                    dModel_module.setLink(videlink);
                    listModules.add(dModel_module);
                }
            }
            if (listModules.size() > 0) {
                moduleRecyAdapter = new ModuleRecyAdapter(new IAdapterCallback() {
                    @Override
                    public void onAdapterEventFired(int eventId, int position) {
                        switch (eventId) {
                            case IAdapterCallback.EVENT_A:
                                Bundle bundle = new Bundle();
                                bundle.putString("key_video_detail_id", listModules.get(position).getId());
                                bundle.putString("key_video_detail_link", listModules.get(position).getLink());
                                bundle.putString("key_video_description", listModules.get(position).getName());
                                bundle.putString("key_video_detail_title", listModules.get(position).getVideoTitle());
                                navToVideoDetailFragment(bundle);
                                break;
                        }

                    }
                }, getActivity(), listModules);
            }
            LinearLayoutManager linearLayoutManager1 = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
            rcvModules.setAdapter(moduleRecyAdapter);
            rcvModules.setLayoutManager(linearLayoutManager1);

        }
    }


    public String formatDate(String datetime) {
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

    }

    public String formatTime(String datetime) {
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


    private void navToVideoDetailFragment(Bundle args) {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new VideoDetailFragment();
        frgSignIn.setArguments(args);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_VideoDetailFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_VideoDetailFragment);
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

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.frg_signup_number_rl_back_cntnr:
                if (getActivity() != null)
                    getActivity().getSupportFragmentManager().popBackStack();
                break;
            case R.id.frg_course_details_rl_achieve_expandable:
                if (llAcheiveCntnr.getVisibility() == View.VISIBLE) {
                    llAcheiveCntnr.setVisibility(View.GONE);
                    imvAcheive.setImageResource(R.drawable.ic_arrow_down);
                } else {
                    llAcheiveCntnr.setVisibility(View.VISIBLE);
                    imvAcheive.setImageResource(R.drawable.ic_arrow_up);
                }

                break;
            case R.id.frg_course_details_rl_learn_expandable:
                if (rcvLearns.getVisibility() == View.VISIBLE) {
                    rcvLearns.setVisibility(View.GONE);
                    imvLearn.setImageResource(R.drawable.ic_arrow_down);
                } else {
                    rcvLearns.setVisibility(View.VISIBLE);
                    imvLearn.setImageResource(R.drawable.ic_arrow_up);
                }
                break;
            case R.id.frg_course_details_rl_course_includes_expandable:
                if (llCourseCntrn.getVisibility() == View.VISIBLE) {
                    llCourseCntrn.setVisibility(View.GONE);
                    imvCourse.setImageResource(R.drawable.ic_arrow_down);
                } else {
                    llCourseCntrn.setVisibility(View.VISIBLE);
                    imvCourse.setImageResource(R.drawable.ic_arrow_up);
                }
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

    public void loadWebViewData(WebView webview, String videoID) {
        if (videoID.length() >= 11) {
            videoID = videoID.substring(videoID.length() - 11);
        } else {
            videoID="";
        }
        WebSettings webSettings = webview.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);
        // Set WebViewClient to handle URL loading
        webview.setWebViewClient(new WebViewClient());

        // Load the YouTube iFrame player
        String youtubeIframeCode = "<!DOCTYPE html>" +
                "<html>" +
                "<body>" +
                "<iframe id=\"player\" type=\"text/html\" width=\"100%\" height=\"100%\" " +
                "src=\"https://www.youtube.com/embed/" + videoID + "?autoplay=1\" frameborder=\"0\"></iframe>" +
                "<script>" +
                "  var tag = document.createElement('script');" +
                "  tag.src = 'https://www.youtube.com/iframe_api';" +
                "  var firstScriptTag = document.getElementsByTagName('script')[0];" +
                "  firstScriptTag.parentNode.insertBefore(tag, firstScriptTag);" +
                "  var player;" +
                "  function onYouTubeIframeAPIReady() {" +
                "    player = new YT.Player('player', {" +
                "      height: '100%'," +
                "      width: '100%'," +
                "      videoId: '" + videoID + "'," +
                "      events: {" +
                "        'onReady': onPlayerReady" +
                "      }" +
                "    });" +
                "  }" +
                "  function onPlayerReady(event) {" +
                "    event.target.playVideo();" +
                "  }" +
                "</script>" +
                "</body>" +
                "</html>";

        webview.loadData(youtubeIframeCode, "text/html", "UTF-8");
    }
}


