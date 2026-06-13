package com.example.electricitybillcalculator;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class UpdateActivity extends AppCompatActivity {

    Spinner spMonth;
    EditText etUnit;
    SeekBar seekRebate;
    TextView tvRebate;
    Button btnSaveUpdate;
    Button btnBack;
    DatabaseHelper db;
    String recordId;

    String[] months = {
            "January","February","March",
            "April","May","June",
            "July","August","September",
            "October","November","December"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update);

        spMonth = findViewById(R.id.spMonth);
        etUnit = findViewById(R.id.etUnit);
        seekRebate = findViewById(R.id.seekRebate);
        tvRebate = findViewById(R.id.tvRebate);

        btnSaveUpdate = findViewById(R.id.btnSaveUpdate);
        btnBack = findViewById(R.id.btnBack);

        db = new DatabaseHelper(this);

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        months);

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spMonth.setAdapter(adapter);

        recordId =
                getIntent().getStringExtra("id");

        loadData();

        seekRebate.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar,
                            int progress,
                            boolean fromUser) {

                        tvRebate.setText(progress + "%");
                    }

                    @Override
                    public void onStartTrackingTouch(
                            SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(
                            SeekBar seekBar) {
                    }
                });

        btnSaveUpdate.setOnClickListener(v -> {

            String unitText =
                    etUnit.getText().toString();

            if(unitText.isEmpty()) {

                etUnit.setError(
                        "Please enter unit used");

                return;
            }

            int unit =
                    Integer.parseInt(unitText);

            if(unit < 1 || unit > 1000) {

                etUnit.setError(
                        "Unit must be between 1 and 1000");

                return;
            }

            int rebate =
                    seekRebate.getProgress();

            double total =
                    calculateCharges(unit);

            double finalCost =
                    total - (total * rebate / 100.0);

            db.updateData(
                    recordId,
                    spMonth.getSelectedItem().toString(),
                    unit,
                    rebate,
                    total,
                    finalCost);

            Toast.makeText(
                            this,
                            "Record Updated",
                            Toast.LENGTH_SHORT)
                    .show();

            finish();
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private void loadData() {

        Cursor cursor =
                db.getOneData(recordId);

        if(cursor.moveToFirst()) {

            String month =
                    cursor.getString(1);

            int unit =
                    cursor.getInt(2);

            int rebate =
                    (int) cursor.getDouble(3);

            etUnit.setText(
                    String.valueOf(unit));

            seekRebate.setProgress(rebate);

            tvRebate.setText(
                    rebate + "%");

            for(int i = 0; i < months.length; i++) {

                if(months[i].equals(month)) {

                    spMonth.setSelection(i);
                    break;
                }
            }
        }
    }

    private double calculateCharges(int unit) {

        double total = 0;

        if(unit <= 200)
            total = unit * 0.218;

        else if(unit <= 300)
            total = (200 * 0.218)
                    + ((unit - 200) * 0.334);

        else if(unit <= 600)
            total = (200 * 0.218)
                    + (100 * 0.334)
                    + ((unit - 300) * 0.516);

        else
            total = (200 * 0.218)
                    + (100 * 0.334)
                    + (300 * 0.516)
                    + ((unit - 600) * 0.546);

        return total;
    }

}
