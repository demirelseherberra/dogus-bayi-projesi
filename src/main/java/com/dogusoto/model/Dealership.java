package com.dogusoto.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Bayi bilgilerini ve yetkili olduğu markaları temsil eden sınıf.
 * Sunum notu: Burada Kapsülleme (private alanlar + doğrulama) ve Composition (has-a) ilişkisi var;
 * yani her Bayi nesnesi içinde kendi konum bilgisi için bir Location nesnesi barındırır.
 */
public class Dealership {
    private final String id;
    private final String name;
    private final Location location; // Composition (Bayi "bir konuma sahiptir")
    private final List<String> authorizedBrands; // Yetkili olunan markalar (ArrayList)

    public Dealership(String id, String name, Location location, List<String> authorizedBrands) {
        // Constructor içinde null ve boş metin kontrolü (isBlank() boşluk karakterlerini de yakalar)
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Bayi ID boş olamaz.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Bayi adı boş olamaz.");
        }
        if (location == null) {
            throw new IllegalArgumentException("Konum bilgisi zorunludur.");
        }
        this.id = id;
        this.name = name;
        this.location = location;
        // Dışarıdan gelen listeyi kopyalayarak alıyoruz (defensive copy), böylece dışarıdan listeyi bozamazlar
        this.authorizedBrands = authorizedBrands != null ? new ArrayList<>(authorizedBrands) : new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Location getLocation() {
        return location;
    }

    public List<String> getAuthorizedBrands() {
        return Collections.unmodifiableList(authorizedBrands);
    }

    // Büyük/küçük harf duyarsız (equalsIgnoreCase) şekilde bayinin o markaya yetkili olup olmadığını kontrol eder
    public boolean isAuthorizedFor(String brand) {
        if (brand == null) return false;
        return authorizedBrands.stream()
                .anyMatch(b -> b.equalsIgnoreCase(brand.trim()));
    }

    /**
     * Rastgele bir harita pini yerine Google Maps'te doğrudan bu resmi bayinin
     * işletme profilini (fotoğraflar, açılış saatleri, yorumlar) açan bağlantıyı üretir.
     */
    public String getGoogleMapsUrl() {
        return location.getGoogleMapsUrl(name);
    }

    /**
     * Bayinin resmi Google Maps sayfasını varsayılan tarayıcıda açar.
     */
    public boolean openInMaps() {
        return location.openInBrowser(name);
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%s) [Yetkili Markalar: %s]",
                id, name, location.getCity(), String.join(", ", authorizedBrands));
    }
}
