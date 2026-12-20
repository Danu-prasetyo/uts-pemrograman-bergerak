package com.unsia.evsia;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername;
    private EditText etPassword;
    private Spinner spStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password);
        spStatus = findViewById(R.id.sp_status);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.status_options, R.layout.item_spinner);
        adapter.setDropDownViewResource(R.layout.item_spinner);
        spStatus.setAdapter(adapter);

        findViewById(R.id.btn_login).setOnClickListener(v -> attemptLogin());
        findViewById(R.id.btn_reset).setOnClickListener(v -> resetForm());
        findViewById(R.id.tv_register).setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
    }

    private void attemptLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, R.string.msg_empty, Toast.LENGTH_SHORT).show();
            return;
        }
        Object selected = spStatus.getSelectedItem();
        if (selected == null) {
            Toast.makeText(this, R.string.msg_choose_status, Toast.LENGTH_SHORT).show();
            return;
        }
        String status = selected.toString();

        if (!isValid(username, password, status)) {
            Toast.makeText(this, R.string.msg_invalid, Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(this, DashboardActivity.class);
        intent.putExtra(DashboardActivity.EXTRA_USERNAME, username);
        intent.putExtra(DashboardActivity.EXTRA_STATUS, status);
        startActivity(intent);
        finish();
    }

    private boolean isValid(String username, String password, String status) {
        boolean admin = "admin".equals(username) && "admin123".equals(password)
                && DashboardActivity.STATUS_ADMIN.equals(status);
        boolean user = "user".equals(username) && "user123".equals(password)
                && DashboardActivity.STATUS_USER.equals(status);
        return admin || user;
    }

    private void resetForm() {
        etUsername.setText("");
        etPassword.setText("");
        spStatus.setSelection(0);
        Toast.makeText(this, R.string.msg_reset, Toast.LENGTH_SHORT).show();
    }
}
