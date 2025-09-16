package com.urway.careership_android.MoreAuxiliaries;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.DModel_MentorForm;
import com.urway.careership_android.ConnectAuxiliries.MentorProfileFragment;
import com.urway.careership_android.ConnectAuxiliries.MentoringProgramOneFragment;
import com.urway.careership_android.MainActivity;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;

public class WebviewFragment extends Fragment implements View.OnClickListener {

    WebView mWebView;
    private WebViewClient mClient;

    String mUrl ="";


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_webview, container, false);
        init();
        bindViews(frg);


        return frg;
    }

    void init() {

        Bundle bundle = this.getArguments();
        if(bundle!=null){
            mUrl = bundle.getString("key_url", "");
        }

        ((MainActivity)getContext()).setBottomTabVisiblity(View.GONE);

    }

    void bindViews(View frg) {
        mWebView = frg.findViewById(R.id.frg_webview_webview);

        mWebView.clearHistory();
        mWebView.clearCache(true);
        mWebView.getSettings().setBuiltInZoomControls(true);
//        mWebView.getSettings().setDomStorageEnabled(true);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
//        webView.getSettings().setCacheMode(2);
        mWebView.getSettings().setJavaScriptEnabled(true);
        mWebView.getSettings().setSupportMultipleWindows(true);
        mWebView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
//        mWebView.getSettings().setDatabaseEnabled(true);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(mWebView, true);
        }
        mWebView.getSettings().setSupportZoom(true);
        mWebView.getSettings().setUseWideViewPort(false);
        mWebView.getSettings().setLoadWithOverviewMode(true);
//        mWebView.addJavascriptInterface(new MyJavaScriptInterface(), "HTMLOUT");


        mClient = new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                dismissProgDialog();

                if(url.contains("cancelled")){
                    getActivity().getSupportFragmentManager().popBackStack();
//                    if(getContext()!=null){
//                        ((MainActivity)getContext()).setFirstFragment();
//                    }else {
//                        if(getActivity()!=null){
//                            ((MainActivity)getContext()).setFirstFragment();
//                        }
//                    }
                    CustomToast.showToastMessage(getActivity(), "Request cancelled",
                            Toast.LENGTH_LONG);

                }else if(url.contains("success")){

                    if(getContext()!=null){
                        ((MainActivity)getContext()).setFirstFragment();
                    }else {
                        if(getActivity()!=null){
                            ((MainActivity)getContext()).setFirstFragment();
                        }
                    }
                    CustomToast.showToastMessage(getActivity(), "Your subscription request has been sent successfully",
                            Toast.LENGTH_LONG);
                }

                Log.d("LOG_C", "onPageFinished: "+url);
                /* This call inject JavaScript into the page which just finished loading. */
//                mWebView.loadUrl("javascript:window.HTMLOUT.processHTML('<head>'+document.getElementsByTagName('html')[0].innerHTML+'</head>');");
            }
        };
        mWebView.setWebViewClient(mClient);
        showProgDialog();
        mWebView.loadUrl(mUrl);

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

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if(!isHidden()){
            ((MainActivity)getContext()).setBottomTabVisiblity(View.GONE);
        }
    }
}
