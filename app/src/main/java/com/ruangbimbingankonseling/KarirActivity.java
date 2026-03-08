package com.ruangbimbingankonseling;

// <--- SESUAIKAN DENGAN NAMA PACKAGE ANDA

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class KarirActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_karir);

        // Memberikan judul di ActionBar agar user tahu mereka di halaman Karir
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Bimbingan Karir");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        Button btnTes = findViewById(R.id.btnTesMinat);
        btnTes.setOnClickListener(v -> {
            Toast.makeText(this, "Fitur tes minat akan segera hadir!", Toast.LENGTH_SHORT).show();
        });
    }

    // Fungsi tombol kembali (Back)
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}