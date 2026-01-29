package com.example.android.materialme;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NavUtils;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        try {
            ImageView sportsImage = findViewById(R.id.sportsImageDetail);
            TextView titleText = findViewById(R.id.titleDetail);
            TextView infoText = findViewById(R.id.subTitleDetail);

            Intent intent = getIntent();
            String title = intent.getStringExtra("title");
            int imageRes = intent.getIntExtra("image_resource", 0);
            String info = intent.getStringExtra("info");

            if (title != null && titleText != null) {
                titleText.setText(title);
                if (getSupportActionBar() != null) getSupportActionBar().setTitle(title);
            }
            if (info != null && infoText != null) infoText.setText(info);

            if (imageRes != 0 && sportsImage != null) {
                try {
                    sportsImage.setImageResource(imageRes);
                } catch (Exception e) {
                    android.widget.Toast.makeText(this, "Error al cargar imagen: " + e.getMessage(), android.widget.Toast.LENGTH_LONG).show();
                }
            }

            // Enable Up button
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        } catch (Throwable t) {
            String msg = t.getClass().getSimpleName() + ": " + t.getMessage();
            android.widget.Toast.makeText(this, "Error en DetailActivity: " + msg, android.widget.Toast.LENGTH_LONG).show();
            t.printStackTrace();
            finish();
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            try {
                NavUtils.navigateUpFromSameTask(this);
            } catch (Exception e) {
                finish();
            }
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}

