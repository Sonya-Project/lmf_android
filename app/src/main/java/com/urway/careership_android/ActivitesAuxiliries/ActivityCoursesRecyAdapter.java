package com.urway.careership_android.ActivitesAuxiliries;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.HomeAuxiliries.DModel_Events;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.RoundedCornerImageView;

import java.util.ArrayList;

public class ActivityCoursesRecyAdapter extends RecyclerView.Adapter<ActivityCoursesRecyAdapter.MyViewHolder> {

    private IAdapterCallback iAdapterCallback;

    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<DModel_ActivityCourses> mData;
    int mViewWidth;

    public ActivityCoursesRecyAdapter(final IAdapterCallback iAdapterCallback, Context _context, ArrayList<DModel_ActivityCourses> _myData) {

        this.iAdapterCallback = iAdapterCallback;

        this.inflater = LayoutInflater.from(_context);
        this.mContext = _context;
        this.mData = _myData;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = inflater.inflate(R.layout.listitem_activity_courses, parent, false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, @SuppressLint("RecyclerView") final int position) {

//        holder.txvTitle.setText("Dependent " + String.valueOf(position + 1) + " age");
        holder.txvLabel.setText(mData.get(position).getName());
        holder.txvDescription.setText(mData.get(position).getDescription());
        holder.txvProgress.setText("Progress "+mData.get(position).getProgress()+"%");


        Log.d("LOG_C", "home categories images: " + AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage());

        if (mData.get(position).getImage() != null &&
                mData.get(position).getImage().length() > 0) {
        /*    Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage()))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage()))
                    .into(holder.imvImage);*/
            Glide.with(mContext).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage()))
                    .placeholder(R.drawable.ic_user_placholder).into(holder.imvImage);
        } else {

            holder.imvImage.setImageResource(R.drawable.shp_rect_rounded_grey_medium);
        }

        holder.progressBar.setProgress(mData.get(position).getPercentage());

        holder.rlParentCntnr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                iAdapterCallback.onAdapterEventFired(IAdapterCallback.EVENT_A, position);
            }
        });


    }

    @Override
    public int getItemCount() {
        return mData.size();
    }


    // class to hold a reference to each item of RecyclerView
    class MyViewHolder extends RecyclerView.ViewHolder {

        private LinearLayout rlParentCntnr;
        RoundedCornerImageView imvImage;
        TextView txvLabel, txvDescription, txvProgress;
        ProgressBar progressBar;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            rlParentCntnr = itemView.findViewById(R.id.listitem_activities_courses_ll_parent);
            imvImage = itemView.findViewById(R.id.listitem_activities_courses_imv_image);
            txvLabel = itemView.findViewById(R.id.listitem_activities_courses_txv_name);
            txvDescription = itemView.findViewById(R.id.listitem_activities_courses_txv_desc);
            txvProgress = itemView.findViewById(R.id.listitem_activities_courses_txv_progress);
            progressBar = itemView.findViewById(R.id.listitem_activities_courses_progressbar);

//            imvImage.se


        }
    }
}
