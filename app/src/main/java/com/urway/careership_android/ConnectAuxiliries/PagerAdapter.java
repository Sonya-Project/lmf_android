package com.urway.careership_android.ConnectAuxiliries;

import android.content.Context;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.urway.careership_android.HomeAuxiliries.HomeFragment;

public class PagerAdapter extends FragmentPagerAdapter {
    private Context myContext;
    int totalTabs;
    String type;
    boolean isMentorMenteeApproved;
    public PagerAdapter(Context context, FragmentManager fm, int totalTabs, String _type,boolean _isMentorMenteeApproved ) {
        super(fm);
        myContext = context;
        this.totalTabs = totalTabs;
        this.type = _type;
        this.isMentorMenteeApproved =_isMentorMenteeApproved;
    }
    // this is for fragment tabs
    @Override
    public Fragment getItem(int position) {
        switch (position) {
            case 0:
                ExploreFragment homeFragment = new ExploreFragment();
                return homeFragment;
            case 1:
                if(isMentorMenteeApproved){
                    YourMentorFragment homeFragment1 = new YourMentorFragment();
                    return homeFragment1;
                }else {
                    if(type.equalsIgnoreCase("mentor")){
                        MenteeRequestsFragment homeFragment1 = new MenteeRequestsFragment();
                        return homeFragment1;
                    }else {
                        FindMentorFragment homeFragment1 = new FindMentorFragment();
                        return homeFragment1;
                    }
                }

            case 2:
                if(isMentorMenteeApproved){

                }else {
                    if(type.equalsIgnoreCase("mentor")){
                    }else {
                        YourRequestsFragment homeFragment2 = new YourRequestsFragment();
                        return homeFragment2;
                    }
                }

            default:
                return null;
        }
    }
    // this counts total number of tabs
    @Override
    public int getCount() {
        return totalTabs;
    }
}