package com.example.tipcalculator_bukov;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editTextBill;
    SeekBar seekBarTip;
    TextView textViewTipPercent, textViewTipAmount, textViewTotalAmount;
    Button buttonCalculate;

    int tipPercent = 15;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextBill = findViewById(R.id.editTextBill);
        seekBarTip = findViewById(R.id.seekBarTip);
        textViewTipPercent = findViewById(R.id.textViewTipPercent);
        textViewTipAmount = findViewById(R.id.textViewTipAmount);
        textViewTotalAmount = findViewById(R.id.textViewTotalAmount);
        buttonCalculate = findViewById(R.id.buttonCalculate);

         // Слушатель для Seep
        seekBarTip.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tipPercent = progress;
                textViewTipPercent.setText(tipPercent + "%");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // Слушатель для кнопки
        buttonCalculate.setOnClickListener(v -> {
            calculateTip();
        });
    }

    private void calculateTip() {
        String billString = editTextBill.getText().toString();

        if (billString.isEmpty()) {
            Toast.makeText(this, "Введите сумму счета", Toast.LENGTH_SHORT).show();
            return;
        }

        double billAmount = Double.parseDouble(billString);
        double tipAmount = billAmount * tipPercent / 100;
        double totalAmount = billAmount + tipAmount;

        textViewTipAmount.setText(String.format("%.2f", tipAmount));
        textViewTotalAmount.setText(String.format("%.2f", totalAmount));
    }
}