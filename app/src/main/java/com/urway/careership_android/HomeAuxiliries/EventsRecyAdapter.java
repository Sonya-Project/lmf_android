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
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;

import java.util.ArrayList;

public class EventsRecyAdapter extends RecyclerView.Adapter<EventsRecyAdapter.MyViewHolder> {

    private IAdapterCallback iAdapterCallback;

    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<DModel_Events> mData;
    int mViewWidth;

    public EventsRecyAdapter(final IAdapterCallback iAdapterCallback, Context _context, ArrayList<DModel_Events> _myData) {

        this.iAdapterCallback = iAdapterCallback;

        this.inflater = LayoutInflater.from(_context);
        this.mContext = _context;
        this.mData = _myData;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = inflater.inflate(R.layout.listitem_events, parent, false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, @SuppressLint("RecyclerView") final int position) {

//        holder.txvTitle.setText("Dependent " + String.valueOf(position + 1) + " age");
        holder.txvLabel.setText(mData.get(position).getName());
        holder.txvDescription.setText(mData.get(position).getDescription());
        holder.txvDate.setText(mData.get(position).getDate());
        holder.txvTime.setText(mData.get(position).getTime());

        Log.d("LOG_C", "home categories images: " + AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage());

        if (mData.get(position).getImage() != null &&
                mData.get(position).getImage().length() > 0) {
    /*        Picasso.get()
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


    }

    @Override
    public int getItemCount() {
        return mData.size();
    }


    // class to hold a reference to each item of RecyclerView
    class MyViewHolder extends RecyclerView.ViewHolder {

        private LinearLayout rlParentCntnr;
        ImageView imvImage;
        TextView txvLabel, txvDescription, txvDate, txvTime;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            rlParentCntnr = itemView.findViewById(R.id.listitem_events_ll_parent);
            imvImage = itemView.findViewById(R.id.listitem_events_imv_image);
            txvLabel = itemView.findViewById(R.id.listitem_events_txv_name);
            txvDescription = itemView.findViewById(R.id.listitem_events_txv_desc);
            txvDate = itemView.findViewById(R.id.listitem_events_txv_date);
            txvTime = itemView.findViewById(R.id.listitem_events_txv_time);


        }
    }
}
