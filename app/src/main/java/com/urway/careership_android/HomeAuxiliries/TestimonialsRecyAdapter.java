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
import java.util.Random;

public class TestimonialsRecyAdapter extends RecyclerView.Adapter<TestimonialsRecyAdapter.MyViewHolder> {

    private IAdapterCallback iAdapterCallback;

    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<DModel_Testimonials> mData;
    int mViewWidth;

    public TestimonialsRecyAdapter(final IAdapterCallback iAdapterCallback, Context _context, ArrayList<DModel_Testimonials> _myData) {

        this.iAdapterCallback = iAdapterCallback;

        this.inflater = LayoutInflater.from(_context);
        this.mContext = _context;
        this.mData = _myData;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = inflater.inflate(R.layout.list_item_testimonials, parent, false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

//        holder.txvTitle.setText("Dependent " + String.valueOf(position + 1) + " age");
        holder.txvLabel.setText(mData.get(position).getName());
        holder.txvDescription.setText(mData.get(position).getDescription());


        if (mData.get(position).getImage() != null &&
                !mData.get(position).getImage().equalsIgnoreCase("null") &&
                mData.get(position).getImage().length() > 0) {
           /* Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage()))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage() + mData.get(position).getImage()))
                    .placeholder(getRandomImage())
                    .error(getRandomImage())
                    .into(holder.imvImage);*/
            Glide.with(mContext).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() +mData.get(position).getImage()))
                    .placeholder(getRandomImage())
                    .error(getRandomImage()).into(holder.imvImage);
        } else {

            holder.imvImage.setBackgroundResource(getRandomImage());

//            int numbre = getRandomImage();

        }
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

//            rlParentCntnr = itemView.findViewById(R.id.listitem_events_ll_parent);
            imvImage = itemView.findViewById(R.id.listitem_testimonials_imv_user);
            txvLabel = itemView.findViewById(R.id.listitem_testimonials_txv_name);
            txvDescription = itemView.findViewById(R.id.listitem_testimonials_txv_desc);


        }
    }

    public int getRandomImage(){
        int[] arr={R.drawable.shp_circle_blue_gradient, R.drawable.shp_circle_yellow_gradient,
                R.drawable.shp_circle_gray_gradient, R.drawable.shp_circle_red_gradient};
        Random r=new Random();
        int randomNumber=r.nextInt(arr.length);

        return arr[randomNumber];
    }
}
