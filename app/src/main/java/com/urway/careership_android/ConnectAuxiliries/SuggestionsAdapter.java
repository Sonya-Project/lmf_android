package com.urway.careership_android.ConnectAuxiliries;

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
import com.urway.careership_android.HomeAuxiliries.DModel_Courses;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.CircleImageView;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.RoundedCornerImageView;

import java.util.ArrayList;

public class SuggestionsAdapter extends BaseAdapter {

    private IAdapterCallback iAdapterCallback;

    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<DModelSuggestions> mData;
    int mViewWidth;

    public SuggestionsAdapter(final IAdapterCallback iAdapterCallback, Context _context, ArrayList<DModelSuggestions> _myData) {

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
            convertView = inflater.inflate(R.layout.list_item_connect, null);
            holder = new Holder();

            holder.rlParentCntnr = convertView.findViewById(R.id.listitem_connect_ll_parent);
            holder.imvImage = convertView.findViewById(R.id.listitem_connect_imv_image);
            holder.txvName = convertView.findViewById(R.id.listitem_connect_txv_name);
            holder.txvDesc = convertView.findViewById(R.id.listitem_events_txv_desc);
            holder.txvRole = convertView.findViewById(R.id.listitem_connect_txv_role);
            holder.txvSchool = convertView.findViewById(R.id.listitem_connect_txv_school);

            convertView.setTag(holder);
        } else {
            holder = (Holder) convertView.getTag();
        }

        holder.txvName.setText(mData.get(position).getName());
        holder.txvDesc.setText(mData.get(position).getDescriptions());
        if(mData.get(position).getRole() == null || mData.get(position).getRole().equalsIgnoreCase("null")){
            holder.txvRole.setText("--");
        }else
        holder.txvRole.setText(mData.get(position).getRole());
        holder.txvSchool.setText(mData.get(position).getSchool());


        if(mData.get(position).getImage()!=null &&
        mData.get(position).getImage().length()>0){
        /*    Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+mData.get(position).getImage()))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+mData.get(position).getImage()))
                    .into(holder.imvImage);*/

            Glide.with(mContext).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage()))
                    .placeholder(R.drawable.image_placeholder).into(holder.imvImage);
        }else {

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
      CircleImageView imvImage;
      TextView txvName, txvDesc, txvRole, txvSchool;


    }

}
