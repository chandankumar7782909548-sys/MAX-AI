
package com.chandan.maxai;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.speech.RecognizerIntent;
import android.speech.tts.TextToSpeech;
import android.widget.*;
import android.view.Gravity;
import java.util.*;

public class MainActivity extends Activity {

    TextToSpeech tts;
    TextView status;
    final int SPEECH_CODE = 101;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30,30,30,30);
        layout.setBackgroundColor(0xFF101827);

        TextView title = new TextView(this);
        title.setText("MAX AI");
        title.setTextSize(36);
        title.setTextColor(0xFFFFFFFF);
        layout.addView(title);

        status = new TextView(this);
        status.setText("MAX AI तैयार है");
        status.setTextColor(0xFFFFFFFF);
        status.setTextSize(18);
        layout.addView(status);

        Button mic = new Button(this);
        mic.setText("🎙 बोलिए MAX AI");
        layout.addView(mic);
        mic.setOnClickListener(v -> listen());

        setContentView(layout);

        tts = new TextToSpeech(this, result -> {
            if(result == TextToSpeech.SUCCESS) {
                tts.setLanguage(new Locale("hi","IN"));
                speak("नमस्ते Chandan! MAX AI तैयार है।");
            }
        });
    }

    void listen() {
        Intent intent = new Intent(
            RecognizerIntent.ACTION_RECOGNIZE_SPEECH
        );
        intent.putExtra(
            RecognizerIntent.EXTRA_LANGUAGE_MODEL,
            RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
        );
        intent.putExtra(
            RecognizerIntent.EXTRA_LANGUAGE,
            "hi-IN"
        );
        try {
            startActivityForResult(intent,SPEECH_CODE);
        } catch(Exception e) {
            speak("Voice सुविधा उपलब्ध नहीं है।");
        }
    }

    @Override
    protected void onActivityResult(int requestCode,
        int resultCode, Intent data) {
        super.onActivityResult(requestCode,resultCode,data);

        if(requestCode == SPEECH_CODE &&
            resultCode == RESULT_OK && data != null) {

            ArrayList<String> results =
                data.getStringArrayListExtra(
                    RecognizerIntent.EXTRA_RESULTS
                );

            if(results != null && !results.isEmpty()) {
                process(results.get(0).toLowerCase());
            }
        }
    }

    void process(String command) {

        if(command.contains("youtube")) {
            open("https://www.youtube.com");
        }
        else if(command.contains("instagram")) {
            open("https://www.instagram.com");
        }
        else if(command.contains("whatsapp")) {
            open("https://www.whatsapp.com");
        }
        else if(command.contains("facebook")) {
            open("https://www.facebook.com");
        }
        else if(command.contains("chrome")) {
            open("https://www.google.com");
        }
        else if(command.contains("call") ||
                command.contains("कॉल")) {
            startActivity(new Intent(
                Intent.ACTION_DIAL,
                Uri.parse("tel:")
            ));
            speak("डायलर खोल रहा हूं।");
        }
        else {
            speak("यह कमांड अभी उपलब्ध नहीं है।");
        }
    }

    void open(String url) {
        startActivity(new Intent(
            Intent.ACTION_VIEW,
            Uri.parse(url)
        ));
        speak("ऐप खोल रहा हूं।");
    }

    void speak(String message) {
        status.setText(message);
        if(tts != null) {
            tts.speak(message,
                TextToSpeech.QUEUE_FLUSH,null,"MAX");
        }
    }

    @Override
    protected void onDestroy() {
        if(tts != null) tts.shutdown();
        super.onDestroy();
    }
              }
