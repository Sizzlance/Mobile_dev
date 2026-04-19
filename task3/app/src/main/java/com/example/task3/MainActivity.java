package com.example.task3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends AppCompatActivity {

    private MainViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        viewModel = new ViewModelProvider(this).get(MainViewModel.class);

        Button btnSend = findViewById(R.id.btnSend);
        Button btnUpload = findViewById(R.id.btnUpload);

        btnSend.setOnClickListener(v -> {
            viewModel.sendData();
            Toast.makeText(this, "Запрос отправлен! Проверь Logcat", Toast.LENGTH_SHORT).show();
        });

        btnUpload.setOnClickListener(v -> {
            byte[] mockImage = new byte[1024];
            viewModel.uploadImage(mockImage);
            Toast.makeText(this, "Загрузка фото запущена!", Toast.LENGTH_SHORT).show();
        });
    }
}