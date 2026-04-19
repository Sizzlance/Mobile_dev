package com.example.task1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import okhttp3.*;
import org.jetbrains.annotations.NotNull;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    private static final OkHttpClient client = new OkHttpClient();
    private static final String getURL = "https://httpbin.org/get";
    private static final String postURL = "https://httpbin.org/post";

    private TextView resultTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        resultTextView = findViewById(R.id.resultTextView);
        Button btnGet = findViewById(R.id.btnGet);
        Button btnPost = findViewById(R.id.btnPost);

        btnGet.setOnClickListener(v -> {
            resultTextView.setText("Starting GET request...");
            get();
        });

        btnPost.setOnClickListener(v -> {
            resultTextView.setText("Starting POST request...");
            post();
        });
    }

    public void get() {
        Request request = new Request.Builder()
                .url(getURL)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NotNull Call call, @NotNull IOException e) {
                updateUI("Error: " + e.getMessage());
            }

            @Override
            public void onResponse(@NotNull Call call, @NotNull Response response) throws IOException {
                if (response.isSuccessful()) {
                    final String responseData = response.body().string();
                    updateUI("Result GET: " + responseData);
                }
            }
        });
    }

    public void post() {
        RequestBody formBody = new FormBody.Builder()
                .add("key_name", "demo_value")
                .build();

        Request request = new Request.Builder()
                .url(postURL)
                .post(formBody)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NotNull Call call, @NotNull IOException e) {
                updateUI("Error: " + e.getMessage());
            }

            @Override
            public void onResponse(@NotNull Call call, @NotNull Response response) throws IOException {
                if (response.isSuccessful()) {
                    final String responseData = response.body().string();
                    updateUI("Result POST: " + responseData);
                }
            }
        });
    }

    private void updateUI(final String text) {
        runOnUiThread(() -> resultTextView.setText(text));
    }
}