package com.urway.careership_android.IntroAuxiliaries.IntroViewPagerFragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;


/**
 * Created by Muhammad Danish(danish.andpercent@gmail.com) on 16/12/2019.
 */
public class IntroViewPagerThreeFragment extends Fragment {
    LinearLayout llContainer;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_intro_viewpgr_three, container, false);
        bindViews(frg);
        return frg;
    }

    void bindViews(View frg) {


    }
    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);

        if (isVisibleToUser == true) { }
        else if (isVisibleToUser == false) {  }

    }
}
