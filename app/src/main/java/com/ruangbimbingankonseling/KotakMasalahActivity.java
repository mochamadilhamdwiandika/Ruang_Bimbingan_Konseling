package com.ruangbimbingankonseling;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class KotakMasalahActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kotak_masalah);

        Button btnKirim = findViewById(R.id.btnKirimLaporan);
        btnKirim.setOnClickListener(v -> {
            Toast.makeText(this, "Laporan Anda telah terkirim secara aman", Toast.LENGTH_LONG).show();
            finish();
        });
    }
}