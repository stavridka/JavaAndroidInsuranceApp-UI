package ru.gubarev.osgopui;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;


public class Activ2Fragment extends Fragment {





    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_activ2, container, false);
        TextView tv = view.findViewById(R.id.text);
        ImageView iv = view.findViewById(R.id.ivCobalt);
        TextView tv1 =  view.findViewById(R.id.primer);
        tv1.setText("2321323123123");
        return view;
    }
}