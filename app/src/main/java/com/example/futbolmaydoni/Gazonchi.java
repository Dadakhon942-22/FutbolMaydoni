package com.example.futbolmaydoni;  // Paket nomi qo'shildi

public class Gazonchi {
    private String name;
    private String cardNumber;
    private String phone;
    private String location;
    private String imageUrl;
    private String description;
    private String price;
    private double latitude; // Latitud qo'shildi
    private double longitude; // Longitud qo'shildi

    // Constructor
    public Gazonchi(String name, String cardNumber, String phone, String location,
                    String imageUrl, String description, String price, double latitude, double longitude) {
        this.name = name;
        this.cardNumber = cardNumber;
        this.phone = phone;
        this.location = location;
        this.imageUrl = imageUrl;
        this.description = description;
        this.price = price;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // Getter va Setter metodlari

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    // Boshqa getter va setter metodlarini qo'shishingiz mumkin
}
