package com.urway.careership_android.LiveFeeds;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.urway.careership_android.R;
import com.urway.careership_android.Utils.IAdapterCallback;

import java.util.ArrayList;

public class DynamicQuestionsAdapter extends RecyclerView.Adapter<DynamicQuestionsAdapter.MyViewHolder> {

    private IAdapterCallback iAdapterCallback;

    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<DModel_QuestionAnswers> mData;
    int mViewWidth;

    public DynamicQuestionsAdapter(final IAdapterCallback iAdapterCallback, Context _context, ArrayList<DModel_QuestionAnswers> _myData) {

        this.iAdapterCallback = iAdapterCallback;

        this.inflater = LayoutInflater.from(_context);
        this.mContext = _context;
        this.mData = _myData;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = inflater.inflate(R.layout.list_item_dynamic_questions, parent, false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, @SuppressLint("RecyclerView") final int position) {

//        holder.txvTitle.setText("Dependent " + String.valueOf(position + 1) + " age");

        holder.txvQuestion.setText(mData.get(position).getQuestion());
        holder.edtQuestion.setText(mData.get(position).getAnswer());

        holder.edtQuestion.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {

                mData.get(position).setAnswer(s.toString());

            }
        });

        holder.llRemove.setOnClickListener(new View.OnClickListener() {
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

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            txvQuestion = itemView.findViewById(R.id.list_item_dynamic_questions_txv_question);
            edtQuestion = itemView.findViewById(R.id.list_item_dynamic_questions_edt_answer);
            llRemove = itemView.findViewById(R.id.list_item_dynamic_questions_ll_remove);


        }
    }
}
