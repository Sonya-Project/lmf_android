package com.urway.careership_android.HomeAuxiliries;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.HomeAuxiliries.WebServices.DModel_RecentlyJoined;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.CircleImageView;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;

import java.util.ArrayList;
import java.util.Random;

public class AllRecentlyJoinedRecyAdapter extends RecyclerView.Adapter<AllRecentlyJoinedRecyAdapter.MyViewHolder> {

    private IAdapterCallback iAdapterCallback;

    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<DModel_RecentlyJoined> mData;
    int mViewWidth;

    public AllRecentlyJoinedRecyAdapter(final IAdapterCallback iAdapterCallback, Context _context, ArrayList<DModel_RecentlyJoined> _myData) {

        this.iAdapterCallback = iAdapterCallback;

        this.inflater = LayoutInflater.from(_context);
        this.mContext = _context;
        this.mData = _myData;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = inflater.inflate(R.layout.listitem_recently_joined, parent, false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        holder.txvName.setText(mData.get(position).getName());
        if (mData.get(position).getDescription() != null) {
            holder.txvDesc.setText(mData.get(position).getDescription());
        } else {
            holder.txvDesc.setText("--");
        }


//        holder.txvSchool.setText(mData.get(position).getSchool());


        if (mData.get(position).getImage() != null &&
                mData.get(position).getImage().length() > 0) {
         /*   Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage()))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage()))
                    .placeholder(R.drawable.ic_user_placholder)
                    .into(holder.imvImage);*/

            Glide.with(mContext).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() +mData.get(position).getImage()))
                    .placeholder(R.drawable.image_placeholder).into(holder.imvImage);
        } else {

        }

    }

    @Override
    public int getItemCount() {
        return mData.size();
    }


// class to hold a reference to each item of RecyclerView
class MyViewHolder extends RecyclerView.ViewHolder {

    private LinearLayout rlParentCntnr;
    CircleImageView imvImage;
    LinearLayout llChat;
    TextView txvName, txvDesc, txvRole, txvSchool;

    public MyViewHolder(@NonNull View itemView) {
        super(itemView);

        rlParentCntnr = itemView.findViewById(R.id.listitem_connect_ll_parent);
        imvImage = itemView.findViewById(R.id.listitem_connect_imv_image);
        txvName = itemView.findViewById(R.id.listitem_connect_txv_name);
        txvDesc = itemView.findViewById(R.id.listitem_connect_txv_role);


    }

}

    public int getRandomImage() {
        int[] arr = {R.drawable.shp_circle_blue_gradient, R.drawable.shp_circle_yellow_gradient,
                R.drawable.shp_circle_gray_gradient, R.drawable.shp_circle_red_gradient};
        Random r = new Random();
        int randomNumber = r.nextInt(arr.length);

        return arr[randomNumber];
    }
}
