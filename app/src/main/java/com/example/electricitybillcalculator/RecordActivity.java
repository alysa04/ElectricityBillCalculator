package com.example.electricitybillcalculator;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class RecordActivity extends AppCompatActivity {

    ListView listView;

    DatabaseHelper db;

    ArrayList<String> listData;
    ArrayList<String> idList;
    FloatingActionButton fabAdd;
    Button btnAbout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_record);

        listView = findViewById(R.id.listView);
        fabAdd = findViewById(R.id.fabAdd);
        btnAbout = findViewById(R.id.btnAbout);

        db = new DatabaseHelper(this);

        listData = new ArrayList<>();
        idList = new ArrayList<>();

        loadData();

        listView.setOnItemClickListener(
                (parent, view, position, id) -> {

                    Intent intent =
                            new Intent(
                                    RecordActivity.this,
                                    DetailActivity.class);

                    intent.putExtra(
                            "id",
                            idList.get(position));

                    startActivity(intent);
                });

        fabAdd.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            RecordActivity.this,
                            MainActivity.class);

            startActivity(intent);
        });

        btnAbout.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            RecordActivity.this,
                            AboutActivity.class);

            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        listData.clear();
        idList.clear();

        loadData();
    }
    private void loadData() {

        Cursor cursor =
                db.getAllData();

        while(cursor.moveToNext()) {

            idList.add(
                    cursor.getString(0));

            String month =
                    cursor.getString(1);

            String finalCost =
                    cursor.getString(5);

            listData.add(
                    month +
                            " - RM " +
                            String.format("%.2f",
                                    Double.parseDouble(finalCost)));
        }

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        listData);

        listView.setAdapter(adapter);
    }
}