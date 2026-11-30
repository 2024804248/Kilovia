package com.example.kilovia;

import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private TextView monthInput, totalChargesText, rebateText, finalCostText;
    private EditText usageInput;
    private Button calculateButton, saveButton;
    private DatabaseHelper db;
    private double chargesNow, rebateNow, finalNow;
    private boolean calculated = false;
    private final String[] months = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);
        db = new DatabaseHelper(this);
        monthInput = findViewById(R.id.monthInput);
        usageInput = findViewById(R.id.usageInput);
        totalChargesText = findViewById(R.id.totalChargesText);
        rebateText = findViewById(R.id.rebateText);
        finalCostText = findViewById(R.id.finalCostText);
        calculateButton = findViewById(R.id.calculateButton);
        saveButton = findViewById(R.id.saveButton);
        Calendar c = Calendar.getInstance();
        monthInput.setText(months[c.get(Calendar.MONTH)]); // current month only, no year
        calculateButton.setOnClickListener(v -> calculate());
        saveButton.setOnClickListener(v -> save());
        View calc = findViewById(R.id.navCalculate), history = findViewById(R.id.navBills), about = findViewById(R.id.navAbout);
        if (calc != null) calc.setOnClickListener(v -> {});
        if (history != null) history.setOnClickListener(v -> startActivity(new Intent(this, BillsActivity.class)));
        if (about != null) about.setOnClickListener(v -> startActivity(new Intent(this, AboutActivity.class)));
        reset();
    }
    private void calculate() {
        String s = usageInput.getText().toString().trim();
        if (s.isEmpty()) { usageInput.setError("Enter electricity usage"); calculated=false; return; }
        int u; try { u=Integer.parseInt(s); } catch(Exception e) { usageInput.setError("Enter a valid whole number"); calculated=false; return; }
        if (u<1 || u>1000) { usageInput.setError("Usage must be from 1 to 1,000 kWh"); calculated=false; return; }
        chargesNow=round(tariff(u));
        rebateNow=round(chargesNow*0.05);
        finalNow=round(chargesNow-rebateNow); calculated=true;
        totalChargesText.setText(String.format(Locale.getDefault(), "RM %.2f", chargesNow));
        rebateText.setText(String.format(Locale.getDefault(), "Rebate (5%%): RM %.2f", rebateNow));
        finalCostText.setText(String.format(Locale.getDefault(), "RM %.2f", finalNow));
        finalCostText.setTextColor(Color.parseColor("#245C49"));
        Toast.makeText(this, "Bill calculated successfully!", Toast.LENGTH_SHORT).show();
    }
    private double tariff(int u) {
        if (u<=200) return u*.218;
        if (u<=300) return 200*.218+(u-200)*.334;
        if (u<=600) return 200*.218+100*.334+(u-300)*.516;
        return 200*.218+100*.334+300*.516+(u-600)*.546;
    }
    private void save() {
        if (!calculated) { Toast.makeText(this, "Calculate your bill first.", Toast.LENGTH_SHORT).show(); return; }
        int usage; try { usage=Integer.parseInt(usageInput.getText().toString().trim()); } catch(Exception e) { Toast.makeText(this, "Invalid usage.", Toast.LENGTH_SHORT).show(); return; }
        boolean ok=db.insertBill(monthInput.getText().toString(), usage, chargesNow, rebateNow, finalNow);
        Toast.makeText(this, ok ? "Bill saved" : "Could not save bill", Toast.LENGTH_SHORT).show();
    }
    private void reset() { totalChargesText.setText("RM 0.00"); rebateText.setText("Rebate (5%): RM 0.00"); finalCostText.setText("RM 0.00"); finalCostText.setTextColor(Color.parseColor("#173F35")); chargesNow=rebateNow=finalNow=0; calculated=false; }
    private double round(double x) { return Math.round(x*100.0)/100.0; }
}
