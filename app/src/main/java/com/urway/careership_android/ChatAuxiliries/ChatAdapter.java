package com.urway.careership_android.ChatAuxiliries;

import android.content.Context;
import android.util.Log;
import android.view.Gravity;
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
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CircleImageView;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Created by indus on 4/19/2018.
 */

public class ChatAdapter extends BaseAdapter {
    Context mContext;
    List<DModelChatMsg> listMsg;
    private LayoutInflater mInflater;

    private int colorDriver, colorCustomer, bgDriver, bgCustomer;
    IAdapterCallback iAdapterCallback;

    public ChatAdapter(Context _ctx, List<DModelChatMsg> _listMsg, IAdapterCallback _iAdapterCallback) {

        mContext = _ctx;
        this.mInflater = (LayoutInflater) mContext
                .getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        listMsg = _listMsg;
        this.iAdapterCallback = _iAdapterCallback;

        colorDriver = R.color.black;
        colorCustomer = R.color.white;
        bgCustomer = R.drawable.shp_chat_bubble_own;
        bgDriver = R.drawable.shp_chat_bubble_other;

    }

    @Override
    public int getCount() {
        return listMsg.size();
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
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = mInflater.inflate(R.layout.list_item_chat, null);
            holder = new ViewHolder();
            holder.rlChatBg = convertView.findViewById(R.id.lst_itm_chat_rl_chat_bbl);
            holder.llImageContainer = convertView.findViewById(R.id.lst_itm_chat_ll_multimedia);
            holder.txvMsg = convertView.findViewById(R.id.lst_itm_chat_txv_msg);
            holder.txvName = convertView.findViewById(R.id.lst_itm_chat_txv_name);
            holder.txvDayTime = convertView.findViewById(R.id.lst_itm_chat_txv_day_time);
//            holder.imvMapIcon = convertView.findViewById(R.id.lst_itm_chat_imv_mapicon);
            holder.imvThumbnail = convertView.findViewById(R.id.lst_itm_chat_imv_thumbnail);
            holder.vewGapStart = convertView.findViewById(R.id.lst_itm_chat_vew_gapStart);
            holder.vewGapEnd = convertView.findViewById(R.id.lst_itm_chat_vew_gapEnd);
            holder.imvUser = convertView.findViewById(R.id.lst_itm_chat_imv_user);
            holder.imvRider = convertView.findViewById(R.id.lst_itm_chat_imv_rider);
            holder.imvMyImage = convertView.findViewById(R.id.lst_itm_chat_imv_my_image);
            holder.rlImageBg = convertView.findViewById(R.id.lst_itm_chat_rl_image);
            holder.rlImageRiderBg = convertView.findViewById(R.id.lst_itm_chat_rl_image_rider);


            holder.txvName.setVisibility(View.GONE);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

//        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) holder.llImageContainer.getLayoutParams();
//
//        params.addRule(RelativeLayout.ALIGN_PARENT_RIGHT);
//

        switch (listMsg.get(position).getMsgType()) {

            case AppConstt.SocketIO.MSG_TYPE_LOCATION:
                holder.txvMsg.setVisibility(View.GONE);
                holder.txvDayTime.setVisibility(View.GONE);
//                holder.imvMapIcon.setVisibility(View.VISIBLE);
                holder.imvThumbnail.setVisibility(View.GONE);
                holder.llImageContainer.setVisibility(View.GONE);

                break;
            case AppConstt.SocketIO.MSG_TYPE_PICTURE:
                holder.txvMsg.setVisibility(View.GONE);
                holder.txvDayTime.setVisibility(View.GONE);
//                holder.imvMapIcon.setVisibility(View.GONE);
                holder.imvThumbnail.setVisibility(View.VISIBLE);
                holder.llImageContainer.setVisibility(View.VISIBLE);

                //set values
              /*  Picasso.get()
                        .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+listMsg.get(position).getPicture()))
                        .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+listMsg.get(position).getPicture()))
                        .placeholder(R.drawable.image_placeholder)
                        .into(holder.imvThumbnail);*/

                Glide.with(mContext).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + listMsg.get(position).getPicture()))
                        .placeholder(R.drawable.ic_user_placholder).into(holder.imvThumbnail);

                if(listMsg.get(position).getFrom().equalsIgnoreCase("rider")){
                    holder.imvMyImage.setVisibility(View.GONE);
                    holder.imvThumbnail.setVisibility(View.VISIBLE);
                }else {
                    holder.imvMyImage.setVisibility(View.VISIBLE);
                    holder.imvThumbnail.setVisibility(View.GONE);
                }

                break;

            default:
            case AppConstt.SocketIO.MSG_TYPE_TEXT:
                holder.txvMsg.setVisibility(View.VISIBLE);
                holder.txvDayTime.setVisibility(View.VISIBLE);
//                holder.imvMapIcon.setVisibility(View.GONE);
                holder.imvThumbnail.setVisibility(View.GONE);

