package com.unsia.evsia;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class DashboardActivity extends AppCompatActivity {

    public static final String EXTRA_USERNAME = "extra_username";
    public static final String EXTRA_STATUS = "extra_status";
    public static final String STATUS_ADMIN = "Admin";
    public static final String STATUS_USER = "User";

    private static final int GRID_COLUMNS = 3;

    private static final int[] ADMIN_ICONS = {
            R.drawable.ic_group, R.drawable.ic_database, R.drawable.ic_report,
            R.drawable.ic_settings, R.drawable.ic_notification, R.drawable.ic_help
    };
    private static final int[] USER_ICONS = {
            R.drawable.ic_home, R.drawable.ic_announcement, R.drawable.ic_profile
    };

    private String username;
    private String status;
    private boolean isAdmin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        username = getIntent().getStringExtra(EXTRA_USERNAME);
        status = getIntent().getStringExtra(EXTRA_STATUS);
        if (username == null) username = "";
        if (status == null) status = STATUS_USER;
        isAdmin = STATUS_ADMIN.equals(status);

        bindSummary();
        buildFeatureGrid();

        findViewById(R.id.btn_logout).setOnClickListener(v -> logout());

        BottomNavigationView nav = findViewById(R.id.bottom_nav);
        nav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            Fragment fragment;
            if (id == R.id.nav_beranda) {
                fragment = BerandaFragment.newInstance(username, status);
            } else if (id == R.id.nav_event) {
                fragment = EventFragment.newInstance(username, status);
            } else if (id == R.id.nav_profil) {
                fragment = ProfilFragment.newInstance(username, status);
            } else {
                return false;
            }
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .commit();
            return true;
        });
        if (savedInstanceState == null) {
            nav.setSelectedItemId(R.id.nav_beranda);
        }
    }

    private void bindSummary() {
        ((TextView) findViewById(R.id.tv_welcome_name)).setText(username);
        ((TextView) findViewById(R.id.tv_status_role)).setText(status);

        TextView badge = findViewById(R.id.tv_badge);
        badge.setText(isAdmin ? R.string.access_full : R.string.access_limited);
        badge.setBackgroundResource(isAdmin ? R.drawable.bg_badge_admin : R.drawable.bg_badge_user);

        ((TextView) findViewById(R.id.tv_info))
                .setText(isAdmin ? R.string.info_admin : R.string.info_user);

        ((ImageView) findViewById(R.id.iv_note))
                .setImageResource(isAdmin ? R.drawable.ic_user : R.drawable.ic_lock);
        ((TextView) findViewById(R.id.tv_note_title))
                .setText(isAdmin ? R.string.note_admin_title : R.string.note_user_title);
        ((TextView) findViewById(R.id.tv_note_text))
                .setText(isAdmin ? R.string.note_admin_text : R.string.note_user_text);
    }

    private void buildFeatureGrid() {
        GridLayout grid = findViewById(R.id.grid_features);
        String[] names = getResources().getStringArray(
                isAdmin ? R.array.admin_features : R.array.user_features);
        int[] icons = isAdmin ? ADMIN_ICONS : USER_ICONS;
        int margin = (int) (4 * getResources().getDisplayMetrics().density);
        LayoutInflater inflater = LayoutInflater.from(this);

        for (int i = 0; i < names.length; i++) {
            String name = names[i];
            View item = inflater.inflate(R.layout.item_feature, grid, false);
            ((ImageView) item.findViewById(R.id.iv_feature)).setImageResource(icons[i]);
            ((TextView) item.findViewById(R.id.tv_feature)).setText(name);
            item.setOnClickListener(v -> Toast.makeText(this,
                    getString(R.string.feature_open, name), Toast.LENGTH_SHORT).show());

            GridLayout.LayoutParams lp = new GridLayout.LayoutParams(
                    GridLayout.spec(i / GRID_COLUMNS),
                    GridLayout.spec(i % GRID_COLUMNS, 1f));
            lp.width = 0;
            lp.setMargins(margin, margin, margin, margin);
            grid.addView(item, lp);
        }
    }

    private void logout() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
