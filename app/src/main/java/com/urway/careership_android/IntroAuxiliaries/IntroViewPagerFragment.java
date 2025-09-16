package com.urway.careership_android.IntroAuxiliaries;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.ViewPager;

import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;
import com.urway.careership_android.HomeAuxiliries.InterestTagsFragment;
import com.urway.careership_android.HomeAuxiliries.PersonalInformationFragment;
import com.urway.careership_android.HomeAuxiliries.VerifyIdentityFragment;
import com.urway.careership_android.IntroActivity;
import com.urway.careership_android.IntroAuxiliaries.IntroViewPagerFragments.ViewPagerAdapter;
import com.urway.careership_android.MainActivity;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.IBadgeUpdateListener;

import java.io.File;


/**
 * Created by Muhammad Danish(danish.andpercent@gmail.com) on 16/12/2019.
 */
public class IntroViewPagerFragment extends Fragment implements View.OnClickListener {
    private ViewPager viewPager;
    private RelativeLayout rlBack;
    private DotsIndicator circlePageIndicator;
    private Button rlNext;
    private Button btnContinuePhone, btnContinueEmail;
    private IBadgeUpdateListener iBadgeIntroUpdateListener;
    private TextView txvSkipTour, txvSteps;
    ProgressBar progressBar;
    int mViewpagerPosition = 0;

    ViewPagerAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_intro_viewpager, container, false);
        init();
        bindViews(frg);
        setViewPager();
        return frg;
    }

    void init() {

        try {
            iBadgeIntroUpdateListener = (IBadgeUpdateListener) getActivity();
            iBadgeIntroUpdateListener.setToolbarVisiblity(View.GONE);
        } catch (Exception e) {

        }
    }

    void bindViews(View frg) {
//        progressBar = frg.findViewById(R.id.progressBar);
        viewPager = frg.findViewById(R.id.frg_intro_viewpager);
        circlePageIndicator = (DotsIndicator) frg.findViewById(R.id.dots_indicator);
        txvSkipTour = frg.findViewById(R.id.frg_onrto_viewpgr_txv_skiptour);
        txvSteps = frg.findViewById(R.id.frg_intro_viewapger_txv_steps);
        rlBack = frg.findViewById(R.id.frg_intro_viewpager_rl_back);
        rlNext = frg.findViewById(R.id.frg_interests_btn_next);

        txvSkipTour.setOnClickListener(this);
        rlNext.setOnClickListener(this);
        rlBack.setOnClickListener(this);
    }

    public void setViewPager() {
        adapter = new ViewPagerAdapter(getFragmentManager());
        adapter.addFrag(new InterestTagsFragment());
        adapter.addFrag(new PersonalInformationFragment());
        adapter.addFrag(new VerifyIdentityFragment());

        viewPager.setAdapter(adapter);
        circlePageIndicator.setViewPager(viewPager);
//        circlePageIndicator.attachTo(viewPager);

        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                mViewpagerPosition = position;

                txvSteps.setText("Step " + (position + 1) + "/3");

                if (position == 1) {
                    rlBack.setVisibility(View.VISIBLE);
                } else if (position == 2) {
                    rlBack.setVisibility(View.VISIBLE);
                } else if (position == 0) {
                    rlBack.setVisibility(View.INVISIBLE);

//                    FragmentManager fm = getActivity().getSupportFragmentManager();


                }

//                if (position == 0) {
//                    rlNext.setBackgroundResource(R.drawable.shp_circle_red);
//                    animateProgressbar(30);
//                } else if (position == 1) {
//                    rlNext.setBackgroundResource(R.drawable.shp_circle_yellow);
//                    animateProgressbar(60);
//                } else if (position == 2) {
//                    rlNext.setBackgroundResource(R.drawable.shp_circle_blue);
//                    animateProgressbar(100);
//                }

//                if (position == 2) {
//                    final Handler handler = new Handler();
//                    handler.postDelayed(new Runnable() {
//                        @Override
//                        public void run() {
//                            //Do something after 100ms
//                            navToWellcomeFragment();
//                        }
//                    }, 2000);
//                }

            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
    }

    void animateProgressbar(int progress) {

//        ObjectAnimator animation = ObjectAnimator.ofInt(progressBar, "progress", progress, 100); // see this max value coming back here, we animate towards that value
//        animation.setDuration(1000); // in milliseconds
//        animation.setInterpolator(new DecelerateInterpolator());
//        animation.start();
//        progressBar.setProgress(progress, true);
    }


    private void navToWellcomeFragment() {

        if (getActivity() != null) {
            ((IntroActivity) getActivity()).clearMyBackStack();
        }
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new SignInNewFragment();
        ft.add(R.id.act_intro_content_frg, frgSignIn, AppConstt.FragTag.FN_SignInFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_SignInFragment);
        ft.hide(this);
        ft.commit();
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.frg_onrto_viewpgr_txv_skiptour:
                navToWellcomeFragment();
                break;
            case R.id.frg_intro_viewpager_rl_back:
                if (mViewpagerPosition == 1) {
                    viewPager.setCurrentItem(0, true);

                } else if (mViewpagerPosition == 2) {
                    viewPager.setCurrentItem(1, true);

                }
                break;
            case R.id.frg_interests_btn_next:
                if (mViewpagerPosition == 0) {
                    Fragment fragment = adapter.mFragmentList.get(0);
                    if (fragment != null && fragment instanceof InterestTagsFragment) {
                        boolean isValidated = ((InterestTagsFragment) fragment).callAddTags();
                        if (isValidated) {
                            viewPager.setCurrentItem(1, true);
                        }
                    }
                } else if (mViewpagerPosition == 1) {
                    viewPager.setCurrentItem(2, true);

                    Fragment fragment = adapter.mFragmentList.get(1);
                    if (fragment != null && fragment instanceof PersonalInformationFragment) {
                        ((PersonalInformationFragment) fragment).requestUpdateProfile();
                        viewPager.setCurrentItem(2, true);
                    }

                } else if (mViewpagerPosition == 2) {

                    Fragment fragment = adapter.mFragmentList.get(2);
                    if (fragment != null && fragment instanceof VerifyIdentityFragment) {
                        ((VerifyIdentityFragment) fragment).requestAddPoseImage();

                    }

                }
                break;
//            case R.id.frg_intro_viewpager_rl_next:
//                if(mViewpagerPosition == 2){
//                    navToWellcomeFragment();
//                }else {
//                    viewPager.setCurrentItem(mViewpagerPosition +1);
//                }
//                break;
            default:
                break;
        }
    }

    public void updateImage(Uri uri, File file){

        Log.d("LOG_C", "updateImage 1 called");

        Fragment fragment = adapter.mFragmentList.get(2);
        if (fragment != null && fragment instanceof VerifyIdentityFragment) {
            ((VerifyIdentityFragment) fragment).updateImage(uri, file);
        }
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!isHidden()) {
            try {
                iBadgeIntroUpdateListener.setToolbarVisiblity(View.GONE);
            } catch (Exception e) {

            }
        }
    }
}
