package com.urway.careership_android.LiveFeeds;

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
import com.urway.careership_android.HomeAuxiliries.WebServices.DModel_InterestTags;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.IAdapterCallback;

import java.util.ArrayList;

public class ProfileQuestionsAdapter extends RecyclerView.Adapter<ProfileQuestionsAdapter.MyViewHolder> {

    private IAdapterCallback iAdapterCallback;

    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<DModel_QuestionAnswers> mData;
    int mViewWidth;

    public ProfileQuestionsAdapter(final IAdapterCallback iAdapterCallback, Context _context, ArrayList<DModel_QuestionAnswers> _myData) {

        this.iAdapterCallback = iAdapterCallback;

        this.inflater = LayoutInflater.from(_context);
        this.mContext = _context;
        this.mData = _myData;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = inflater.inflate(R.layout.list_item_questions, parent, false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, @SuppressLint("RecyclerView") final int position) {

//        holder.txvTitle.setText("Dependent " + String.valueOf(position + 1) + " age");

        holder.txvLabel.setText(mData.get(position).getQuestion());
        holder.txvAnswer.setText(mData.get(position).getAnswer());


    }

    @Override
    public int getItemCount() {
        return mData.size();
    }


    // class to hold a reference to each item of RecyclerView
    class MyViewHolder extends RecyclerView.ViewHolder {

        private LinearLayout llParentCntnr;
        private ImageView imvLabel;
        private TextView txvLabel, txvAnswer;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            llParentCntnr = itemView.findViewById(R.id.lisitem_ineterest_ll_parent_cntnr);
            txvLabel = itemView.findViewById(R.id.lisitem_question_txv_question);
            txvAnswer = itemView.findViewById(R.id.lisitem_question_txv_answer);


        }
    }
}
