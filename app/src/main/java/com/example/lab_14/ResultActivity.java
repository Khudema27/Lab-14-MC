package com.example.lab_14;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView txt = findViewById(R.id.txtResult);

        String data =
                "Name: " + getIntent().getStringExtra("name") + "\n\n" +
                        "Gender: " + getIntent().getStringExtra("gender") + "\n\n" +
                        "Skills: " + getIntent().getStringExtra("skills") + "\n\n" +
                        "Date: " + getIntent().getStringExtra("date") + "\n\n" +
                        "Time: " + getIntent().getStringExtra("time");

        txt.setText(data);
    }
}
