package br.com.aditreinamentos;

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

    private EditText editTextDbLevel;
    private AppCompatButton btnGetLimit, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextDbLevel = findViewById(R.id.editTextDbLevel);
        btnGetLimit = findViewById(R.id.btnGetLimit);
        btnCopy = findViewById(R.id.btnCopy);
        btnShare = findViewById(R.id.btnShare);
        btnReset = findViewById(R.id.btnReset);
        resultCard = findViewById(R.id.resultCard);
        textResult = findViewById(R.id.textResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Safe limit will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnGetLimit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getSafeLimit();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void getSafeLimit() {
        String dbStr = editTextDbLevel.getText().toString().trim();

        if (dbStr.isEmpty()) {
            Toast.makeText(this, "Enter the sound level in dB.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double db = Double.parseDouble(dbStr);

            if (db < 80) {
                resultText = "Safe for up to 8+ hours.";
            } else if (db < 85) {
                resultText = "Safe exposure: 8 hours.";
            } else if (db < 88) {
                resultText = "Safe exposure: 4 hours.";
            } else if (db < 91) {
                resultText = "Safe exposure: 2 hours.";
            } else if (db < 94) {
                resultText = "Safe exposure: 1 hour.";
            } else if (db < 97) {
                resultText = "Safe exposure: 30 minutes.";
            } else if (db < 100) {
                resultText = "Safe exposure: 15 minutes.";
            } else if (db < 103) {
                resultText = "Safe exposure: 7 minutes.";
            } else if (db < 106) {
                resultText = "Safe exposure: 3 minutes.";
            } else if (db < 109) {
                resultText = "Safe exposure: 1.5 minutes.";
            } else {
                resultText = "Danger: sound is harmful even for a few seconds!";
            }

            textResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter a valid dB number.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("NoiseSafeX Result", resultText);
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
        editTextDbLevel.setText("");
        resultText = "";
        textResult.setText("Safe limit will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}