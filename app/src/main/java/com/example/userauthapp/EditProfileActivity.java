package com.example.userauthapp;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditProfileActivity extends AppCompatActivity {

    EditText etNama, etPassword, etTelepon;
    Button btnSave;
    DatabaseHelper dbHelper;
    String currentUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        dbHelper = new DatabaseHelper(this);
        etNama = findViewById(R.id.etEditNama);
        etPassword = findViewById(R.id.etEditPassword);
        etTelepon = findViewById(R.id.etEditTelepon);
        btnSave = findViewById(R.id.btnSaveProfile);

        currentUsername = getIntent().getStringExtra("USERNAME");

        Cursor cursor = dbHelper.getUserData(currentUsername);
        if (cursor != null && cursor.moveToFirst()) {
            etNama.setText(cursor.getString(2));
            etPassword.setText(cursor.getString(3));
            etTelepon.setText(cursor.getString(4));
            cursor.close();
        }

        btnSave.setOnClickListener(v -> {
            String newNama = etNama.getText().toString().trim();
            String newPass = etPassword.getText().toString().trim();
            String newTelp = etTelepon.getText().toString().trim();

            if (newNama.isEmpty() || newPass.isEmpty() || newTelp.isEmpty()) {
                Toast.makeText(this, "Semua field harus diisi", Toast.LENGTH_SHORT).show();
                return;
            }

            if (dbHelper.updateUser(currentUsername, newNama, newPass, newTelp)) {
                Toast.makeText(this, "Profil Berhasil Diperbarui", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Gagal memperbarui profil", Toast.LENGTH_SHORT).show();
            }
        });
    }
}