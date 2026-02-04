package apli2550932.asc;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextBill, editTextTipPercent;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textTipPercentResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextBill = findViewById(R.id.editTextBill);
        editTextTipPercent = findViewById(R.id.editTextTipPercent);
        btnCalculate = findViewById(R.id.btnCalculateTipPercent);
        btnCopy = findViewById(R.id.btnCopyTipPercent);
        btnShare = findViewById(R.id.btnShareTipPercent);
        btnReset = findViewById(R.id.btnResetTipPercent);
        resultCard = findViewById(R.id.resultCardTipPercent);
        textTipPercentResult = findViewById(R.id.textTipPercentResult);

        resultCard.setVisibility(View.VISIBLE);
        textTipPercentResult.setText("Tip amount will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateTipPercent();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateTipPercent() {
        String billStr = editTextBill.getText().toString().trim();
        String percentStr = editTextTipPercent.getText().toString().trim();

        if (billStr.isEmpty() || percentStr.isEmpty()) {
            Toast.makeText(this, "Enter bill amount and tip percent.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double bill = Double.parseDouble(billStr);
            double percent = Double.parseDouble(percentStr);

            if (bill < 0 || percent < 0) {
                resultText = "Bill and percent must be positive.";
            } else {
                double tip = bill * percent / 100.0;
                resultText = "Tip Amount: " + String.format("%.2f", tip);
            }
            textTipPercentResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textTipPercentResult.setText("Tip amount will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("TipPercent Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextBill.setText("");
        editTextTipPercent.setText("");
        resultText = "";
        textTipPercentResult.setText("Tip amount will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}