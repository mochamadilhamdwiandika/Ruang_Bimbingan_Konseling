package com.ruangbimbingankonseling;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    private EditText etNama, etKelas;
    private Button btnMasuk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etNama = findViewById(R.id.etNama);
        etKelas = findViewById(R.id.etKelas);
        btnMasuk = findViewById(R.id.btnMasuk);

        btnMasuk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nama = etNama.getText().toString();
                String kelas = etKelas.getText().toString();

                if (!nama.isEmpty() && !kelas.isEmpty()) {
                    // Berpindah ke MainActivity sambil membawa data nama
                    Intent intent = new Intent(RegisterActivity.this, MainActivity.class);
                    intent.putExtra("USER_NAME", nama);
                    startActivity(intent);
                    finish(); // Menutup activity registrasi agar tidak bisa kembali ke sini
                } else {
                    Toast.makeText(RegisterActivity.this, "Mohon isi data diri Anda", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}