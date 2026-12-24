package com.example.machinemonitoringapp;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView dashboard = new TextView(this);
        dashboard.setText("Machine Monitoring App");
        dashboard.setTextSize(24);
        setContentView(dashboard);
    }
}
