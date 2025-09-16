package com.urway.careership_android.LiveFeeds;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.recyclerview.widget.RecyclerView;

import com.urway.careership_android.HomeAuxiliries.DModel_GeneralQuestions;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.IAdapterCallback;

import java.util.ArrayList;

public class SelectQuestionsAdapter extends RecyclerView.Adapter<SelectQuestionsAdapter.MyViewHolder> {

    private IAdapterCallback iAdapterCallback;

    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<DModel_GeneralQuestions> mData;
    int mViewWidth;

    public SelectQuestionsAdapter(final IAdapterCallback iAdapterCallback, Context _context, ArrayList<DModel_GeneralQuestions> _myData) {

        this.iAdapterCallback = iAdapterCallback;

        this.inflater = LayoutInflater.from(_context);
        this.mContext = _context;
        this.mData = _myData;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = inflater.inflate(R.layout.list_item_select_questions, parent, false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, @SuppressLint("RecyclerView") final int position) {

        holder.txvQuestion.setText(mData.get(position).getQuestion());

        if(mData.get(position).isSelected()){
            holder.chbQuestion.setChecked(true);
        }else {
            holder.chbQuestion.setChecked(false);
        }

        holder.llParentCntnr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                iAdapterCallback.onAdapterEventFired(IAdapterCallback.EVENT_A, position);
            }
        });

        holder.chbQuestion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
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

        private LinearLayout llParentCntnr, llRemove;
        private ImageView imvLabel;

        private EditText edtQuestion;
        private TextView txvLabel, txvQuestion;
        private AppCompatCheckBox chbQuestion;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            llParentCntnr = itemView.findViewById(R.id.list_item_select_questions_ll_parent_cntnr);
            txvQuestion = itemView.findViewById(R.id.list_item_select_questions_txv_question);
            chbQuestion = itemView.findViewById(R.id.list_item_slct_question_chb_question);
        }
    }
}
