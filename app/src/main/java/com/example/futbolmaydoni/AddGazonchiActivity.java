package com.example.futbolmaydoni;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;

import com.google.firebase.database.FirebaseDatabase;

public class AddGazonchiActivity extends AppCompatActivity {

    EditText nameInput, cardNumberInput, phoneInput, locationInput, imageUrlInput, descriptionInput, priceInput;
    Button saveBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_gazonchi);

        // Bildirishnoma kanali (faqat 8.0+ Android uchun)
        createNotificationChannel();

        // View’larni bog‘lash
        nameInput = findViewById(R.id.nameInput);
        cardNumberInput = findViewById(R.id.cardNumberInput);
        phoneInput = findViewById(R.id.phoneInput);
        locationInput = findViewById(R.id.locationInput);
        imageUrlInput = findViewById(R.id.imageUrlInput);
        descriptionInput = findViewById(R.id.descriptionInput);
        priceInput = findViewById(R.id.priceInput);
        saveBtn = findViewById(R.id.saveBtn);

        saveBtn.setOnClickListener(v -> {
            // Maydonlardan qiymatlarni olish
            String name = nameInput.getText().toString().trim();
            String card = cardNumberInput.getText().toString().trim();
            String phone = phoneInput.getText().toString().trim();
            String location = locationInput.getText().toString().trim();
            String image = imageUrlInput.getText().toString().trim();
            String description = descriptionInput.getText().toString().trim();
            String price = priceInput.getText().toString().trim();

            // Bo‘sh maydonlar borligini tekshirish
            if (name.isEmpty() || card.isEmpty() || phone.isEmpty() || location.isEmpty()
                    || image.isEmpty() || description.isEmpty() || price.isEmpty()) {
                Toast.makeText(this, "Iltimos, barcha maydonlarni to‘ldiring", Toast.LENGTH_SHORT).show();
                return;
            }

            // Lokatsiya (agar kerak bo‘lsa keyin GPS’dan olasiz)
            double latitude = 0.0;
            double longitude = 0.0;

            // Gazonchi obyekti yaratish
            Gazonchi gazonchi = new Gazonchi(name, card, phone, location, image, description, price, latitude, longitude);

            // Firebase'ga ma'lumotni saqlash
            FirebaseDatabase.getInstance().getReference("Gazonchilar")
                    .push()
                    .setValue(gazonchi)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(this, "Ma'lumot saqlandi!", Toast.LENGTH_SHORT).show();
                        showNotification(); // Saqlangach notification chiqarish
                        finish(); // Orqaga qaytish
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "Xatolik: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });
        });
    }

    // Notification kanal yaratish (Android 8.0+ uchun)
    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    "gazonchi_channel_id",
                    "Gazonchi Bildirishnomalari",
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }

    // Notification yuborish
    private void showNotification() {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "gazonchi_channel_id")
                .setSmallIcon(R.drawable.ic_launcher_foreground)
                .setContentTitle("Yangi Gazonchi saqlandi")
                .setContentText("Ma’lumotlar bazaga muvaffaqiyatli saqlandi!")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);

        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(this);

        // Android 13+ uchun permission tekshirish
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                // Agar permission mavjud bo'lmasa, foydalanuvchidan ruxsat so'rash
                ActivityCompat.requestPermissions(this,
                        new String[]{android.Manifest.permission.POST_NOTIFICATIONS}, 101);
            } else {
                notificationManager.notify(1, builder.build());
            }
        } else {
            notificationManager.notify(1, builder.build());
        }
    }

    // Permission so‘ralganda natijani qabul qilish
    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 101 && grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            showNotification(); // Agar foydalanuvchi ruxsat bersa
        } else {
            Toast.makeText(this, "Bildirishnomalar uchun ruxsat berilmagan", Toast.LENGTH_SHORT).show();
        }
    }
}
