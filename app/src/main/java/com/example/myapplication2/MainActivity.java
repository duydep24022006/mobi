package com.example.myapplication2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Spinner spinner;
    ListView listView;

    String[] loai = {"Đồ dùng", "Linh kiện"};

    String[] doDung = {"Sách", "Thước kẻ", "Bút chì", "Tẩy"};
    String[] linhKien = {"Tai nghe", "Ốp lưng", "Chuột", "USB", "Bàn phím"};

    String[] doDungImages = {
            "https://cdn-icons-png.flaticon.com/512/29/29302.png",
            "https://cdn-icons-png.flaticon.com/512/2942/2942189.png",
            "https://cdn-icons-png.flaticon.com/512/1828/1828919.png",
            "https://cdn-icons-png.flaticon.com/512/565/565547.png"
    };

    String[] linhKienImages = {
            "https://cdn-icons-png.flaticon.com/512/727/727245.png",
            "https://cdn-icons-png.flaticon.com/512/633/633611.png",
            "https://cdn-icons-png.flaticon.com/512/888/888879.png",
            "https://cdn-icons-png.flaticon.com/512/2920/2920244.png",
            "https://cdn-icons-png.flaticon.com/512/1041/1041916.png"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinner = findViewById(R.id.spinnerLoai);
        listView = findViewById(R.id.listView);

        ArrayAdapter<String> adapterLoai = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                loai
        );

        adapterLoai.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapterLoai);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (position == 0) {

                    ArrayAdapter<String> adapter = new ArrayAdapter<>(
                            MainActivity.this,
                            android.R.layout.simple_list_item_1,
                            doDung
                    );

                    listView.setAdapter(adapter);

                } else {

                    ArrayAdapter<String> adapter = new ArrayAdapter<>(
                            MainActivity.this,
                            android.R.layout.simple_list_item_1,
                            linhKien
                    );

                    listView.setAdapter(adapter);

                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {

            Intent intent = new Intent(MainActivity.this, DetailActivity.class);

            String name;
            String image;

            if (spinner.getSelectedItemPosition() == 0) {

                name = doDung[position];
                image = doDungImages[position];

            } else {

                name = linhKien[position];
                image = linhKienImages[position];

            }

            intent.putExtra("name", name);
            intent.putExtra("image", image);

            startActivity(intent);
        });
    }
}