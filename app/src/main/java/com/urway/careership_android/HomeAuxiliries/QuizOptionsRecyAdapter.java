package com.urway.careership_android.HomeAuxiliries;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.urway.careership_android.R;
import com.urway.careership_android.Utils.IAdapterCallback;

import java.util.ArrayList;

public class QuizOptionsRecyAdapter extends RecyclerView.Adapter<QuizOptionsRecyAdapter.MyViewHolder> {

    private IAdapterCallback iAdapterCallback;

    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<DModel_QuizOptions> mData;
    int mViewWidth;

    public QuizOptionsRecyAdapter(final IAdapterCallback iAdapterCallback, Context _context, ArrayList<DModel_QuizOptions> _myData) {

        this.iAdapterCallback = iAdapterCallback;

        this.inflater = LayoutInflater.from(_context);
        this.mContext = _context;
        this.mData = _myData;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = inflater.inflate(R.layout.listitem_quiz_options, parent, false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, @SuppressLint("RecyclerView") final int position) {

//        holder.txvTitle.setText("Dependent " + String.valueOf(position + 1) + " age");
        holder.txvLabel.setText(mData.get(position).getName());

        if(mData.get(position).isSelected()){
            holder.imvDot.setImageResource(R.drawable.ic_white_yellow);
            holder.rlParentCntnr.setBackgroundResource(R.drawable.shp_rect_rounded_yellow);
            holder.txvLabel.setTextColor(mContext.getResources().getColor(R.color.white));

        }else {
            holder.imvDot.setImageResource(R.drawable.ic_dot_black);
            holder.rlParentCntnr.setBackgroundResource(R.drawable.shp_rect_rounded_white_gray_border_medium);
            holder.txvLabel.setTextColor(mContext.getResources().getColor(R.color.black));

        }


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
        ImageView imvDot;
        TextView txvLabel ;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            rlParentCntnr = itemView.findViewById(R.id.lisitem_quiz_options_ll_parent);
            txvLabel = itemView.findViewById(R.id.lisitem_quiz_options_txv_option);
            imvDot = itemView.findViewById(R.id.lisitem_quiz_options_imv_dot);


        }
    }
}
