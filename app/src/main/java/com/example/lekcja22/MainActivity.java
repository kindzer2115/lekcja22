package com.example.lekcja22;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private ConstraintLayout mainLayout;
    private TextView counterText;
    private ImageView imageView;
    private int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);


        setSupportActionBar(toolbar);
        mainLayout = findViewById(R.id.main_layout);
        mainLayout = findViewById(R.id.main_layout);
        counterText = findViewById(R.id.counterText);
        imageView = findViewById(R.id.myImageView);
        Button btnIncrement = findViewById(R.id.btnIncrement);

        // Obsługa przycisku licznika (Zadanie 3)
        btnIncrement.setOnClickListener(v -> {
            count++;
            counterText.setText(String.valueOf(count));
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        // Zadanie 1: Ulubione
        if (id == R.id.action_favorite) {
            Toast.makeText(this, "Dodano do ulubionych", Toast.LENGTH_SHORT).show();
            return true;
        }

        // Zadanie 2: Kolory tła
        else if (id == R.id.bg_red) {
            mainLayout.setBackgroundColor(Color.RED);
            return true;
        } else if (id == R.id.bg_green) {
            mainLayout.setBackgroundColor(Color.GREEN);
            return true;
        } else if (id == R.id.bg_blue) {
            mainLayout.setBackgroundColor(Color.BLUE);
            return true;
        }

        // Zadanie 3: Reset licznika
        else if (id == R.id.action_reset) {
            count = 0;
            counterText.setText("0");
            return true;
        }

        // Zadanie 4: Zmiana wielkości czcionki
        else if (id == R.id.font_small) {
            counterText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
            return true;
        } else if (id == R.id.font_medium) {
            counterText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18);
            return true;
        } else if (id == R.id.font_large) {
            counterText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 24);
            return true;
        }

        // Zadanie 5: Ukrywanie/Pokazywanie obrazka
        else if (id == R.id.action_toggle_image) {
            item.setChecked(!item.isChecked()); // Przełącz stan checkboxa
            if (item.isChecked()) {
                imageView.setVisibility(View.VISIBLE);
            } else {
                imageView.setVisibility(View.GONE);
            }
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}