package com.rohit.sqliteassignment;



import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_dashboard);

        TextView tv = findViewById(R.id.tvWelcome);

        tv.setText("Welcome, " +
                getIntent().getStringExtra("name") +
                "\nSemester: " +
                getIntent().getStringExtra("semester") +
                "\nProgram: " +
                getIntent().getStringExtra("program"));
    }
}
