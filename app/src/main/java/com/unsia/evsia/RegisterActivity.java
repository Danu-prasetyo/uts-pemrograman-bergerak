package com.unsia.evsia;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    private EditText etUsername;
    private EditText etPassword;
    private Spinner spStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password);
        spStatus = findViewById(R.id.sp_status);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.status_options, R.layout.item_spinner);
        adapter.setDropDownViewResource(R.layout.item_spinner);
        spStatus.setAdapter(adapter);

        // Sesuai ketentuan UTS, tombol Register tidak melakukan aksi apa pun
        findViewById(R.id.btn_register).setOnClickListener(v -> { });
        findViewById(R.id.btn_reset).setOnClickListener(v -> resetForm());
        findViewById(R.id.tv_login).setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }

    private void resetForm() {
        etUsername.setText("");
        etPassword.setText("");
        spStatus.setSelection(0);
    }
}
