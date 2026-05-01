// java/com/example/crudapp/MainActivity.java
package com.example.crudapp;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etId, etName, etAge;
    Button btnInsert, btnUpdate, btnDelete, btnView;
    TextView tvResult;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etId     = findViewById(R.id.etId);
        etName   = findViewById(R.id.etName);
        etAge    = findViewById(R.id.etAge);
        btnInsert = findViewById(R.id.btnInsert);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        btnView   = findViewById(R.id.btnView);
        tvResult  = findViewById(R.id.tvResult);

        dbHelper = new DatabaseHelper(this);

        // Step 8: Handle button clicks and perform Insert, Update, Delete, View
        btnInsert.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String ageStr = etAge.getText().toString().trim();
            if (name.isEmpty() || ageStr.isEmpty()) {
                Toast.makeText(this, "Enter name and age", Toast.LENGTH_SHORT).show();
                return;
            }
            boolean result = dbHelper.insertUser(name, Integer.parseInt(ageStr));
            Toast.makeText(this, result ? "Inserted successfully" : "Insert failed",
                    Toast.LENGTH_SHORT).show();
        });

        btnUpdate.setOnClickListener(v -> {
            String idStr = etId.getText().toString().trim();
            String name  = etName.getText().toString().trim();
            String ageStr = etAge.getText().toString().trim();
            if (idStr.isEmpty() || name.isEmpty() || ageStr.isEmpty()) {
                Toast.makeText(this, "Enter ID, name and age", Toast.LENGTH_SHORT).show();
                return;
            }
            boolean result = dbHelper.updateUser(Integer.parseInt(idStr), name,
                    Integer.parseInt(ageStr));
            Toast.makeText(this, result ? "Updated successfully" : "Update failed",
                    Toast.LENGTH_SHORT).show();
        });

        btnDelete.setOnClickListener(v -> {
            String idStr = etId.getText().toString().trim();
            if (idStr.isEmpty()) {
                Toast.makeText(this, "Enter ID to delete", Toast.LENGTH_SHORT).show();
                return;
            }
            boolean result = dbHelper.deleteUser(Integer.parseInt(idStr));
            Toast.makeText(this, result ? "Deleted successfully" : "Delete failed",
                    Toast.LENGTH_SHORT).show();
        });

        btnView.setOnClickListener(v -> {
            String data = dbHelper.getAllUsers();
            tvResult.setText(data);
        });
    }
}