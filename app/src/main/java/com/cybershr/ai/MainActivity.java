package com.cybershr.ai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.speech.RecognizerIntent;
import android.speech.tts.TextToSpeech;
import android.content.Intent;
import java.util.Locale;
import java.util.ArrayList;

public class MainActivity extends Activity {

    TextToSpeech speaker;
    TextView status;
    static final int VOICE_REQUEST = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        speaker = new TextToSpeech(this, result -> {
            if (result == TextToSpeech.SUCCESS) {
                speaker.setLanguage(new Locale("hi", "IN"));
            }
        });

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.BLACK);

        TextView title = new TextView(this);
        title.setText("CYBER SHR 1K AI");
        title.setTextColor(Color.GREEN);
        title.setTextSize(28);
        title.setGravity(Gravity.CENTER);

        status = new TextView(this);
        status.setText("SYSTEM READY");
        status.setTextColor(Color.GREEN);
        status.setTextSize(18);
        status.setGravity(Gravity.CENTER);

        Button voice = new Button(this);
        voice.setText("TALK TO CYBER SHR 1K");
        voice.setOnClickListener(v -> startVoice());

        layout.addView(title);
        layout.addView(status);
        layout.addView(voice);

        setContentView(layout);
    }

    void startVoice() {
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "hi-IN");

        try {
            startActivityForResult(intent, VOICE_REQUEST);
        } catch (Exception e) {
            status.setText("Voice recognition unavailable");
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == VOICE_REQUEST && resultCode == RESULT_OK && data != null) {
            ArrayList<String> results =
                    data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);

            if (results != null && !results.isEmpty()) {
                String command = results.get(0);
                status.setText("YOU SAID: " + command);

                if (speaker != null) {
                    speaker.speak("Aapne kaha " + command,
                            TextToSpeech.QUEUE_FLUSH, null, "reply");
                }
            }
        }
    }

    @Override
    protected void onDestroy() {
        if (speaker != null) {
            speaker.stop();
            speaker.shutdown();
        }
        super.onDestroy();
    }
}
