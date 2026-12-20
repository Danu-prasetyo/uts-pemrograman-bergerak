package com.unsia.evsia;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ProfilFragment extends Fragment {

    private static final String ARG_USERNAME = "username";
    private static final String ARG_STATUS = "status";

    public static ProfilFragment newInstance(String username, String status) {
        ProfilFragment fragment = new ProfilFragment();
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
        return inflater.inflate(R.layout.fragment_profil, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Bundle args = requireArguments();
        String status = args.getString(ARG_STATUS);
        boolean isAdmin = DashboardActivity.STATUS_ADMIN.equals(status);

        ((TextView) view.findViewById(R.id.tv_username))
                .setText(getString(R.string.profil_username, args.getString(ARG_USERNAME)));
        ((TextView) view.findViewById(R.id.tv_status))
                .setText(getString(R.string.profil_status, status));
        ((TextView) view.findViewById(R.id.tv_access)).setText(getString(R.string.profil_access,
                getString(isAdmin ? R.string.access_full : R.string.access_limited)));
    }
}
