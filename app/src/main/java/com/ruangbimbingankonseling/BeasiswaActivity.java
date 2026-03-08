package com.ruangbimbingankonseling;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class BeasiswaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_beasiswa);

        // Memberikan judul di ActionBar (Bagian atas)
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Informasi Beasiswa");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Tombol kembali
        }

        CardView card1 = findViewById(R.id.cardBeasiswa1);
        CardView card2 = findViewById(R.id.cardBeasiswa2);

        card1.setOnClickListener(v -> {
            Toast.makeText(this, "Membuka detail Beasiswa Indonesia Maju...", Toast.LENGTH_SHORT).show();
        });

        card2.setOnClickListener(v -> {
            Toast.makeText(this, "Membuka detail KIP Kuliah...", Toast.LENGTH_SHORT).show();
        });
    }

    // Fungsi agar tombol 'Back' di atas berfungsi
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}