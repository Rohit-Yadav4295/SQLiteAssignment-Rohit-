package com.rohit.sqliteassignment;



import android.app.Dialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DBHelper(this);

        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnView = findViewById(R.id.btnView);

        btnAdd.setOnClickListener(v -> openDialog());
        btnView.setOnClickListener(v ->
                startActivity(new Intent(this, StudentListActivity.class)));
    }

    private void openDialog() {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_add_student);

        EditText etName = dialog.findViewById(R.id.etName);
        EditText etProgram = dialog.findViewById(R.id.etProgram);
        EditText etEmail = dialog.findViewById(R.id.etEmail);
        EditText etCode = dialog.findViewById(R.id.etCode);
        EditText etSemester = dialog.findViewById(R.id.etSemester);
        Button btnSave = dialog.findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {
            boolean inserted = dbHelper.insertStudent(
                    etName.getText().toString(),
                    etProgram.getText().toString(),
                    etEmail.getText().toString(),
                    etCode.getText().toString(),
                     etSemester.getText().toString()
            );

            if (inserted) {
                Toast.makeText(this, "Student Saved", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            }
        });

        dialog.show();
    }
}
