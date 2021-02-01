package com.avinash.firebaseconnection;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class Elementslist extends ArrayAdapter<Elements> {
    private Activity activity;
    private List<Elements>  displist;

    public Elementslist(Context context, List<Elements> displist) {
        super(context, R.layout.displaylist,displist);
        this.activity = activity;
        this.displist = displist;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater layoutInflater = activity.getLayoutInflater();
        View listviewitem = layoutInflater.inflate(R.layout.displaylist,null,true);
        TextView name = (TextView) listviewitem.findViewById(R.id.name);
        TextView element = (TextView) listviewitem.findViewById(R.id.elemants);
        Elements ele = displist.get(position);
        name.setText(ele.getElementslist());
        element.setText(ele.getElementslist());
        return listviewitem;
    }
}
