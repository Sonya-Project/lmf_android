package com.urway.careership_android.ActivitesAuxiliries;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.HomeAuxiliries.DModel_Courses;
import com.urway.careership_android.HomeAuxiliries.WebServices.DModel_RecentlyJoined;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;

import java.util.ArrayList;

public class AttendeesAdapter extends BaseAdapter {

    private IAdapterCallback iAdapterCallback;

    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<DModel_RecentlyJoined> mData;
    int mViewWidth;

    public AttendeesAdapter(final IAdapterCallback iAdapterCallback, Context _context, ArrayList<DModel_RecentlyJoined> _myData) {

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
            convertView = inflater.inflate(R.layout.list_item_attendees, null);
            holder = new Holder();
//            holder.rlParentCntnr = convertView.findViewById(R.id.lisitem_courses_rl_parent);
            holder.imvImage = convertView.findViewById(R.id.listitem_attendees_imv_user);
            holder.txvLabel = convertView.findViewById(R.id.listitem_attendees_txv_name);

            convertView.setTag(holder);
        } else {
            holder = (Holder) convertView.getTag();
        }

        holder.txvLabel.setText(mData.get(position).getName());

        Log.d("LOG_C", "home categories images: "+AppConfig.getInstance().getBaseUrlImage()+mData.get(position).getImage());

        if(mData.get(position).getImage()!=null &&
                mData.get(position).getImage().length()>0){
      /*      Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+mData.get(position).getImage()))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+mData.get(position).getImage()))
                    .into(holder.imvImage);*/
            Glide.with(mContext).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage()))
                    .placeholder(R.drawable.ic_user_placholder).into(holder.imvImage);
        }else {

        }



        return convertView;
    }

    public class Holder {
        private LinearLayout rlParentCntnr;
        ImageView imvImage;
        TextView txvLabel, txvDescription;
    }

}
