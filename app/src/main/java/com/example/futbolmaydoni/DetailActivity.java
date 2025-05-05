package com.example.futbolmaydoni;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.widget.Toast;
import android.widget.TextView;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;


public class DetailActivity extends AppCompatActivity {
    TextView fieldName;
    Button pickTime, bookBtn;
    String selectedTime = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        fieldName = findViewById(R.id.fieldName);
        pickTime = findViewById(R.id.pickTime);
        bookBtn = findViewById(R.id.bookBtn);
        TextView locationText = findViewById(R.id.locationText);
        String location = getIntent().getStringExtra("location");
        locationText.setText("Joylashuv: " + location);


        String name = getIntent().getStringExtra("fieldName");
        fieldName.setText("Bron qilinmoqda: " + name);

        pickTime.setOnClickListener(v -> {
            TimePickerDialog timePicker = new TimePickerDialog(this,
                    (view, hourOfDay, minute) -> {
                        selectedTime = hourOfDay + ":" + String.format("%02d", minute);
                        pickTime.setText("Vaqt: " + selectedTime);
                    }, 12, 0, true);
            timePicker.show();
        });

        bookBtn.setOnClickListener(v -> {
            if (selectedTime.isEmpty()) {
                Toast.makeText(this, "Vaqt tanlang", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(this, PaymentActivity.class);
                intent.putExtra("fieldName", name);
                intent.putExtra("time", selectedTime);
                startActivity(intent);
            }
        });
    }

}
