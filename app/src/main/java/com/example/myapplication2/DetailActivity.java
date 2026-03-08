package com.example.myapplication2;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

public class DetailActivity extends AppCompatActivity {

    TextView txtName;
    ImageView imgFood;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        txtName = findViewById(R.id.txtName);
        imgFood = findViewById(R.id.imgFood);

        String name = getIntent().getStringExtra("name");
        String image = getIntent().getStringExtra("image");

        txtName.setText("Bạn chọn: " + name);

        Glide.with(this)
                .load(image)
                .into(imgFood);
    }
}