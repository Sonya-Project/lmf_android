package com.urway.careership_android.ConnectAuxiliries;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.WebServices.Connect_WebHit_Post_viewSuggestedMentors;
import com.urway.careership_android.LiveFeeds.DModel_Connections;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.CircleImageView;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;

import java.util.ArrayList;

public class MentorsAdapter extends BaseAdapter {

    private IAdapterCallback iAdapterCallback;

    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<DModel_Connections> mData;

    private  boolean isHideChat = false;
    int mViewWidth;

    public MentorsAdapter(final IAdapterCallback iAdapterCallback, Context _context, ArrayList<DModel_Connections> _myData, boolean _isHideChat) {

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
            convertView = inflater.inflate(R.layout.list_item_mentor, null);
            holder = new Holder();

            holder.rlParentCntnr = convertView.findViewById(R.id.listitem_connect_ll_parent);
            holder.imvImage = convertView.findViewById(R.id.listitem_connect_imv_image);
            holder.txvName = convertView.findViewById(R.id.listitem_connect_txv_name);
            holder.txvDesc = convertView.findViewById(R.id.listitem_connect_txv_role);
            holder.txvSent = convertView.findViewById(R.id.listitem_connect_txv_req_sent);
            holder.llChat = convertView.findViewById(R.id.listitem_connect_ll_chat);

            convertView.setTag(holder);
        } else {
            holder = (Holder) convertView.getTag();
        }
        if(mData.get(position).getName()!=null){
            holder.txvName.setText(mData.get(position).getName());
        }else {
            holder.txvName.setText("--");
        }
        if(mData.get(position).getDescription()!=null){
            holder.txvDesc.setText(mData.get(position).getDescription());
        }else {
            holder.txvDesc.setText("--");
        }



        if(mData.get(position).getImage()!=null &&
        mData.get(position).getImage().length()>0){
       /*     Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+mData.get(position).getImage()))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+mData.get(position).getImage()))
                    .into(holder.imvImage);*/
            Glide.with(mContext).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage()))
                    .placeholder(R.drawable.image_placeholder).into(holder.imvImage);
        }else {

        }

        if(mData.get(position).isRequestSent()){
            holder.llChat.setVisibility(View.GONE);
            holder.txvSent.setVisibility(View.VISIBLE);
            if(mData.get(position).getStatus().equalsIgnoreCase("pending")){
                holder.txvSent.setText("Request Sent");
            }else if( mData.get(position).getStatus().equalsIgnoreCase("approve")){
                holder.txvSent.setText("Request Accepted");
            }else {
                holder.txvSent.setText("Request Rejected");
            }
        }else {
            holder.llChat.setVisibility(View.VISIBLE);
            holder.txvSent.setVisibility(View.GONE);
        }

        holder.rlParentCntnr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                iAdapterCallback.onAdapterEventFired(IAdapterCallback.EVENT_A, position);
            }
        });
        holder.llChat.setOnClickListener(new View.OnClickListener() {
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
      LinearLayout llChat;
      TextView txvName, txvSent,txvDesc, txvRole, txvSchool;


    }

}
