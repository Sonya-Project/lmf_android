package com.urway.careership_android.HomeAuxiliries;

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
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ChatAuxiliries.DModelChatList;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.CircleImageView;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class CommentsRecyAdapter extends RecyclerView.Adapter<CommentsRecyAdapter.MyViewHolder> {

    private IAdapterCallback iAdapterCallback;

    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<DModel_Comments> mData;
    int mViewWidth;

    public CommentsRecyAdapter(final IAdapterCallback iAdapterCallback, Context _context, ArrayList<DModel_Comments> _myData) {

        this.iAdapterCallback = iAdapterCallback;

        this.inflater = LayoutInflater.from(_context);
        this.mContext = _context;
        this.mData = _myData;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = inflater.inflate(R.layout.list_item_blog_comment, parent, false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, @SuppressLint("RecyclerView") final int position) {

//        holder.txvTitle.setText("Dependent " + String.valueOf(position + 1) + " age");
        holder.txvName.setText(mData.get(position).getName());
        holder.txvMessage.setText(mData.get(position).getComment());
        holder.txvUnreadCount.setText(mData.get(position).getUpvoteCount());

        if(mData.get(position).isUpvoted){

            holder.txvUpvote.setText("Upvoted");
            holder.txvUpvote.setTextColor(mContext.getResources().getColor(R.color.white));
            holder.txvUnreadCount.setTextColor(mContext.getResources().getColor(R.color.white));
            holder.imvArrow.setColorFilter(ContextCompat.getColor(mContext, R.color.white), android.graphics.PorterDuff.Mode.MULTIPLY);
            holder.viewUpvote.setBackgroundColor(mContext.getResources().getColor(R.color.white));
            holder.rlUnreadCount.setBackgroundResource(R.drawable.shp_rect_rounded_red_medium);

        }else {
            holder.txvUpvote.setText("Upvote");
            holder.txvUpvote.setTextColor(mContext.getResources().getColor(R.color.red));
            holder.txvUnreadCount.setTextColor(mContext.getResources().getColor(R.color.red));
            holder.imvArrow.setColorFilter(ContextCompat.getColor(mContext, R.color.red), android.graphics.PorterDuff.Mode.MULTIPLY);
            holder.viewUpvote.setBackgroundColor(mContext.getResources().getColor(R.color.red));
            holder.rlUnreadCount.setBackgroundResource(R.drawable.shp_bg_rounded_border_red);
        }


        if(mData.get(position).getImage()!=null){
         /*   Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+mData.get(position).getImage()))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+mData.get(position).getImage()))
                    .placeholder(R.drawable.ic_user_placholder)
                    .into(holder.imvUser);*/
            Glide.with(mContext).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage()))
                    .placeholder(R.drawable.ic_user_placholder).into(holder.imvUser);
        }else {
            holder.imvUser.setImageResource(R.drawable.ic_user_placholder);
        }

        holder.rlUnreadCount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                iAdapterCallback.onAdapterEventFired(IAdapterCallback.EVENT_A, position);
            }
        });

        holder.rlDeleteComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                iAdapterCallback.onAdapterEventFired(IAdapterCallback.EVENT_B, position);
            }
        });

        if(AppConfig.getInstance().mUser.isAdmin.equalsIgnoreCase("true") ||
                AppConfig.getInstance().mUser.isAdmin.equalsIgnoreCase("1")){
            holder.rlDeleteComment.setVisibility(View.VISIBLE);
        }else {
            holder.rlDeleteComment.setVisibility(View.GONE);
        }

        String dateTime = mData.get(position).getTime();
        Log.d("comment date time", mData.get(position).getTime());

        // Define the input format (ISO 8601 format)
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        inputFormat.setTimeZone(TimeZone.getTimeZone("UTC")); // Set UTC timezone

        // Define the output format
        SimpleDateFormat outputFormat = new SimpleDateFormat("hh:mm a");
        outputFormat.setTimeZone(TimeZone.getDefault()); // Convert to local timezone

        try {
            // Parse the input date string
            Date date = inputFormat.parse(dateTime);

            // Format the date to the desired output
            String formattedDate = outputFormat.format(date);

            // Print or use the formatted date
            System.out.println("Formatted Date: " + formattedDate);
            holder.txvTime.setText(formattedDate);
        } catch (ParseException e) {
            e.printStackTrace();
            holder.txvTime.setText("--");
        }
//        SimpleDateFormat formatter = new SimpleDateFormat("dd MMM, yyyy  hh:mm a", Locale.ENGLISH);


    }

    @Override
    public int getItemCount() {
        return mData.size();
    }


    // class to hold a reference to each item of RecyclerView
    class MyViewHolder extends RecyclerView.ViewHolder {

        CircleImageView imvUser;
        ImageView imvArrow;
        View viewUpvote;
        TextView txvName, txvMessage, txvTime, txvUnreadCount, txvUpvote;
        LinearLayout rlUnreadCount;
        RelativeLayout rlDeleteComment;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);


            imvUser = itemView.findViewById(R.id.list_blog_detail_imv_user);
            imvArrow = itemView.findViewById(R.id.frg_blog_detail_imv_blog_upvote);
            viewUpvote = itemView.findViewById(R.id.frg_blog_detail_view_blog_upvote);
            txvName = itemView.findViewById(R.id.list_blog_detail_txv_name);
            txvMessage = itemView.findViewById(R.id.list_blog_detail_txv_message);
            txvUpvote = itemView.findViewById(R.id.list_blog_detail_txv_upvote);
            txvTime = itemView.findViewById(R.id.list_blog_detail_txv_time);
            txvUnreadCount = itemView.findViewById(R.id.list_blog_detail_txv_count);
            rlUnreadCount = itemView.findViewById(R.id.list_blog_detail_ll_upvote);
            rlDeleteComment = itemView.findViewById(R.id.list_comments_rl_delete_chat);


        }
    }
}
