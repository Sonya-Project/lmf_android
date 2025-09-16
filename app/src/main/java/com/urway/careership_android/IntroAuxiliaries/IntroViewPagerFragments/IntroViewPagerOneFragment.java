package com.urway.careership_android.IntroAuxiliaries.IntroViewPagerFragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.urway.careership_android.R;


/**
 * Created by Muhammad Danish(danish.andpercent@gmail.com) on 16/12/2019.
 */
public class IntroViewPagerOneFragment extends Fragment {

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_intro_viewpgr_one, container, false);
        return frg;
    }
}
