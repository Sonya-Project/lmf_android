package com.urway.careership_android.HomeAuxiliries;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.appbroker.roundedimageview.RoundedImageView;
import com.bumptech.glide.Glide;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.HomeAuxiliries.WebServices.DModel_InterestTags;
import com.urway.careership_android.LiveFeeds.WebServices.Connections_WebHit_GET_getInterestedUserProfile;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class CardStackAdapter extends RecyclerView.Adapter<CardStackAdapter.MyViewHolder> {

    private IAdapterCallback iAdapterCallback;

    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<DModel_CardStack> mData;
    int mViewWidth;

    public CardStackAdapter(final IAdapterCallback iAdapterCallback, Context _context, ArrayList<DModel_CardStack> _myData) {

        this.iAdapterCallback = iAdapterCallback;

        this.inflater = LayoutInflater.from(_context);
        this.mContext = _context;
        this.mData = _myData;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = inflater.inflate(R.layout.list_item_cardstack, parent, false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, @SuppressLint("RecyclerView") final int position) {

//        holder.txvTitle.setText("Dependent " + String.valueOf(position + 1) + " age");
        holder.txvLabel.setText(mData.get(position).getName());

        if (mData.get(position).getLocation() != null)
            holder.txvLocation.setText(mData.get(position).getLocation());
        else
            holder.txvLocation.setText("--");

        if (mData.get(position).getJob() != null)
            holder.txvJob.setText(mData.get(position).getJob());
        else
            holder.txvJob.setText("--");


        Log.d("LOG_C", "card stack: " + AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getName());

        holder.imvImage.setRadius(30);
        holder.imvImage.setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (mData.get(position).getImage() != null &&
                mData.get(position).getImage().length() > 0) {
         /*   Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage()))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage()))
                    .placeholder(R.drawable.shp_rounded_gray_gradient_mini)
                    .into(holder.imvImage);*/
            Glide.with(mContext).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() +mData.get(position).getImage()))
                    .placeholder(R.drawable.image_placeholder).into(holder.imvImage);
        } else {

            holder.imvImage.setBackgroundDrawable(mContext.getDrawable(R.drawable.shp_rounded_gray_gradient_mini));

        }

        holder.btnProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                iAdapterCallback.onAdapterEventFired(IAdapterCallback.EVENT_A, position);
            }
        });


        String interestTags = mData.get(position).getTags();

        if(interestTags!=null && interestTags.length()>0) {
            List<String> tags = Arrays.asList(interestTags.split("\\s*,\\s*"));
            Log.d("LOG_C", "before tags: " + interestTags);
            Log.d("LOG_C", "after tags: " + tags.size());
            ArrayList<DModel_InterestTags> listTags = new ArrayList<>();
            for (int i = 0; i < tags.size(); i++) {
                DModel_InterestTags dModel_interestTags = new DModel_InterestTags();
                dModel_interestTags.setName(tags.get(i));
                dModel_interestTags.setImage("");
                dModel_interestTags.setSelected(true);
                listTags.add(dModel_interestTags);
            }

                InterestTagsAdapter  adapter = new InterestTagsAdapter(new IAdapterCallback() {
                    @Override
                    public void onAdapterEventFired(int eventId, int position) {
                        switch (eventId) {

                        }

                    }
                }, mContext, listTags);

                LinearLayoutManager layoutManager = new LinearLayoutManager(mContext, LinearLayoutManager.HORIZONTAL, false);
                holder.rcvTags.setLayoutManager(layoutManager);
            holder.rcvTags.setAdapter(adapter);

        }

    }

    @Override
    public int getItemCount() {
        return mData.size();
    }


    // class to hold a reference to each item of RecyclerView
    class MyViewHolder extends RecyclerView.ViewHolder {

        private LinearLayout rlParentCntnr;
        RoundedImageView imvImage;

        Button btnProfile;
        RecyclerView rcvTags;
        TextView txvLabel, txvLocation, txvJob, txvDescription, txvDate, txvTime;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

//            rlParentCntnr = itemView.findViewById(R.id.listitem_events_ll_parent);
            imvImage = itemView.findViewById(R.id.list_item_cardstack_imv_user);
            btnProfile = itemView.findViewById(R.id.list_item_cardstack_btn_profile);
            txvLabel = itemView.findViewById(R.id.list_item_cardstack_txv_name);
            txvLocation = itemView.findViewById(R.id.list_item_cardstack_txv_location);
            txvJob = itemView.findViewById(R.id.list_item_cardstack_txv_job);
            rcvTags = itemView.findViewById(R.id.list_item_cardstack_rcv_tags);


        }
    }
}

