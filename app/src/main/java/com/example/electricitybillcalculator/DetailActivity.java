package com.example.electricitybillcalculator;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    TextView tvMonth;
    TextView tvUnit;
    TextView tvRebate;
    TextView tvTotal;
    TextView tvFinal;

    TextView tvMonthCard;
    TextView tvFinalCard;

    Button btnUpdate;
    Button btnDelete;
    Button btnBack;

    DatabaseHelper db;

    String recordId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        tvMonth = findViewById(R.id.tvMonth);
        tvUnit = findViewById(R.id.tvUnit);
        tvRebate = findViewById(R.id.tvRebate);
        tvTotal = findViewById(R.id.tvTotal);
        tvFinal = findViewById(R.id.tvFinal);

        tvMonthCard = findViewById(R.id.tvMonthCard);
        tvFinalCard = findViewById(R.id.tvFinalCard);

        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        btnBack = findViewById(R.id.btnBack);

        db = new DatabaseHelper(this);

        recordId = getIntent().getStringExtra("id");

        loadData();

        btnUpdate.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            DetailActivity.this,
                            UpdateActivity.class);

            intent.putExtra("id", recordId);

            startActivity(intent);
        });

        btnDelete.setOnClickListener(v -> {

            new AlertDialog.Builder(this)
                    .setTitle("Delete Record")
                    .setMessage("Are you sure you want to delete this record?")
                    .setPositiveButton("Yes", (dialog, which) -> {

                        db.deleteData(recordId);

                        Toast.makeText(
                                        this,
                                        "Record Deleted",
                                        Toast.LENGTH_SHORT)
                                .show();

                        finish();

                    })
                    .setNegativeButton("No", null)
                    .show();
        });

        btnBack.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();

        loadData();
    }

    private void loadData() {

        Cursor cursor = db.getOneData(recordId);

        if(cursor.moveToFirst()) {

            String month =
                    cursor.getString(1);

            String unit =
                    cursor.getString(2);

            String rebate =
                    cursor.getString(3);

            double total =
                    Double.parseDouble(
                            cursor.getString(4));

            double finalCost =
                    Double.parseDouble(
                            cursor.getString(5));

            tvMonth.setText(
                    "Month : " + month);

            tvUnit.setText(
                    "Unit Used : "
                            + unit
                            + " kWh");

            tvRebate.setText(
                    "Rebate : "
                            + rebate
                            + "%");

            tvTotal.setText(
                    "Total Charges : RM "
                            + String.format(
                            "%.2f",
                            total));

            tvFinal.setText(
                    "Final Cost : RM "
                            + String.format(
                            "%.2f",
                            finalCost));

            tvMonthCard.setText(month);

            tvFinalCard.setText(
                    "RM "
                            + String.format(
                            "%.2f",
                            finalCost));
        }

        cursor.close();
    }
}