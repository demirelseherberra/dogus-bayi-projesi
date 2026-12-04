package com.dogusoto.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Sunum notu: Tüm araçların ortak özelliklerini tutan soyut (abstract) ana sınıf.
 * Soyut olduğu için doğrudan "new Vehicle()" yapılamaz; CombustionVehicle ve ElectricVehicle buradan kalıtım alır.
 */
public abstract class Vehicle {
    // Alanlarımızı private yaptık (Kapsülleme/Encapsulation): Dışarıdan doğrudan değiştirilemezler.
    private final String id;
    private final String brand;
    private final String model;
    private final BodyType bodyType; // Enum tipi kullanarak kasa tiplerini sınırlandırdık
    private double basePrice;

    // Aracın donanım paketlerini ArrayList içinde tutuyoruz
    private final List<Trim> trims = new ArrayList<>();

    // protected constructor: Sadece aynı paket ve alt sınıflar (super ile) erişebilsin diye protected yaptık
    protected Vehicle(String id, String brand, String model,
                      BodyType bodyType, double basePrice) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.bodyType = bodyType;
        setBasePrice(basePrice); // Fiyat doğrulamasını constructor içinde de kullanmak için setter çağırdık
    }

    public String getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public BodyType getBodyType() { return bodyType; }
    public double getBasePrice() { return basePrice; }

    // Set içinde doğrulama: Araç fiyatı 0 veya negatif girilirse IllegalArgumentException fırlatır
    public void setBasePrice(double basePrice) {
        if (basePrice <= 0) {
            throw new IllegalArgumentException("Fiyat pozitif olmalı");
        }
        this.basePrice = basePrice;
    }

    public void addTrim(Trim trim) {
        if (trim != null) {
            this.trims.add(trim);
        }
    }

    // Sunum notu: Collections.unmodifiableList() sayesinde dışarıdaki kodlar bu listeyi okuyabilir ama içine ekleme/silme yapamaz
    public List<Trim> getTrims() {
        return Collections.unmodifiableList(trims);
    }

    // Java Stream API (filter + findFirst + orElse) ile seçilen donanım paketini isme göre buluyoruz
    public Trim getTrim(String trimName) {
        if (trimName == null) return getDefaultTrim();
        return trims.stream()
                .filter(t -> t.getName().equalsIgnoreCase(trimName.trim()))
                .findFirst()
                .orElse(getDefaultTrim());
    }

    public Trim getDefaultTrim() {
        return trims.isEmpty() ? new Trim("Standart", basePrice, List.of("Temel Donanım")) : trims.get(0);
    }

    // Abstract metotlar: Gövdeleri yoktur, her alt sınıf (benzinli/elektrikli) kendi hesabını @Override ile yazmak zorundadır
    public abstract double calculateTax();
    public abstract String getSpecs();

    // Object sınıfından gelen toString() metodunu eziyoruz (Override); böylece aracı yazdırınca marka+model çıkar
    @Override
    public String toString() {
        return brand + " " + model;
    }
}
