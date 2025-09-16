package com.urway.careership_android.Utils;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.urway.careership_android.R;

import java.util.List;

public class CustomSpinnerAdapter extends ArrayAdapter<String> {

    public CustomSpinnerAdapter(Context context, List<String> items) {
        super(context, R.layout.list_item_spinner_new, items);
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        return getCustomView(position, convertView, parent);
    }

    @Override
    public View getDropDownView(int position, View convertView, @NonNull ViewGroup parent) {
        return getCustomView(position, convertView, parent);
    }

    private View getCustomView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(getContext());
        View row = inflater.inflate(R.layout.list_item_spinner_new, parent, false);

        TextView text1 = row.findViewById(R.id.text1);
        TextView text2 = row.findViewById(R.id.text2);

        String item = getItem(position);
        if (item != null) {
            Spanned htmlText = Html.fromHtml(item.replace("\n", "<br>"));
            String[] lines = htmlText.toString().split("<br>");

            if (lines.length > 0) {
                text1.setText(lines[0]);
            }else {

            }
            if (lines.length > 1) {
                text2.setText(lines[1]);
                text2.setVisibility(View.VISIBLE);
            }else {
                text2.setVisibility(View.GONE);
            }
        }
        return row;
    }
}