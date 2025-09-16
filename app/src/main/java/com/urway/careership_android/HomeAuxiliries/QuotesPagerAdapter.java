package com.urway.careership_android.HomeAuxiliries;

import static com.urway.careership_android.MyApplication.mContext;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.PagerAdapter;

import com.appbroker.roundedimageview.RoundedImageView;
import com.bumptech.glide.Glide;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.FileUtil;

import java.util.ArrayList;

public class QuotesPagerAdapter extends PagerAdapter {
    private Context context;
    private ArrayList<DModel_Categories> items;

    public QuotesPagerAdapter(Context context, ArrayList<DModel_Categories> items) {
        this.context = context;
        this.items = items;
    }

    @Override
    public int getCount() {
        return items.size();
    }

    @Override
    public boolean isViewFromObject(View view, Object object) {
        return view == object;
    }

    @Override
    public Object instantiateItem(ViewGroup container, int position) {
        View view = LayoutInflater.from(context).inflate(R.layout.list_item_qoutes, container, false);

        RoundedImageView imageView = view.findViewById(R.id.list_item_qoutes_imv_image);

        imageView.setRadius(20);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);

        if(items.get(position).getImage()!=null){
       /*     Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+items.get(position).getImage()))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+items.get(position).getImage()))
                    .placeholder(R.drawable.image_placeholder)
                    .into(imageView);*/

            Glide.with(context).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() +items.get(position).getImage()))
                    .placeholder(R.drawable.image_placeholder).into(imageView);
        }else {

        }

        container.addView(view);
        return view;
    }

    @Override
    public void destroyItem(ViewGroup container, int position, Object object) {
        container.removeView((View) object);
    }
}