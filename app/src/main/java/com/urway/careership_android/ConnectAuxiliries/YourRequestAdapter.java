package com.urway.careership_android.ConnectAuxiliries;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.WebServices.Connect_WebHit_Get_viewMyMentee;
import com.urway.careership_android.LiveFeeds.DModel_Connections;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.CircleImageView;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;

import java.util.ArrayList;

public class YourRequestAdapter extends BaseAdapter {

    private IAdapterCallback iAdapterCallback;

    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<DModelRequests> mData;

    private boolean isHideChat = false;
    int mViewWidth;

    public YourRequestAdapter(final IAdapterCallback iAdapterCallback, Context _context, ArrayList<DModelRequests> _myData, boolean _isHideChat) {

        this.iAdapterCallback = iAdapterCallback;

        this.inflater = LayoutInflater.from(_context);
        this.mContext = _context;
        this.mData = _myData;
        this.isHideChat = _isHideChat;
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
            convertView = inflater.inflate(R.layout.list_item_your_requests, null);
            holder = new Holder();

            holder.imvImage = convertView.findViewById(R.id.lay_connect_mentor_imv_user);
            holder.txvName = convertView.findViewById(R.id.lay_connect_mentor_txv_user_name);
            holder.txvDesc = convertView.findViewById(R.id.lay_connect_mentor_txv_user_desc);
            holder.btnStatus = convertView.findViewById(R.id.list_item_your_requests_btn_status);
            holder.btnOtherStatus = convertView.findViewById(R.id.list_item_your_requests_btn_other_status);

            convertView.setTag(holder);
        } else {
            holder = (Holder) convertView.getTag();
        }

        holder.txvName.setText(mData.get(position).getName());
        if (mData.get(position).getDescription() != null) {
            holder.txvDesc.setText(mData.get(position).getDescription());
        } else {
            holder.txvDesc.setText("--");
        }

        if(mData.get(position).getStatus().equals("pending")){
            holder.btnStatus.setVisibility(View.VISIBLE);
            holder.btnOtherStatus.setVisibility(View.GONE);
        }else if(mData.get(position).getStatus().equals("approve")) {
            holder.btnStatus.setVisibility(View.GONE);
            holder.btnOtherStatus.setVisibility(View.VISIBLE);
            holder.btnOtherStatus.setText("Accepted");
        }else {
            holder.btnStatus.setVisibility(View.GONE);
            holder.btnOtherStatus.setVisibility(View.VISIBLE);
            holder.btnOtherStatus.setText("Rejected");
        }


//        holder.txvSchool.setText(mData.get(position).getSchool());


        if (mData.get(position).getImage() != null &&
                mData.get(position).getImage().length() > 0) {
         /*   Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage()))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage()))
                    .placeholder(R.drawable.shp_circle_gray_gradient)
                    .into(holder.imvImage);*/
            Glide.with(mContext).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() +mData.get(position).getImage()))
                    .placeholder(R.drawable.shp_circle_gray_gradient).into(holder.imvImage);
        } else {

        }


        holder.btnStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                iAdapterCallback.onAdapterEventFired(IAdapterCallback.EVENT_B, position);
            }
        });


        return convertView;
    }

    public class Holder {
        private LinearLayout rlParentCntnr;
        CircleImageView imvImage;
        Button btnStatus, btnOtherStatus;
        TextView txvName, txvDesc, txvRole, txvSchool;


    }

}
