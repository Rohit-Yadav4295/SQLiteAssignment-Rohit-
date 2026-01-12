package com.rohit.sqliteassignment;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class StudentListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<StudentModel> list;
    DBHelper db;
    StudentAdapter adapter; // 👈 Declare as field

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_list);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        list = new ArrayList<>();
        db = new DBHelper(this);

        loadStudents(); // Load data

        adapter = new StudentAdapter(list, new StudentAdapter.ClickListener() {
            @Override
            public void onClick(StudentModel s) {
                Intent i = new Intent(StudentListActivity.this, DashboardActivity.class);
                i.putExtra("name", s.name);
                i.putExtra("program", s.program);
                i.putExtra("semester", s.semester);
                startActivity(i);
            }

            @Override
            public void onDelete(StudentModel s) {
                db.getWritableDatabase().delete(
                        DBHelper.TABLE_NAME,
                        "student_code = ?",
                        new String[]{s.code}
                );
                list.remove(s);
                adapter.notifyDataSetChanged(); // Now accessible
            }
        });

        recyclerView.setAdapter(adapter);
    }

    private void loadStudents() {
        list.clear();
        Cursor cursor = db.getAllStudents();
        Toast.makeText(this, "Total records = " + cursor.getCount(), Toast.LENGTH_LONG).show();

        while (cursor.moveToNext()) {
            list.add(new StudentModel(
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5)
            ));
        }
        cursor.close();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadStudents(); // Reload data
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}