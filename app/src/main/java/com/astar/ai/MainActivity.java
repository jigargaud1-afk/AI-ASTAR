package com.astar.ai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.content.Intent;
import android.speech.RecognizerIntent;
import java.util.ArrayList;

public class MainActivity extends Activity {

    LinearLayout messages;
    EditText input;
    ScrollView scroll;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.rgb(20,20,25));

        TextView header = new TextView(this);
        header.setText("✦  AI ASTAR");
        header.setTextSize(23);
        header.setTextColor(Color.WHITE);
        header.setPadding(20,25,20,25);
        header.setBackgroundColor(Color.rgb(30,30,38));

        scroll = new ScrollView(this);
        messages = new LinearLayout(this);
        messages.setOrientation(LinearLayout.VERTICAL);
        messages.setPadding(15,15,15,15);

        TextView welcome = new TextView(this);
        welcome.setText("Hello! I am AI ASTAR.\n\nHow can I help you today?");
        welcome.setTextSize(19);
        welcome.setTextColor(Color.WHITE);
        welcome.setPadding(15,25,15,25);
        messages.addView(welcome);

        scroll.addView(messages);

        LinearLayout bottom = new LinearLayout(this);
        bottom.setPadding(8,8,8,8);
        bottom.setGravity(Gravity.CENTER_VERTICAL);
        bottom.setBackgroundColor(Color.rgb(35,35,42));

        input = new EditText(this);
        input.setHint("Message AI ASTAR...");
        input.setTextColor(Color.WHITE);
        input.setHintTextColor(Color.GRAY);
        input.setSingleLine(true);
        input.setBackgroundColor(Color.TRANSPARENT);

        Button send = new Button(this);
        send.setText("➤");

        Button voice = new Button(this);
        voice.setText("🎤");

        bottom.addView(input,new LinearLayout.LayoutParams(0,65,1));
        bottom.addView(voice);
        bottom.addView(send);

        send.setOnClickListener(v -> sendMessage());

        voice.setOnClickListener(v -> {
            Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
            intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                    RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
            intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "hi-IN");
            try {
                startActivityForResult(intent, 100);
            } catch (Exception e) {
                Toast.makeText(this, "Voice unavailable", Toast.LENGTH_SHORT).show();
            }
        });

        root.addView(header);
        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        root.addView(bottom);

        setContentView(root);
Button floating = new Button(this);
floating.setText("Start Floating Icon");

root.addView(floating);

floating.setOnClickListener(v -> {
    if (android.os.Build.VERSION.SDK_INT >= 23 &&
            !android.provider.Settings.canDrawOverlays(this)) {

        Intent permissionIntent = new Intent(
                android.provider.Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                android.net.Uri.parse("package:" + getPackageName())
        );

        startActivity(permissionIntent);

    } else {
        Intent serviceIntent = new Intent(this, FloatingService.class);
        startService(serviceIntent);
        Toast.makeText(this, "AI ASTAR Floating Started", Toast.LENGTH_SHORT).show();
    }
});    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100 && resultCode == RESULT_OK && data != null) {
            ArrayList<String> results = data.getStringArrayListExtra(
                    RecognizerIntent.EXTRA_RESULTS);
            if (results != null && !results.isEmpty()) {
                input.setText(results.get(0));
                sendMessage();
            }
        }
    }

    void sendMessage() {
        String text = input.getText().toString().trim();

        if(text.isEmpty()) return;

        TextView message = new TextView(this);
        message.setText("You: " + text);
        message.setTextSize(16);
        message.setTextColor(Color.WHITE);
        message.setPadding(15,15,15,15);

        messages.addView(message);

        input.setText("");

        scroll.post(() -> scroll.fullScroll(ScrollView.FOCUS_DOWN));
    }
}
