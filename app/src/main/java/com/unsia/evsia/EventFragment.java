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

public class EventFragment extends Fragment {

    private static final String ARG_USERNAME = "username";
    private static final String ARG_STATUS = "status";

    public static EventFragment newInstance(String username, String status) {
        EventFragment fragment = new EventFragment();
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
        return inflater.inflate(R.layout.fragment_event, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        boolean isAdmin = DashboardActivity.STATUS_ADMIN.equals(requireArguments().getString(ARG_STATUS));
        ((TextView) view.findViewById(R.id.tv_role_info))
                .setText(isAdmin ? R.string.event_info_admin : R.string.event_info_user);

        LinearLayout list = view.findViewById(R.id.list_events);
        String[] titles = getResources().getStringArray(R.array.event_titles);
        String[] infos = getResources().getStringArray(R.array.event_info);
        String[] tickets = getResources().getStringArray(R.array.event_tickets);
        String full = getString(R.string.ticket_full);
        LayoutInflater inflater = LayoutInflater.from(requireContext());

        for (int i = 0; i < titles.length; i++) {
            String title = titles[i];
            View item = inflater.inflate(R.layout.item_event, list, false);
            ((TextView) item.findViewById(R.id.tv_event_title)).setText(title);
            ((TextView) item.findViewById(R.id.tv_event_info)).setText(infos[i]);

            TextView ticket = item.findViewById(R.id.tv_event_ticket);
            ticket.setText(tickets[i]);
            ticket.setBackgroundResource(full.equals(tickets[i])
                    ? R.drawable.bg_badge_full : R.drawable.bg_badge_admin);
            ticket.setVisibility(View.VISIBLE);

            item.setOnClickListener(v -> Toast.makeText(requireContext(),
                    getString(R.string.event_ticket, title), Toast.LENGTH_SHORT).show());
            list.addView(item);
        }
    }
}
