package com.example.futbolmaydoni;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import android.widget.TextView;


public class PaymentActivity extends AppCompatActivity {
    TextView infoText;
    Button payBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        infoText = findViewById(R.id.infoText);
        payBtn = findViewById(R.id.payBtn);

        String fieldName = getIntent().getStringExtra("fieldName");
        String time = getIntent().getStringExtra("time");

        infoText.setText("To‘lov uchun: \nMaydon: " + fieldName + "\nVaqt: " + time);

        payBtn.setOnClickListener(v -> {
            Toast.makeText(this, "To‘lov muvaffaqiyatli bajarildi!", Toast.LENGTH_LONG).show();
            startActivity(new Intent(this, HomeActivity.class));
        });
    }
}

