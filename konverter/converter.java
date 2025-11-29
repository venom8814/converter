package com.example.converter;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText amountEditText;
    private Spinner fromCurrencySpinner;
    private Button convertButton;
    private TextView resultTextView;
    private final double USD_TO_RUB = 90.0;
    private final double EUR_TO_RUB = 100.0;
    private final double CNY_TO_RUB = 12.5;
    private final double RUB_TO_USD = 1.0 / USD_TO_RUB;
    private final double RUB_TO_EUR = 1.0 / EUR_TO_RUB;
    private final double RUB_TO_CNY = 1.0 / CNY_TO_RUB;
    private final double USD_TO_EUR = EUR_TO_RUB / USD_TO_RUB;
    private final double USD_TO_CNY = CNY_TO_RUB / USD_TO_RUB;
    private final double EUR_TO_USD = USD_TO_RUB / EUR_TO_RUB;
    private final double EUR_TO_CNY = CNY_TO_RUB / EUR_TO_RUB;
    private final double CNY_TO_USD = USD_TO_RUB / CNY_TO_RUB;
    private final double CNY_TO_EUR = EUR_TO_RUB / CNY_TO_RUB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        setupSpinner();
        setupButtonClickListener();
    }

    private void initializeViews() {
        amountEditText = findViewById(R.id.amountEditText);
        fromCurrencySpinner = findViewById(R.id.fromCurrencySpinner);
        convertButton = findViewById(R.id.convertButton);
        resultTextView = findViewById(R.id.resultTextView);
    }

    private void setupSpinner() {
        String[] currencies = {"RUB - Российский рубль", "USD - Доллар США", "EUR - Евро", "CNY - Китайский юань"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, currencies);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        fromCurrencySpinner.setAdapter(adapter);
    }

    private void setupButtonClickListener() {
        convertButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                convertCurrency();
            }
        });
    }

    private void convertCurrency() {
        String amountString = amountEditText.getText().toString();

        if (amountString.isEmpty()) {
            Toast.makeText(this, "Введите сумму", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double amount = Double.parseDouble(amountString);
            String selectedCurrency = fromCurrencySpinner.getSelectedItem().toString();
            String currencyCode = selectedCurrency.substring(0, 3);

            StringBuilder result = new StringBuilder("Результат конвертации:\n\n");

            switch (currencyCode) {
                case "RUB":
                    result.append(String.format("Доллары: $%.2f\n", amount * RUB_TO_USD));
                    result.append(String.format("Евро: €%.2f\n", amount * RUB_TO_EUR));
                    result.append(String.format("Юани: ¥%.2f", amount * RUB_TO_CNY));
                    break;
                case "USD":
                    result.append(String.format("Рубли: %.2f ₽\n", amount * USD_TO_RUB));
                    result.append(String.format("Евро: €%.2f\n", amount * USD_TO_EUR));
                    result.append(String.format("Юани: ¥%.2f", amount * USD_TO_CNY));
                    break;
                case "EUR":
                    result.append(String.format("Рубли: %.2f ₽\n", amount * EUR_TO_RUB));
                    result.append(String.format("Доллары: $%.2f\n", amount * EUR_TO_USD));
                    result.append(String.format("Юани: ¥%.2f", amount * EUR_TO_CNY));
                    break;
                case "CNY":
                    result.append(String.format("Рубли: %.2f ₽\n", amount * CNY_TO_RUB));
                    result.append(String.format("Доллары: $%.2f\n", amount * CNY_TO_USD));
                    result.append(String.format("Евро: €%.2f", amount * CNY_TO_EUR));
                    break;
            }

            resultTextView.setText(result.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Введите корректное число", Toast.LENGTH_SHORT).show();
        }
    }
}