package com.example.lab_14;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.*;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class MainActivity extends AppCompatActivity {

    EditText etName;
    RadioGroup radioGroup;
    CheckBox cbJava, cbAndroid;
    TextView txtDate, txtTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        radioGroup = findViewById(R.id.radioGroup);
        cbJava = findViewById(R.id.cbJava);
        cbAndroid = findViewById(R.id.cbAndroid);
        txtDate = findViewById(R.id.txtDate);
        txtTime = findViewById(R.id.txtTime);

        // Back press confirmation
        getOnBackPressedDispatcher().addCallback(this,
                new OnBackPressedCallback(true) {
                    @Override
                    public void handleOnBackPressed() {
                        new AlertDialog.Builder(MainActivity.this)
                                .setTitle("Exit")
                                .setMessage("Do you want to exit?")
                                .setPositiveButton("Yes", (d,w)->finish())
                                .setNegativeButton("No", null)
                                .show();
                    }
                });
    }

    public void pickDate(View v) {
        Calendar c = Calendar.getInstance();
        new DatePickerDialog(this,
                (d,y,m,day)-> txtDate.setText(day+"/"+(m+1)+"/"+y),
                c.get(Calendar.YEAR),
                c.get(Calendar.MONTH),
                c.get(Calendar.DAY_OF_MONTH)).show();
    }

    public void pickTime(View v) {
        Calendar c = Calendar.getInstance();
        new TimePickerDialog(this,
                (t,h,min)-> txtTime.setText(h+":"+min),
                c.get(Calendar.HOUR_OF_DAY),
                c.get(Calendar.MINUTE),
                true).show();
    }

    // Fixed Terms & Conditions method
    public void openTerms(View v) {
        AlertDialog dialog = new AlertDialog.Builder(this).create();
        WebView webView = new WebView(this);

        // Load HTML from assets folder
        webView.loadUrl("file:///android_asset/terms.html");

        dialog.setView(webView);
        dialog.show();
    }

    public void submitData(View v) {
        if (etName.getText().toString().isEmpty()) {
            etName.setError("Enter name");
            return;
        }

        new SweetAlertDialog(this, SweetAlertDialog.SUCCESS_TYPE)
                .setTitleText("Submitted!")
                .setContentText("Moving to next page")
                .setConfirmClickListener(sDialog -> {
                    sDialog.dismissWithAnimation();
                    sendData();
                })
                .show();
    }

    private void sendData() {
        String skills = "";
        if (cbJava.isChecked()) skills += "Java ";
        if (cbAndroid.isChecked()) skills += "Android ";

        int id = radioGroup.getCheckedRadioButtonId();
        RadioButton rb = findViewById(id);

        Intent i = new Intent(this, com.example.lab_14.ResultActivity.class);
        i.putExtra("name", etName.getText().toString());
        i.putExtra("gender", rb.getText().toString());
        i.putExtra("skills", skills);
        i.putExtra("date", txtDate.getText().toString());
        i.putExtra("time", txtTime.getText().toString());
        startActivity(i);
    }
}