                holder.imvMyImage.setVisibility(View.GONE);
                holder.imvThumbnail.setVisibility(View.GONE);
                holder.llImageContainer.setVisibility(View.GONE);
                //set values
                holder.txvMsg.setText(listMsg.get(position).getMsg());
                break;

        }

        if (listMsg.get(position).getFrom().equalsIgnoreCase("rider")) {
            holder.txvMsg.setTextColor(mContext.getResources().getColor(colorDriver));
            holder.txvName.setTextColor(mContext.getResources().getColor(colorDriver));
            holder.txvDayTime.setTextColor(mContext.getResources().getColor(colorDriver));
            holder.rlChatBg.setBackgroundResource(bgDriver);
            holder.txvName.setText(listMsg.get(position).getName());

            holder.vewGapStart.setVisibility(View.GONE);
            holder.vewGapEnd.setVisibility(View.VISIBLE);
            holder.rlImageRiderBg.setVisibility(View.VISIBLE);
            holder.rlImageBg.setVisibility(View.GONE);

//            holder.imvRider.setImageResource(R.drawable.ic_user);

            if (listMsg.get(position).getPicture() != null &&
                    listMsg.get(position).getPicture().length() > 0) {
              /*  Picasso.get()
                        .load(FileUtil.getRightAngleImage(listMsg.get(position).getPicture()))
                        .rotate(FileUtil.getCameraPhotoOrientation(listMsg.get(position).getPicture()))
                        .placeholder(R.drawable.ic_user_placholder)
                        .into(holder.imvRider);*/

                Glide.with(mContext).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + listMsg.get(position).getPicture()))
                        .placeholder(R.drawable.ic_user_placholder).into(holder.imvRider);

                holder.imvRider.setVisibility(View.GONE);
            } else {
                holder.imvRider.setImageResource(R.drawable.ic_user_placholder);
                holder.imvRider.setVisibility(View.GONE);
            }

        } else {
            holder.txvMsg.setTextColor(mContext.getResources().getColor(colorCustomer));
            holder.txvName.setTextColor(mContext.getResources().getColor(colorCustomer));
            holder.txvDayTime.setTextColor(mContext.getResources().getColor(colorCustomer));
            holder.rlChatBg.setBackgroundResource(bgCustomer);
            holder.txvName.setText(listMsg.get(position).getName() + "-" + listMsg.get(position).getFrom());

            holder.vewGapStart.setVisibility(View.VISIBLE);
            holder.vewGapEnd.setVisibility(View.GONE);
//            holder.params = (RelativeLayout.LayoutParams) holder.rlImageBg.getLayoutParams();
            holder.rlImageRiderBg.setVisibility(View.VISIBLE);
            holder.rlImageBg.setVisibility(View.GONE);



            if (AppConfig.getInstance().mUser.Image != null &&
                    AppConfig.getInstance().mUser.Image.length() > 0) {
               /* Picasso.get()
                        .load(FileUtil.getRightAngleImage(AppConfig.getInstance().mUser.Image))
                        .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().mUser.Image))
                        .placeholder(R.drawable.ic_user_placholder)
                        .into(holder.imvUser);*/

                Glide.with(mContext).load(FileUtil.getRightAngleImage(AppConfig.getInstance().mUser.Image))
                        .placeholder(R.drawable.ic_user_placholder).into(holder.imvUser);

                holder.imvUser.setVisibility(View.GONE);
                holder.imvRider.setVisibility(View.GONE);
            } else {
                holder.imvUser.setImageResource(R.drawable.ic_user_placholder);
                holder.imvUser.setVisibility(View.GONE);
                holder.imvRider.setVisibility(View.GONE);
            }



            if (listMsg.get(position).getPicture() != null &&
                    listMsg.get(position).getPicture().length() > 0) {
            /*    Picasso.get()
                        .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+listMsg.get(position).getPicture()))
                        .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+listMsg.get(position).getPicture()))
                        .placeholder(R.drawable.image_placeholder)
                        .into(holder.imvMyImage);*/

                Glide.with(mContext).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + listMsg.get(position).getPicture()))
                        .placeholder(R.drawable.ic_user_placholder).into(holder.imvMyImage);

                holder.imvMyImage.setVisibility(View.VISIBLE);
                holder.imvThumbnail.setVisibility(View.GONE);
            } else {
                holder.imvMyImage.setVisibility(View.VISIBLE);
//                holder.imvMyImage.setImageResource(R.drawable.ic_user_placholder);
                holder.imvThumbnail.setVisibility(View.GONE);
            }
        }

        holder.rlChatBg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                iAdapterCallback.onAdapterEventFired(IAdapterCallback.EVENT_A, position);
            }
        });


        String dateTime = listMsg.get(position).getCreatedAt();
        Log.d("LOG_CT", "caht item date time: "+dateTime);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.ENGLISH);
        Date testDate = null;
        try {
            testDate = sdf.parse(dateTime);

            SimpleDateFormat dayFormatter = new SimpleDateFormat("E", Locale.ENGLISH);
            SimpleDateFormat timeFormatter = new SimpleDateFormat("hh:mm a", Locale.ENGLISH);
            String day = dayFormatter.format(testDate);
            String time = timeFormatter.format(testDate);
            holder.txvDayTime.setText(day + ", " + time);
        } catch (Exception ex) {
            holder.txvDayTime.setText("--");
            ex.printStackTrace();
            Log.d("LOG_CT", "date time exceptiom: "+ ex.toString());
        }
        return convertView;
    }

    public static class ViewHolder {
        RelativeLayout rlChatBg, rlImageBg, rlImageRiderBg;
        LinearLayout llImageContainer;
        ImageView imvMapIcon, imvThumbnail, imvMyImage;
        TextView txvMsg, txvName, txvDayTime;//, txvDlvryType, txvPickupLocation;
        View vewGapStart, vewGapEnd;
        CircleImageView imvUser, imvRider;
//        RelativeLayout.LayoutParams params;
    }

}
