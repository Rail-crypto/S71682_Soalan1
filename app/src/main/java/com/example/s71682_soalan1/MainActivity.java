package com.example.s71682_soalan1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etBillAmount;
    private RadioGroup rgTipPercent;
    private Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etBillAmount = findViewById(R.id.etBillAmount);
        rgTipPercent = findViewById(R.id.rgTipPercent);
        btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateTip();
            }
        });
    }

    private void calculateTip() {
        String billStr = etBillAmount.getText().toString();
        int selectedId = rgTipPercent.getCheckedRadioButtonId();

        if (billStr.isEmpty()) {
            etBillAmount.setError("Please enter a bill amount");
            return;
        }

        double billAmount;
        try {
            billAmount = Double.parseDouble(billStr);
        } catch (NumberFormatException e) {
            etBillAmount.setError("Please enter a valid number");
            return;
        }

        if (billAmount <= 0) {
            etBillAmount.setError("Bill amount must be greater than 0");
            return;
        }

        if (selectedId == -1) {
            Toast.makeText(this, "Please select a tip percentage", Toast.LENGTH_SHORT).show();
            return;
        }

        double tipPercent = 0;
        if (selectedId == R.id.rb5) {
            tipPercent = 5;
        } else if (selectedId == R.id.rb10) {
            tipPercent = 10;
        } else if (selectedId == R.id.rb15) {
            tipPercent = 15;
        }

        double tipAmount = billAmount * (tipPercent / 100.0);

        String message = String.format("Tip Amount: RM%.2f", tipAmount);
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}
