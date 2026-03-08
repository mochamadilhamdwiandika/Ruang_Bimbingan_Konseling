package com.ruangbimbingankonseling;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvWelcome;
    private Button btnIndividu, btnKarir, btnKotak, btnBeasiswa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvWelcome = findViewById(R.id.tvWelcome);
        btnIndividu = findViewById(R.id.btnKonselingIndividu);
        btnKarir = findViewById(R.id.btnBimbinganKarir);
        btnKotak = findViewById(R.id.btnKotakMasalah);
        btnBeasiswa = findViewById(R.id.btnInformasiBeasiswa);

        // Mengambil data nama dari Intent
        String namaSiswa = getIntent().getStringExtra("USER_NAME");
        tvWelcome.setText("Selamat Datang, " + namaSiswa + "!");

        // Logika klik sederhana
        findViewById(R.id.btnKonselingIndividu).setOnClickListener(v ->
                startActivity(new Intent(this, KonselingActivity.class)));
        findViewById(R.id.btnBimbinganKarir).setOnClickListener(v ->
                startActivity(new Intent(this, KarirActivity.class)));
        findViewById(R.id.btnKotakMasalah).setOnClickListener(v ->
                startActivity(new Intent(this, KotakMasalahActivity.class)));
        findViewById(R.id.btnInformasiBeasiswa).setOnClickListener(v ->
                startActivity(new Intent(this, BeasiswaActivity.class)));
    }
}