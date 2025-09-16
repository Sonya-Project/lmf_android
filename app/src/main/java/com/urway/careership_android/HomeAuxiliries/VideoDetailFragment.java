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
import com.urway.careership_android.IntroAuxiliaries.SignupFragment;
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


public class VideoDetailFragment extends Fragment implements View.OnClickListener {
    TextView txvName, txvDescription, txvCategories, txvRequireedLevel, txvLessonsCount, txvLessonTime,
            txvBeginner, txvSharable, txvBeginerTitle, txvSharableTitle;
    RelativeLayout rlCourseIncludes, rlAchieve, rlLearn;

    Button btnNext, btnBack;

    YouTubePlayer mYouTubePlayer;
    ArrayList<DModel_youWillLearn> listLearn;
    ArrayList<DModel_module> listModules;
    Bundle bundle;
    String courseId = "";
    String videoLink = "";
    String courseName = "";
    String title = "";
    IBadgeUpdateListener iBadgeUpdateListener;
    WebView webView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_video_detail, container, false);
        init();
        initToolbar(frg);
        bindViews(frg);
        return frg;
    }

    void init() {
        listLearn = new ArrayList<>();
        listModules = new ArrayList<>();
        bundle = this.getArguments();
        courseId = bundle.getString("key_video_detail_id", "");
        videoLink = bundle.getString("key_video_detail_link", "");
        title = bundle.getString("key_video_detail_title", "");
        courseName = bundle.getString("key_video_description", "");

        iBadgeUpdateListener = (IBadgeUpdateListener) getActivity();
        iBadgeUpdateListener.setBottomTabVisiblity(View.GONE);

    }

    void initToolbar(View frg){
        RelativeLayout rlBack = frg.findViewById(R.id.toolbar_back);
        TextView txvTitle = frg.findViewById(R.id.toolbar_title);
        txvTitle.setText(courseName);

        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getActivity().getSupportFragmentManager().popBackStack();
            }
        });
    }
    void bindViews(View frg) {
        webView = frg.findViewById(R.id.webview);
        txvName = frg.findViewById(R.id.frg_video_details_txv_name);
        btnBack = frg.findViewById(R.id.frg_video_detail_btn_back);
        btnNext = frg.findViewById(R.id.frg_video_detail_btn_next);

        txvName.setText(title);

        btnNext.setOnClickListener(this);
        btnBack.setOnClickListener(this);

       if(videoLink!=null&&!videoLink.equalsIgnoreCase(""))
           loadWebViewData(webView,videoLink);


    }

    private void initializeYoutubePlayer(View frg) {
        YouTubePlayerView youTubePlayerView = frg.findViewById(R.id.youtube_player_view);
        getLifecycle().addObserver(youTubePlayerView);

        youTubePlayerView.addYouTubePlayerListener(new AbstractYouTubePlayerListener() {
            @Override
            public void onReady(@NonNull YouTubePlayer youTubePlayer) {
                mYouTubePlayer = youTubePlayer;
                if (mYouTubePlayer != null) {
                    if (videoLink != null && videoLink.length() > 0) {
                        mYouTubePlayer.loadVideo(videoLink, 0);
                    }
                }

            }
        });

//        YoutubePlayerFragment myFragment = YoutubePlayerFragment.newInstance("video_id");
//        getActivity().getSupportFragmentManager().beginTransaction().replace(R.id.act_youtube_content_frg, myFragment).commit();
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


    private void navToViewQuizFragment(Bundle args) {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new ViewQuizFragment();
        frgSignIn.setArguments(args);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_ViewQuizFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_ViewQuizFragment);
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
            case R.id.frg_video_detail_btn_back:
                if (getActivity() != null)
                    getActivity().getSupportFragmentManager().popBackStack();
                break;
            case R.id.frg_video_detail_btn_next:
                Bundle bundle = new Bundle();
                bundle.putString("key_video_detail_id", courseId);
                navToViewQuizFragment(bundle);
                break;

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

