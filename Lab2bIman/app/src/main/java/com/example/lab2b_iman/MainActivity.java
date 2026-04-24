package com.example.lab2b_iman;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ListView listView;

    String[] title = {"GitHub", "Gmail", "Instagram", "Twitter", "Classroom"};
    String[] subTitle = {"Download Github App", "Download Gmail App", "Download Instagram App", "Download Twitter App", "Download Classroom App"};
    Integer[] imageID = {
            R.drawable.github,
            R.drawable.gmail,
            R.drawable.instagram,
            R.drawable.twitter,
            R.drawable.classroom,
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView_id);

        MyListAdapter adapter = new MyListAdapter(
                MainActivity.this,
                title,
                subTitle,
                imageID
        );

        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(MainActivity.this, NewActivity.class);
            intent.putExtra("title", title[position]);
            intent.putExtra("subTitle", subTitle[position]);
            intent.putExtra("image", imageID[position]);
            startActivity(intent);
        });
    }
}