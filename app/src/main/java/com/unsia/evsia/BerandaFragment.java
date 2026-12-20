package com.unsia.evsia;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class BerandaFragment extends Fragment {

    private static final String ARG_USERNAME = "username";
    private static final String ARG_STATUS = "status";

    public static BerandaFragment newInstance(String username, String status) {
        BerandaFragment fragment = new BerandaFragment();
        Bundle args = new Bundle();
        args.putString(ARG_USERNAME, username);
        args.putString(ARG_STATUS, status);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_beranda, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Bundle args = requireArguments();
        ((TextView) view.findViewById(R.id.tv_greeting)).setText(getString(
                R.string.beranda_greeting, args.getString(ARG_USERNAME), args.getString(ARG_STATUS)));

        LinearLayout list = view.findViewById(R.id.list_events);
        String[] titles = getResources().getStringArray(R.array.event_titles);
        String[] infos = getResources().getStringArray(R.array.event_info);
        LayoutInflater inflater = LayoutInflater.from(requireContext());

        for (int i = 0; i < titles.length; i++) {
            String title = titles[i];
            View item = inflater.inflate(R.layout.item_event, list, false);
            ((TextView) item.findViewById(R.id.tv_event_title)).setText(title);
            ((TextView) item.findViewById(R.id.tv_event_info)).setText(infos[i]);
            item.setOnClickListener(v -> Toast.makeText(requireContext(),
                    getString(R.string.event_detail, title), Toast.LENGTH_SHORT).show());
            list.addView(item);
        }
    }
}
