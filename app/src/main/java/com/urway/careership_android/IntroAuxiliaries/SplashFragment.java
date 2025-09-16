package com.urway.careership_android.IntroAuxiliaries;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.urway.careership_android.AppConfig;
import com.urway.careership_android.IntroActivity;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;


/**
 * Created by bilalahmed on 04/05/2018.
 * bilalahmed.cs@live.com
 */

public class SplashFragment extends Fragment implements View.OnClickListener {

    public static int notificationId = AppConstt.Notifications.TYPE_NIL;
    public static int orderId = AppConstt.Notifications.TYPE_NIL;

    private final int DURATION_SPLASH = 1500;

    public SplashFragment() {
    }

    private LinearLayout llButtons, llLogin, llSignup, llEng, llArbc;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_splash, container, false);

        //Set essential global variables
        AppConfig.getInstance().isCommingFromSplash = true;

        TextView txv = (TextView) frg.findViewById(R.id.frg_splsh_txv_gettypeface);
        llButtons = frg.findViewById(R.id.frg_splash_ll_buttons);
        LinearLayout llSignin = frg.findViewById(R.id.frg_splash_ll_login);
        LinearLayout llSignup = frg.findViewById(R.id.frg_splash_ll_signup);
        llSignin.setOnClickListener(this);
        llSignup.setOnClickListener(this);
//        txv.setVisibility(View.GONE);
        AppConfig.getInstance().tfAppDefault = txv.getTypeface();

//        AppConfig.getInstance().mCart = new DModelCart();
//        AppConfig.getInstance().saveCartData();
//        Log.d("CART_DATA",AppConfig.getInstance().mCart.toString());


        if (!AppConfig.getInstance().loadIsRevised()) {
            AppConfig.getInstance().deleteUserData();
            AppConfig.getInstance().saveIsRevised(true);
        }

        launchSignIn();
        return frg;
    }

    private void launchSignIn() {
        // Timer to run splash screen for 0.5 SECONDS
        final Thread timer = new Thread() {
            @Override
            public void run() {
                try {
                    sleep(DURATION_SPLASH);

                    AppConfig.getInstance().loadUserProfile();
                    if (getActivity() != null)
                        getActivity().runOnUiThread(new Runnable() {
                            public void run() {
                                if (AppConfig.getInstance().mUser.isLoggedIn) {
                                    ((IntroActivity)getActivity()).navToMain();
                                } else {
                                    //New user
//                                    navToIntroViewPagerFragment();
                                    llButtons.setVisibility(View.VISIBLE);
                                }
                            }
                        });
                } catch (InterruptedException e) {
                    e.printStackTrace();
//                    getActivity().finish();
                }
            }
        };
        timer.start();
    }




    private void navToIntroViewPagerFragment() {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_left, R.anim.exit_to_right,
                R.anim.enter_from_right, R.anim.exit_to_left);
        Fragment frgSignIn = new IntroViewPagerFragment();
        ft.replace(R.id.act_intro_content_frg, frgSignIn, AppConstt.FragTag.FN_IntroViewPagerFragment);
//        ft.addToBackStack(AppConstt.FragTag.FN_SignInFragment);
        ft.commit();
    }
    private void navToSigninScreen() {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new SignInNewFragment();
        ft.replace(R.id.act_intro_content_frg, frgSignIn, AppConstt.FragTag.FN_SignInFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_SignInFragment);
        ft.commit();
    }
    private void navToSignupScreen() {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new SignupFragment();
        ft.replace(R.id.act_intro_content_frg, frgSignIn, AppConstt.FragTag.FN_SignUpFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_SignInFragment);
        ft.commit();
    }




    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.frg_splash_ll_login:
                navToSigninScreen();

                break;
            case R.id.frg_splash_ll_signup:
                navToSignupScreen();
                break;
            default:
                break;


        }
    }
}



