package com.example.lab2b_iman;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class NewActivity extends AppCompatActivity {

    TextView textView;
    ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_new);

        textView = findViewById(R.id.textView_id);
        imageView = findViewById(R.id.imag_id);

        Intent intent = getIntent();
        String title = intent.getStringExtra("title");
        String subTitle = intent.getStringExtra("subTitle");
        int image = intent.getIntExtra("image", 0);

        imageView.setImageResource(image);
        textView.setText("Title: " + title + "\nSubTitle: " + subTitle);
    }
}