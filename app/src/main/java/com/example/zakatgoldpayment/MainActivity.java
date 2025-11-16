package com.example.zakatgoldpayment;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    EditText etGoldWeight, etValue;
    RadioButton keepBtn, wearBtn;
    Button zakatBtn, resetBtn;
    TextView tvTotalValue, tvZakatPayable, tvTotalZakat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Toolbar myToolbar = (Toolbar) findViewById(R.id.my_toolbar);
        setSupportActionBar(myToolbar);

        etGoldWeight = findViewById(R.id.etGoldWeight);
        etValue = findViewById(R.id.etValue);
        tvTotalValue = findViewById(R.id.tvTotalValue);
        tvZakatPayable = findViewById(R.id.tvZakatPayable);
        tvTotalZakat = findViewById(R.id.tvTotalZakat);
        keepBtn = findViewById(R.id.keepBtn);
        wearBtn = findViewById(R.id.wearBtn);
        zakatBtn = findViewById(R.id.zakatBtn);
        resetBtn = findViewById(R.id.resetBtn);

        zakatBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (etGoldWeight.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter the gold weight.", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (etValue.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter the gold value.", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!keepBtn.isChecked() && !wearBtn.isChecked()) {
                    Toast.makeText(MainActivity.this, "Please select gold type.", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    double weight = Double.parseDouble(etGoldWeight.getText().toString());
                    double value = Double.parseDouble(etValue.getText().toString());

                    if (weight <= 0 || value <= 0) {
                        Toast.makeText(MainActivity.this, "Weight and value must be in positive number only", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    double x = keepBtn.isChecked() ? 85 : 200;

                    double totalValue = weight * value;
                    double zakatPayableWeight = Math.max(weight - x, 0);
                    double zakatPayableValue = zakatPayableWeight * value;
                    double totalZakat = zakatPayableValue * 0.025;

                    //Display the results
                    tvTotalValue.setText(String.format(" RM %.2f", totalValue));
                    tvZakatPayable.setText(String.format(" RM %.2f", zakatPayableValue));
                    tvTotalZakat.setText(String.format(" RM %.2f", totalZakat));

                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Invalid input. Please enter numbers only", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Reset Button
        resetBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etGoldWeight.setText("");
                etValue.setText("");
                keepBtn.setChecked(false);
                wearBtn.setChecked(false);
                tvTotalValue.setText(" RM 0.00");
                tvZakatPayable.setText(" RM 0.00");
                tvTotalZakat.setText(" RM 0.00");
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int selected = item.getItemId();

        if (selected == R.id.menuAbout) {
            Intent intent = new Intent(this, AboutActivity.class);
            startActivity(intent);
            return true;

        } else if (selected == R.id.menuShare) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT,
                    "Check out my Zakat Gold Calculator app: https://github.com/2023226234-prog/Zakat-Gold-Calculator");
            startActivity(Intent.createChooser(shareIntent, "Share via"));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}