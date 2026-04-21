package com.example.calculateurdimptslocaux;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText surfaceInput, roomsInput;
    private CheckBox poolCheck;
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        surfaceInput = findViewById(R.id.edit_surface);
        roomsInput = findViewById(R.id.edit_rooms);
        poolCheck = findViewById(R.id.check_pool);
        resultText = findViewById(R.id.text_result);
        Button calculateBtn = findViewById(R.id.button_calculate);

        calculateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculateTax();
            }
        });
    }

    private void calculateTax() {
        try {
            double surface = Double.parseDouble(surfaceInput.getText().toString());
            int rooms = Integer.parseInt(roomsInput.getText().toString());
            boolean hasPool = poolCheck.isChecked();

            // 🔢 Formule simple (modifiable selon ton TP)
            double tax = (surface * 2) + (rooms * 100);

            if (hasPool) {
                tax += 500;
            }

            resultText.setText("Montant total : " + tax + " MAD");

        } catch (Exception e) {
            Toast.makeText(this, "Veuillez remplir correctement les champs", Toast.LENGTH_SHORT).show();
        }
    }
}