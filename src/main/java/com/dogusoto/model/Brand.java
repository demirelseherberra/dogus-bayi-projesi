package com.dogusoto.model;

/**
 * Doğuş Otomotiv bünyesindeki markaların kurumsal bilgilerini tutan sınıf.
 * Kapsülleme (Encapsulation) ilkesi uygulanmıştır.
 */
public class Brand {
    private final String name;
    private final String slogan;
    private final String origin;
    private final String description;
    private final String dogusInfo;

    public Brand(String name, String slogan, String origin, String description, String dogusInfo) {
        this.name = name;
        this.slogan = slogan;
        this.origin = origin;
        this.description = description;
        this.dogusInfo = dogusInfo;
    }

    public String getName() {
        return name;
    }

    public String getSlogan() {
        return slogan;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDescription() {
        return description;
    }

    public String getDogusInfo() {
        return dogusInfo;
    }

    @Override
    public String toString() {
        return name + " - " + slogan;
    }
}
