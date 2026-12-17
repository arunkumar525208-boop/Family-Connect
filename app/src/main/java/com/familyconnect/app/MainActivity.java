package com.familyconnect.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("Family Connect");
        title.setTextSize(30);
        title.setTextColor(Color.BLUE);
        title.setGravity(Gravity.CENTER);

        TextView message = new TextView(this);
        message.setText("Welcome to Family Connect!");
        message.setTextSize(18);
        message.setTextColor(Color.BLACK);
        message.setGravity(Gravity.CENTER);
        message.setPadding(0, 30, 0, 0);

        layout.addView(title);
        layout.addView(message);

        setContentView(layout);
    }
}
