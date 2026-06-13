package com.example.electricitybillcalculator;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    TextView tvWebsite;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        tvWebsite = findViewById(R.id.tvWebsite);
        btnBack = findViewById(R.id.btnBack);

        tvWebsite.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse(
                                    "https://github.com/alysa04/ElectricityBillCalculator"));

            startActivity(intent);
        });

        btnBack.setOnClickListener(v -> finish());
    }
}