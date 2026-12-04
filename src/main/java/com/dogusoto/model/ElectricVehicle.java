package com.dogusoto.model;

/**
 * Elektrikli araç sınıfı. Hem Vehicle'dan kalıtım alır (extends) hem Chargeable arayüzünü uygular (implements).
 * Proje Sahipleri: Seher Berra Demirel
 */
public class ElectricVehicle extends Vehicle implements Chargeable {

    // Üretilen elektrikli araç nesnelerinin toplam sayısını tutan static değişken
    private static int elektrikliSayi = 0;

    // final alan: Nesne oluşturulurken bir kez atanır, sonradan değiştirilemez
    private final double batteryKwh;
    private int rangeKm;
    private int chargePowerKw;

    public ElectricVehicle(String id, String brand, String model,
                           BodyType bodyType, double price,
                           double batteryKwh, int rangeKm, int chargePowerKw) {
        super(id, brand, model, bodyType, price); // Ortak alanları üst sınıfa (Vehicle) gönderiyoruz
        this.batteryKwh = batteryKwh;
        setRangeKm(rangeKm);
        setChargePowerKw(chargePowerKw);
        elektrikliSayi++;
    }

    // Constructor overloading: Şarj gücü belirtilmezse varsayılan 100 kW veriyoruz
    public ElectricVehicle(String id, String brand, String model,
                           BodyType bodyType, double price,
                           double batteryKwh, int rangeKm) {
        this(id, brand, model, bodyType, price, batteryKwh, rangeKm, 100);
    }

    // Chargeable interface'inin zorunlu kıldığı metotları @Override ile dolduruyoruz
    @Override public double getBatteryKwh() { return batteryKwh; }
    @Override public int getRangeKm() { return rangeKm; }

    public int getChargePowerKw() { return chargePowerKw; }

    // Set içinde doğrulama: Negatif veya 0 menzil/şarj değeri kabul edilmez
    public void setRangeKm(int rangeKm) {
        if (rangeKm <= 0) {
            throw new IllegalArgumentException("Menzil pozitif olmalı!");
        }
        this.rangeKm = rangeKm;
    }

    public void setChargePowerKw(int chargePowerKw) {
        if (chargePowerKw <= 0) {
            throw new IllegalArgumentException("Şarj gücü pozitif olmalı!");
        }
        this.chargePowerKw = chargePowerKw;
    }

    public static int getElektrikliSayi() { return elektrikliSayi; }

    // Polimorfizm (@Override): Elektrikli araçlarda vergi oranı %10 olarak hesaplanır (benzinliden farklı)
    @Override
    public double calculateTax() {
        return getBasePrice() * 0.10;
    }

    @Override
    public String getSpecs() {
        return batteryKwh + " kWh, " + rangeKm + " km, " + chargePowerKw + " kW şarj";
    }

    @Override
    public String toString() {
        return "⚡ " + super.toString() +
               " [" + batteryKwh + " kWh | " + rangeKm + " km]";
    }
}
