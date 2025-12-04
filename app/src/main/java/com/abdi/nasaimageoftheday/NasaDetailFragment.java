package com.abdi.nasaimageoftheday;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class NasaDetailFragment extends Fragment {

    public static NasaDetailFragment newInstance(Bundle args) {
        NasaDetailFragment fragment = new NasaDetailFragment();
        fragment.setArguments(args);
        return fragment;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle state) {
        View v = inflater.inflate(R.layout.fragment_nasa_detail, container, false);

        TextView title = v.findViewById(R.id.detailTitle);
        TextView date = v.findViewById(R.id.detailDate);
        TextView url = v.findViewById(R.id.detailUrl);
        TextView hdurl = v.findViewById(R.id.detailHdUrl);
        TextView explanation = v.findViewById(R.id.detailExplanation);

        Bundle b = getArguments();
        if (b != null) {
            String t = b.getString("title");
            String d = b.getString("date");
            String u = b.getString("url");
            String h = b.getString("hdurl");
            String ex = b.getString("explanation");

            title.setText(t);
            date.setText(d);
            url.setText(u);
            hdurl.setText(h);
            explanation.setText(ex);

            hdurl.setOnClickListener(x -> {
                if (h != null && !h.isEmpty()) {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(h)));
                }
            });
        }

        return v;
    }
}
