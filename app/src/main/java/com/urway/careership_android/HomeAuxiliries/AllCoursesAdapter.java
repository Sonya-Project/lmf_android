package com.urway.careership_android.HomeAuxiliries;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;

import java.util.ArrayList;

public class AllCoursesAdapter extends BaseAdapter {

    private IAdapterCallback iAdapterCallback;

    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<DModel_Courses> mData;
    int mViewWidth;

    public AllCoursesAdapter(final IAdapterCallback iAdapterCallback, Context _context, ArrayList<DModel_Courses> _myData) {

        this.iAdapterCallback = iAdapterCallback;

        this.inflater = LayoutInflater.from(_context);
        this.mContext = _context;
        this.mData = _myData;
    }

    @Override
    public int getCount() {
        return mData.size();
    }

    @Override
    public Object getItem(int position) {
        return position;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {

        final Holder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.listitem_all_courses, null);
            holder = new Holder();
            holder.rlParentCntnr = convertView.findViewById(R.id.lisitem_courses_rl_parent);
            holder.imvImage = convertView.findViewById(R.id.lisitem_courses_imv_course);
            holder.txvLabel = convertView.findViewById(R.id.lisitem_courses_txv_category);
            holder.txvDescription = convertView.findViewById(R.id.lisitem_courses_txv_name);
            holder.txvDuration = convertView.findViewById(R.id.lisitem_courses_txv_duration);

            convertView.setTag(holder);
        } else {
            holder = (Holder) convertView.getTag();
        }

        holder.txvLabel.setText(mData.get(position).getName());
        holder.txvDescription.setText(mData.get(position).getDescription());
        if (mData.get(position).getTime() != null &&
                mData.get(position).getTime().length() > 0) {
            holder.txvDuration.setText(mData.get(position).getTime());
            holder.txvDuration.setVisibility(View.VISIBLE);
        } else {
            holder.txvDuration.setVisibility(View.GONE);
        }

        Log.d("LOG_C", "home categories images: " + AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage());

        if (mData.get(position).getImage() != null &&
                mData.get(position).getImage().length() > 0) {
           /* Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage()))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage()))
                    .placeholder(R.drawable.image_placeholder)
                    .into(holder.imvImage);*/

            Glide.with(mContext).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() +mData.get(position).getImage()))
                    .placeholder(R.drawable.image_placeholder).into(holder.imvImage);
        } else {

        }

        holder.rlParentCntnr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                iAdapterCallback.onAdapterEventFired(IAdapterCallback.EVENT_A, position);
            }
        });


        return convertView;
    }

    public class Holder {
        private LinearLayout rlParentCntnr;
        ImageView imvImage;
        TextView txvLabel, txvDescription, txvDuration;
    }

}
