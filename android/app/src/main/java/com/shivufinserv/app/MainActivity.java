package com.shivufinserv.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 50, 30, 30);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("SHIVU FINSERV");
        title.setTextSize(30);
        title.setTextColor(Color.rgb(20, 45, 90));
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("All Loan Facilities Available");
        subtitle.setTextSize(18);
        subtitle.setGravity(Gravity.CENTER);
        layout.addView(subtitle);

        String[] loans = {
            "Personal Loan",
            "Business Loan",
            "Home Loan",
            "Gold Loan"
        };

        for (String loan : loans) {
            Button button = new Button(this);
            button.setText(loan);
            layout.addView(button);
        }

        setContentView(layout);
    }
}
