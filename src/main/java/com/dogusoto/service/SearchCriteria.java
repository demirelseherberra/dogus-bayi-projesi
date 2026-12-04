package com.dogusoto.service;

import com.dogusoto.model.CarColor;

/**
 * Arama ve filtreleme parametrelerini taşıyan sorgu sınıfı.
 * Marka, model, donanım paketi (trim), renk ve şehir kriterlerini içerir.
 */
public class SearchCriteria {
    private final String brand;
    private final String model;
    private final String trimName;
    private final CarColor color;
    private final String city;

    public SearchCriteria(String brand, String model, String trimName, CarColor color, String city) {
        this.brand = brand;
        this.model = model;
        this.trimName = trimName;
        this.color = color;
        this.city = city;
    }

    public SearchCriteria(String brand, String model, CarColor color, String city) {
        this(brand, model, null, color, city);
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getTrimName() {
        return trimName;
    }

    public CarColor getColor() {
        return color;
    }

    public String getCity() {
        return city;
    }

    @Override
    public String toString() {
        return String.format("[Marka: %s, Model: %s, Paket: %s, Renk: %s, Şehir: %s]",
                brand != null ? brand : "Tümü",
                model != null ? model : "Tümü",
                trimName != null ? trimName : "Tümü",
                color != null ? color : "Tümü",
                city != null ? city : "Tümü");
    }
}
