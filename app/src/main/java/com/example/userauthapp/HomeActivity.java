package com.example.userauthapp;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    TextView tvWelcome, tvNama, tvTelepon;
    Button btnEditProfile;
    DatabaseHelper dbHelper;
    String currentUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        dbHelper = new DatabaseHelper(this);
        tvWelcome = findViewById(R.id.tvWelcome);
        tvNama = findViewById(R.id.tvNama);
        tvTelepon = findViewById(R.id.tvTelepon);
        btnEditProfile = findViewById(R.id.btnEditProfile);

        currentUsername = getIntent().getStringExtra("USERNAME");

        if (currentUsername != null) {
            tvWelcome.setText("Selamat Datang, " + currentUsername);
        }

        btnEditProfile.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, EditProfileActivity.class);
            intent.putExtra("USERNAME", currentUsername);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        Cursor cursor = dbHelper.getUserData(currentUsername);
        if (cursor != null && cursor.moveToFirst()) {
            tvNama.setText(cursor.getString(2));
            tvTelepon.setText(cursor.getString(4));
            cursor.close();
        }
    }
}