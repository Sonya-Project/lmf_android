package com.urway.careership_android.Utils;


import android.app.Dialog;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;


import java.util.ArrayList;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.bumptech.glide.Glide;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.R;


/**
 * Created by bilalahmed on 08/12/2016.
 * bilalahmed.cs@live.com
 */

public class PreviewDialog extends Dialog implements View.OnClickListener {

    ImageView imvCancell;

    private ViewPager vwPager;


    private static Context mContext;

    public PreviewDialog(Context _context, ArrayList<String> lstImages, boolean isFile) {// Set your theme here
        super(_context, R.style.AppTheme);

        // This is the layout XML file that describes your Dialog layout
        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        this.setContentView(R.layout.dialog_preview);
        getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT);
        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
        getWindow().setBackgroundDrawable(new ColorDrawable(getContext().getResources().getColor(R.color.thm_gray_light)));

        this.mContext = _context;

        vwPager = (ViewPager) findViewById(R.id.dlg_preview_pgr);
//        tabStrip = (CirclePageIndicator) findViewById(R.id.dlg_preview_pgr_tbstrip);
//        tabStrip.setFillColor(Color.WHITE);
//        tabStrip.setPageColor(Color.GRAY);
//        tabStrip.setStrokeWidth(0);
//
//        if (lstImages.size() > 1)
//            tabStrip.setVisibility(View.VISIBLE);
//        else
//            tabStrip.setVisibility(View.GONE);

        imvCancell = (ImageView) findViewById(R.id.dlg_preview_imv_cancell);
        imvCancell.setOnClickListener(this);

        // Initialize the ViewPager and set an adapter
        vwPager.setAdapter(new TouchImageAdapter(lstImages, isFile));//new AdDetailsPagerAdapter(mContext, lstAdThumbnails));
        // Bind the tabs to the ViewPager
//        tabStrip.setViewPager(vwPager);

        vwPager.setCurrentItem(0);
    }

    @Override
    public void onClick(View v) {

        switch (v.getId()) {
            case R.id.dlg_preview_imv_cancell:
                PreviewDialog.this.dismiss();
                break;

            default:
                break;
        }
    }


    static class TouchImageAdapter extends PagerAdapter {

        ArrayList<String> lstAdThumbnails;
        boolean isFile;

        TouchImageAdapter(ArrayList<String> lstImages, boolean _isFile) {
            this.lstAdThumbnails = lstImages;
            this.isFile = _isFile;
        }

//        private static int[] images = {R.drawable.tmp_sample_ad, R.drawable.tmp_sample_ad, R.drawable.tmp_sample_ad};

        @Override
        public int getCount() {
            return lstAdThumbnails.size();
        }

        @Override
        public View instantiateItem(ViewGroup container, int position) {
            TouchImageView img = new TouchImageView(container.getContext());

            if (isFile) {
                img.setImageBitmap(BitmapFactory.decodeFile(lstAdThumbnails.get(0)));
            } else
              /*  Picasso.get()
                        .load(FileUtil.getRightAngleImage(lstAdThumbnails.get(position)))
                        .rotate(FileUtil.getCameraPhotoOrientation(lstAdThumbnails.get(position)))
//                        .placeholder(R.drawable.icn_plchldr_thumbnail)
                        .into(img);*/

            Glide.with(mContext).load(FileUtil.getRightAngleImage(lstAdThumbnails.get(position)))
                    //.placeholder(R.drawable.ic_user_placholder)
                    .into(img);

//            img.setImageResource(images[position]);

            container.addView(img, ViewPager.LayoutParams.MATCH_PARENT, ViewPager.LayoutParams.MATCH_PARENT);
            return img;
        }

        @Override
        public void destroyItem(ViewGroup container, int position, Object object) {
            container.removeView((View) object);
        }

        @Override
        public boolean isViewFromObject(View view, Object object) {
            return view == object;
        }

    }
}