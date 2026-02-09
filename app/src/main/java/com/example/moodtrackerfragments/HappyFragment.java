package com.example.moodtrackerfragments;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class HappyFragment extends Fragment {

    private TextView tvResult;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_happy, container, false);
        tvResult = view.findViewById(R.id.tv_happy_result);
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        SharedPreferences prefs = requireActivity().getSharedPreferences("MoodApp", Context.MODE_PRIVATE);
        String savedName = prefs.getString("USER_NAME", "");
        updateName(savedName);
    }

    public void updateName(String name) {
        if (tvResult != null) {
            if (name.isEmpty()) {
                tvResult.setText("");
            } else {
                tvResult.setText("איזה כיף שאתה שמח, " + name + "!");
            }
        }
    }
}