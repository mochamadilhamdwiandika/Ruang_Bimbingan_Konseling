package com.ruangbimbingankonseling;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class KonselingActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_konseling);

        Button btnKirim = findViewById(R.id.btnKirimJadwal);
        btnKirim.setOnClickListener(v -> {
            Toast.makeText(this, "Permohonan jadwal telah dikirim ke Guru BK", Toast.LENGTH_LONG).show();
            finish();
        });
    }
}