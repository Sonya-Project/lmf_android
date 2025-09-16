package com.urway.careership_android.MoreAuxiliaries;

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
import com.urway.careership_android.LiveFeeds.DModel_Connections;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.CircleImageView;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;

import java.util.ArrayList;

public class CommunityAdapter extends BaseAdapter {

    private IAdapterCallback iAdapterCallback;

    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<DModel_Connections> mData;

    private  boolean isHideChat = false;
    int mViewWidth;

    public CommunityAdapter(final IAdapterCallback iAdapterCallback, Context _context, ArrayList<DModel_Connections> _myData, boolean _isHideChat) {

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
            convertView = inflater.inflate(R.layout.list_item_community_user, null);
            holder = new Holder();

            holder.rlParentCntnr = convertView.findViewById(R.id.listitem_connect_ll_parent);
            holder.imvImage = convertView.findViewById(R.id.listitem_connect_imv_image);
            holder.txvName = convertView.findViewById(R.id.listitem_connect_txv_name);
            holder.txvDesc = convertView.findViewById(R.id.listitem_connect_txv_role);
            holder.txvStatus = convertView.findViewById(R.id.listitem_connect_ll_status);
            holder.llChat = convertView.findViewById(R.id.listitem_connect_ll_chat);
            holder.llConnect = convertView.findViewById(R.id.listitem_connect_ll_connect);

            convertView.setTag(holder);
        } else {
            holder = (Holder) convertView.getTag();
        }

        holder.txvName.setText(mData.get(position).getName());
        if(mData.get(position).getDescription()!=null){
            holder.txvDesc.setText(mData.get(position).getDescription());
        }else {
            holder.txvDesc.setText("--");
        }

        if(mData.get(position).isRequestSent()){



            if(mData.get(position).getStatus().equals("pending")){
                holder.txvStatus.setVisibility(View.VISIBLE);
                holder.txvStatus.setText("Request Sent");
                holder.llChat.setVisibility(View.GONE);
                holder.llConnect.setVisibility(View.GONE);

            }else if(mData.get(position).getStatus().equals("accepted")){

                holder.txvStatus.setVisibility(View.GONE);
                holder.txvStatus.setText("");
                holder.llChat.setVisibility(View.VISIBLE);
                holder.llConnect.setVisibility(View.GONE);

            }else {
                holder.txvStatus.setVisibility(View.VISIBLE);
                holder.txvStatus.setText("Request Rejected");

                holder.llChat.setVisibility(View.GONE);
                holder.llConnect.setVisibility(View.GONE);
            }

        }else {
            holder.txvStatus.setVisibility(View.GONE);
            holder.llChat.setVisibility(View.GONE);
            holder.llConnect.setVisibility(View.VISIBLE);
        }


//        holder.txvSchool.setText(mData.get(position).getSchool());


        if(mData.get(position).getImage()!=null &&
        mData.get(position).getImage().length()>0){
          /*  Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+mData.get(position).getImage()))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+mData.get(position).getImage()))
                    .placeholder(R.drawable.ic_user_placholder)
                    .into(holder.imvImage);*/

            Glide.with(mContext).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() +mData.get(position).getImage()))
                    .placeholder(R.drawable.ic_user_placholder).into(holder.imvImage);
        }else {

        }

        holder.llConnect.setOnClickListener(new View.OnClickListener() {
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
        holder.imvImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                iAdapterCallback.onAdapterEventFired(IAdapterCallback.EVENT_C, position);
            }
        });



        return convertView;
    }

    public class Holder {
      private LinearLayout rlParentCntnr;
      CircleImageView imvImage;
      LinearLayout llChat, llConnect;
      TextView txvName, txvDesc, txvStatus, txvSchool;


    }

}
