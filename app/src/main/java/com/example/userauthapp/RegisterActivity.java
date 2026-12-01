package com.example.userauthapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText etUsername, etNama, etPassword, etTelepon;
    Button btnRegister;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        dbHelper = new DatabaseHelper(this);
        etUsername = findViewById(R.id.etRegUsername);
        etNama = findViewById(R.id.etRegNama);
        etPassword = findViewById(R.id.etRegPassword);
        etTelepon = findViewById(R.id.etRegTelepon);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {
            String user = etUsername.getText().toString().trim();
            String nama = etNama.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();
            String telp = etTelepon.getText().toString().trim();

            if (user.isEmpty() || nama.isEmpty() || pass.isEmpty() || telp.isEmpty()) {
                Toast.makeText(this, "Semua field harus diisi", Toast.LENGTH_SHORT).show();
                return;
            }

            if (dbHelper.insertUser(user, nama, pass, telp)) {
                Toast.makeText(this, "Registrasi Berhasil", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(RegisterActivity.this, MainActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Registrasi Gagal", Toast.LENGTH_SHORT).show();
            }
        });
    }
}