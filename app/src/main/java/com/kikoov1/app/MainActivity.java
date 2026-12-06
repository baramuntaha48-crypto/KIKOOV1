
package com.kikoov1.app;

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
        layout.setPadding(24, 30, 24, 20);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("KIKOOV1 AI");
        title.setTextSize(28);
        title.setTextColor(Color.BLACK);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Your Personal AI Assistant");
        subtitle.setTextSize(14);
        subtitle.setGravity(Gravity.CENTER);
        layout.addView(subtitle);

        EditText input = new EditText(this);
        input.setHint("Tanyakan sesuatu...");
        layout.addView(input);

        Button send = new Button(this);
        send.setText("Kirim");
        layout.addView(send);

        TextView answer = new TextView(this);
        answer.setText("Halo! Saya KIKOOV1. Ada yang bisa saya bantu?");
        answer.setTextSize(16);
        answer.setPadding(0, 30, 0, 0);
        layout.addView(answer);

        send.setOnClickListener(v -> {
            String question = input.getText().toString();
            if (!question.trim().isEmpty()) {
                answer.setText("KIKOOV1 menerima pesan: " + question);
                input.setText("");
            }
        });

        setContentView(layout);
    }
}
