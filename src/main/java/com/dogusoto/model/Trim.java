package com.dogusoto.model;

import java.util.Collections;
import java.util.List;

/**
 * Bir aracın donanım paketini (ör. Life, R-Line, e-Boost), özelliklerini ve paket fiyatını tutan sınıf.
 * Sunum notu: Constructor içinde paket adı ve fiyat doğrulaması yapılıyor, Vehicle sınıfı ile birleşerek (Composition) kullanılıyor.
 */
public class Trim {
    private final String name;
    private final double price;
    private final List<String> keyFeatures;

    public Trim(String name, double price, List<String> keyFeatures) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Donanım paketi adı boş olamaz.");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("Paket fiyatı pozitif olmalıdır.");
        }
        this.name = name;
        this.price = price;
        this.keyFeatures = keyFeatures != null ? List.copyOf(keyFeatures) : Collections.emptyList();
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public List<String> getKeyFeatures() {
        return keyFeatures;
    }

    @Override
    public String toString() {
        return String.format("%s (%,.0f TL)", name, price);
    }
}
