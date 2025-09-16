package com.urway.careership_android.HomeAuxiliries;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;


import com.bumptech.glide.Glide;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.HomeAuxiliries.WebServices.DModel_InterestTags;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;

import java.util.ArrayList;

public class InterestTagsAdapter extends RecyclerView.Adapter<InterestTagsAdapter.MyViewHolder> {

    private IAdapterCallback iAdapterCallback;

    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<DModel_InterestTags> mData;
    int mViewWidth;

    public InterestTagsAdapter(final IAdapterCallback iAdapterCallback, Context _context, ArrayList<DModel_InterestTags> _myData) {

        this.iAdapterCallback = iAdapterCallback;

        this.inflater = LayoutInflater.from(_context);
        this.mContext = _context;
        this.mData = _myData;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = inflater.inflate(R.layout.list_item_interests, parent, false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, @SuppressLint("RecyclerView") final int position) {

//        holder.txvTitle.setText("Dependent " + String.valueOf(position + 1) + " age");

        holder.txvLabel.setText(mData.get(position).getName());

        Log.d("LOG_C", "onBindViewHolder: "+AppConfig.getInstance().getBaseUrlImage()+mData.get(position).getImage());

        if(mData.get(position).getImage()!= null && mData.get(position).getImage().length()>0){
           /* Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+mData.get(position).getImage()))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+mData.get(position).getImage()))
                    .placeholder(R.drawable.ic_user_placholder)
                    .into(holder.imvLabel);*/

            Glide.with(mContext).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() +mData.get(position).getImage()))
                    .placeholder(R.drawable.image_placeholder).into(holder.imvLabel);
            holder.imvLabel.setVisibility(View.VISIBLE);
        }else {
            holder.imvLabel.setVisibility(View.GONE);
        }



        if(mData.get(position).isSelected()){
            holder.llParentCntnr.setBackgroundResource(R.drawable.shp_rect_rounded_blue_medium);
            holder.txvLabel.setTextColor(mContext.getResources().getColor(R.color.white));
//            holder.imvLabel.setColorFilter(ContextCompat.getColor(mContext, R.color.white));

        }else {
            holder.llParentCntnr.setBackgroundResource(R.drawable.shp_rounded_white_yellow_border);
            holder.txvLabel.setTextColor(mContext.getResources().getColor(R.color.black));
//            holder.imvLabel.setColorFilter(ContextCompat.getColor(mContext, R.color.black));

        }

        holder.llParentCntnr.setOnClickListener(new View.OnClickListener() {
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

        private LinearLayout llParentCntnr;
        private ImageView imvLabel;
        private TextView txvLabel;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            llParentCntnr = itemView.findViewById(R.id.lisitem_ineterest_ll_parent_cntnr);
            txvLabel = itemView.findViewById(R.id.lisitem_ineterest_txv_label);
            imvLabel = itemView.findViewById(R.id.lisitem_ineterest_imv_image);


        }
    }
}
