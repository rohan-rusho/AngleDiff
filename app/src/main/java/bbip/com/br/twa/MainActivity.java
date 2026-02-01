package bbip.com.br.twa;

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

    private EditText editTextAngleA, editTextAngleB;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textAngleDiffResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextAngleA = findViewById(R.id.editTextAngleA);
        editTextAngleB = findViewById(R.id.editTextAngleB);
        btnCalculate = findViewById(R.id.btnCalculateAngleDiff);
        btnCopy = findViewById(R.id.btnCopyAngleDiff);
        btnShare = findViewById(R.id.btnShareAngleDiff);
        btnReset = findViewById(R.id.btnResetAngleDiff);
        resultCard = findViewById(R.id.resultCardAngleDiff);
        textAngleDiffResult = findViewById(R.id.textAngleDiffResult);

        resultCard.setVisibility(View.VISIBLE);
        textAngleDiffResult.setText("Angle gap will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateAngleDiff();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateAngleDiff() {
        String aStr = editTextAngleA.getText().toString().trim();
        String bStr = editTextAngleB.getText().toString().trim();

        if (aStr.isEmpty() || bStr.isEmpty()) {
            Toast.makeText(this, "Enter both angles.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double a = Double.parseDouble(aStr);
            double b = Double.parseDouble(bStr);

            double diff = Math.abs(a - b);
            resultText = String.format("Angle difference: %.2f°\nA: %.2f°\nB: %.2f°", diff, a, b);
            textAngleDiffResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid angles.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("AngleDiff Result", resultText);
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
        editTextAngleA.setText("");
        editTextAngleB.setText("");
        resultText = "";
        textAngleDiffResult.setText("Angle gap will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}