package com.example.megaweatherapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import org.jetbrains.annotations.NotNull;

import static com.example.megaweatherapp.StringCleaner.clean;

public class MainActivity extends AppCompatActivity {
    private EditText editCity;
    private RadioGroup radioGroupPeriod;
    private Button buttonOpen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        URLBuilder.init(this);

        setContentView(R.layout.activity_main);

        editCity = findViewById(R.id.editCity);
        radioGroupPeriod = findViewById(R.id.radioGroupPeriod);
        buttonOpen = findViewById(R.id.buttonOpen);

        buttonOpen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String city = clean(editCity.getText().toString());
                if (city.isEmpty()) {
                    Toast.makeText(MainActivity.this, R.string.error_city_empty, Toast.LENGTH_SHORT).show();
                    return;
                }

                int selectedId = radioGroupPeriod.getCheckedRadioButtonId();
                String period = processPeriodByButtonId(selectedId);

                String url = URLBuilder.buildUrl(city, period);

                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(intent);
            }
        });
    }

    @NotNull
    private String processPeriodByButtonId(int id) {
        if (id == R.id.radioToday) {
            return "today";
        } else if (id == R.id.radioTomorrow) {
            return "tomorrow";
        } else if (id == R.id.radioWeek) {
            return "week";
        } else {
            return "today";
        }
    }
}