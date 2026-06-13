package com.example.electricitybillcalculator;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Spinner spMonth;
    EditText etUnit;
    SeekBar seekRebate;

    TextView tvRebate;
    TextView tvTotal;
    TextView tvFinal;

    Button btnBack;
    Button btnCalculateSave;
    DatabaseHelper db;

    double totalCharges = 0;
    double finalCost = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spMonth = findViewById(R.id.spMonth);
        etUnit = findViewById(R.id.etUnit);
        seekRebate = findViewById(R.id.seekRebate);
        btnBack = findViewById(R.id.btnBack);
        tvRebate = findViewById(R.id.tvRebate);
        tvTotal = findViewById(R.id.tvTotal);
        tvFinal = findViewById(R.id.tvFinal);

        btnCalculateSave = findViewById(R.id.btnCalculateSave);


        db = new DatabaseHelper(this);

        String[] months = {
                "January","February","March",
                "April","May","June",
                "July","August","September",
                "October","November","December"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        months);

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spMonth.setAdapter(adapter);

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
                    public void onStartTrackingTouch(SeekBar seekBar) {}

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {}
                });

        btnCalculateSave.setOnClickListener(v -> {

            calculateBill();

            if(finalCost > 0){
                saveRecord();
            }

        });

        btnBack.setOnClickListener(v -> finish());
    }

    private void calculateBill() {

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

        totalCharges =
                calculateCharges(unit);

        int rebate =
                seekRebate.getProgress();

        finalCost =
                totalCharges -
                        (totalCharges * rebate / 100.0);

        tvTotal.setText(
                "Total Charges : RM "
                        + String.format("%.2f",
                        totalCharges));

        tvFinal.setText(
                "Final Cost : RM "
                        + String.format("%.2f",
                        finalCost));
    }

    private double calculateCharges(int unit) {

        double total = 0;

        if(unit <= 200) {

            total =
                    unit * 0.218;
        }

        else if(unit <= 300) {

            total =
                    (200 * 0.218)
                            +
                            ((unit - 200)
                                    * 0.334);
        }

        else if(unit <= 600) {

            total =
                    (200 * 0.218)
                            +
                            (100 * 0.334)
                            +
                            ((unit - 300)
                                    * 0.516);
        }

        else {

            total =
                    (200 * 0.218)
                            +
                            (100 * 0.334)
                            +
                            (300 * 0.516)
                            +
                            ((unit - 600)
                                    * 0.546);
        }

        return total;
    }

    private void saveRecord() {

        String unitText =
                etUnit.getText().toString();

        if(unitText.isEmpty()) {

            Toast.makeText(
                            this,
                            "Calculate first",
                            Toast.LENGTH_SHORT)
                    .show();

            return;
        }

        String month =
                spMonth.getSelectedItem()
                        .toString();

        int unit =
                Integer.parseInt(unitText);

        double rebate =
                seekRebate.getProgress();

        boolean result =
                db.insertData(
                        month,
                        unit,
                        rebate,
                        totalCharges,
                        finalCost);

        if(result) {

            Toast.makeText(
                            this,
                            "Record Saved",
                            Toast.LENGTH_SHORT)
                    .show();
            finish();
        }

        else {

            Toast.makeText(
                            this,
                            "Save Failed",
                            Toast.LENGTH_SHORT)
                    .show();
        }
    }
}