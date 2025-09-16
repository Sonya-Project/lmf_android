package com.urway.careership_android.ChatAuxiliries;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.HomeAuxiliries.DModel_Courses;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CircleImageView;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class ChatListRecyAdapter extends RecyclerView.Adapter<ChatListRecyAdapter.MyViewHolder> {

    private IAdapterCallback iAdapterCallback;

    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<DModelChatList> mData;
    int mViewWidth;

    public ChatListRecyAdapter(final IAdapterCallback iAdapterCallback, Context _context, ArrayList<DModelChatList> _myData) {

        this.iAdapterCallback = iAdapterCallback;

        this.inflater = LayoutInflater.from(_context);
        this.mContext = _context;
        this.mData = _myData;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = inflater.inflate(R.layout.list_chat_list, parent, false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, @SuppressLint("RecyclerView") final int position) {

//        holder.txvTitle.setText("Dependent " + String.valueOf(position + 1) + " age");
        holder.txvName.setText(mData.get(position).getName());
        holder.txvMessage.setText(mData.get(position).getLastMessage());
        holder.txvTime.setText(mData.get(position).getLastMessageTime());
        holder.txvUnreadCount.setText(mData.get(position).getUnreadCount());

        if(mData.get(position).getUnreadCount().equalsIgnoreCase("0")){
            holder.rlUnreadCount.setVisibility(View.GONE);
            holder.txvMessage.setTypeface(holder.txvMessage.getTypeface(), Typeface.NORMAL);
        }else {
            holder.rlUnreadCount.setVisibility(View.VISIBLE);
            holder.txvMessage.setTypeface(holder.txvMessage.getTypeface(), Typeface.BOLD);
        }

        if(mData.get(position).getImage()!=null){
          /*  Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+mData.get(position).getImage()))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+mData.get(position).getImage()))
                    .placeholder(R.drawable.ic_user_placholder)
                    .into(holder.imvUser);*/
            Glide.with(mContext).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage()))
                    .placeholder(R.drawable.ic_user_placholder).into(holder.imvUser);
        }else {
            holder.imvUser.setImageResource(R.drawable.ic_user_placholder);
        }


        String dateTime = mData.get(position).getLastMessageTime();
        Log.d("dateTime", dateTime);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.ENGLISH);
        Date testDate = null;
        try {
            testDate = sdf.parse(dateTime);

            SimpleDateFormat dayFormatter = new SimpleDateFormat("E", Locale.ENGLISH);
            SimpleDateFormat timeFormatter = new SimpleDateFormat("hh:mm a", Locale.ENGLISH);
            String day = dayFormatter.format(testDate);
            String time = timeFormatter.format(testDate);
            holder.txvTime.setText(day + ", " + time);
        } catch (Exception ex) {
            holder.txvTime.setText("--");
            ex.printStackTrace();
        }
//        SimpleDateFormat formatter = new SimpleDateFormat("dd MMM, yyyy  hh:mm a", Locale.ENGLISH);


        holder.llParentntnr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                iAdapterCallback.onAdapterEventFired(IAdapterCallback.EVENT_A, position);

            }
        });

        holder.rlDelteChat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                iAdapterCallback.onAdapterEventFired(IAdapterCallback.EVENT_B, position);

            }
        });
    }

    @Override
    public int getItemCount() {
        return mData.size();
    }


    // class to hold a reference to each item of RecyclerView
    class MyViewHolder extends RecyclerView.ViewHolder {
        LinearLayout llParentntnr;
        CircleImageView imvUser;
        TextView txvName, txvMessage, txvTime, txvUnreadCount;
        RelativeLayout rlUnreadCount;
        RelativeLayout rlDelteChat;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            llParentntnr = itemView.findViewById(R.id.list_chatlist_ll_parent);
            imvUser = itemView.findViewById(R.id.list_chatlist_imv_user);
            txvName = itemView.findViewById(R.id.list_chatlist_txv_name);
            txvMessage = itemView.findViewById(R.id.list_chatlist_txv_message);
            txvTime = itemView.findViewById(R.id.list_chatlist_txv_time);
            txvUnreadCount = itemView.findViewById(R.id.list_chatlist_txv_unread_count);
            rlUnreadCount = itemView.findViewById(R.id.list_chatlist_rl_unread_cntnr);
            rlDelteChat = itemView.findViewById(R.id.list_chatlist_rl_delete_chat);


        }
    }
}
