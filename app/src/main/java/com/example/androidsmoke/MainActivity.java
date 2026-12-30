package com.example.androidsmoke;
import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.Gravity;

public final class MainActivity extends Activity {
    private int count = 0;
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        TextView status = new TextView(this);
        status.setText("Android build test: ready");
        status.setTextSize(22);
        Button button = new Button(this);
        button.setText("Test interaction");
        button.setOnClickListener(v -> status.setText("Clicks: " + ++count));
        layout.addView(status);
        layout.addView(button);
        setContentView(layout);
    }
}
