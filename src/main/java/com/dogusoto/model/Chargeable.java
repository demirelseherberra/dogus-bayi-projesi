package com.dogusoto.model;

// Sunum notu: Sadece elektrikli araçların ortak özelliklerini (batarya ve menzil) belirleyen arayüz (Interface).
// Benzinli araçlar bu arayüzü implemente etmediği için sadece ElectricVehicle sınıfı bu metotları zorunlu olarak yazar.
public interface Chargeable {
    double getBatteryKwh();
    int getRangeKm();
}
