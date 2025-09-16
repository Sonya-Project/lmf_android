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

import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.IAdapterCallback;

import java.util.ArrayList;

public class ModuleRecyAdapter extends RecyclerView.Adapter<ModuleRecyAdapter.MyViewHolder> {

    private IAdapterCallback iAdapterCallback;

    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<DModel_module> mData;
    int mViewWidth;

    public ModuleRecyAdapter(final IAdapterCallback iAdapterCallback, Context _context, ArrayList<DModel_module> _myData) {

        this.iAdapterCallback = iAdapterCallback;

        this.inflater = LayoutInflater.from(_context);
        this.mContext = _context;
        this.mData = _myData;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = inflater.inflate(R.layout.list_item_achieve, parent, false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, @SuppressLint("RecyclerView") final int position) {

//        holder.txvTitle.setText("Dependent " + String.valueOf(position + 1) + " age");
        holder.txvIndex.setText(String.valueOf(position +1));
        holder.txvLabel.setText("Lesson "+String.valueOf(position+1)+" - "+mData.get(position).getName());
        holder.txvVideoTitle.setText(mData.get(position).getVideoTitle());
        holder.txvVideoCount.setText(mData.get(position).getVideoCount()+" Videos");
        holder.txvQuizCount.setText(mData.get(position).getQuizCount()+" Quiz");


        holder.rlParentCntnr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                iAdapterCallback.onAdapterEventFired(IAdapterCallback.EVENT_A, position);
            }
        });


    }

    @Override
    public int getItemCount() {
        return mData.size();
    }


    // class to hold a reference to each item of RecyclerView
    class MyViewHolder extends RecyclerView.ViewHolder {

        private LinearLayout rlParentCntnr;
        ImageView imvImage;
        TextView txvIndex, txvLabel, txvVideoTitle, txvVideoCount, txvQuizCount ;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            rlParentCntnr = itemView.findViewById(R.id.listitem_module_ll_play);
            txvLabel = itemView.findViewById(R.id.listitem_module_txv_name);
            txvVideoTitle = itemView.findViewById(R.id.listitem_module_txv_video_title);
            txvVideoCount = itemView.findViewById(R.id.listitem_module_txv_video_count);
            txvQuizCount = itemView.findViewById(R.id.listitem_module_txv_quiz_count);
            txvIndex = itemView.findViewById(R.id.listitem_module_txv_index);


        }
    }
}
