package com.dogusoto.model;

import java.awt.Desktop;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Bayi konum bilgilerini (şehir, adres, koordinatlar veya direkt Google Maps linki) tutan sınıf.
 * Sunum notu: Bu sınıfta 3 farklı Constructor Overloading ve tarayıcıyı açan Desktop API kullanımı var.
 */
public class Location {
    private final String city;
    private final String address;
    private final double latitude;
    private final double longitude;
    private final String customMapsUrl;

    // Constructor 1: Enlem/boylam ile konum oluşturma -> this(...) ile ana constructor'a yönlendirir
    public Location(String city, String address, double latitude, double longitude) {
        this(city, address, latitude, longitude, null);
    }

    // Constructor 2: Direkt özel Google Maps linki ile konum oluşturma (DataLoader'da bunu kullanıyoruz)
    public Location(String city, String address, String customMapsUrl) {
        this(city, address, 0.0, 0.0, customMapsUrl);
    }

    // Ana Constructor: Tüm doğrulama burada tek merkezde yapılır
    public Location(String city, String address, double latitude, double longitude, String customMapsUrl) {
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("Şehir bilgisi boş olamaz.");
        }
        this.city = city;
        this.address = address != null ? address : "";
        this.latitude = latitude;
        this.longitude = longitude;
        this.customMapsUrl = customMapsUrl;
    }

    public String getCity() {
        return city;
    }

    public String getAddress() {
        return address;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public String getCustomMapsUrl() {
        return customMapsUrl;
    }

    /**
     * Doğrudan bayinin kendisine ait kesin Google Maps bağlantısını döner.
     */
    public String getGoogleMapsUrl(String dealershipName) {
        if (customMapsUrl != null && !customMapsUrl.isBlank()) {
            return customMapsUrl;
        }

        String encodedName = URLEncoder.encode(
                dealershipName != null && !dealershipName.isBlank() ? dealershipName : address,
                StandardCharsets.UTF_8
        );
        return String.format(
                "https://www.google.com/maps/place/%s/@%s,%s,17z",
                encodedName, latitude, longitude
        );
    }

    public String getGoogleMapsUrl() {
        return getGoogleMapsUrl(null);
    }

    /**
     * Sunum notu: Bilgisayarın varsayılan tarayıcısını açmak için Java'nın java.awt.Desktop sınıfını kullandık.
     * Hata ihtimaline karşı try-catch bloğu içinde çalışıyor.
     */
    public boolean openInBrowser(String dealershipName) {
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(new URI(getGoogleMapsUrl(dealershipName)));
                return true;
            } else {
                System.out.println("Tarayıcı desteği bulunamadı. Bağlantı: " + getGoogleMapsUrl(dealershipName));
            }
        } catch (Exception e) {
            System.err.println("Google Maps açılırken hata oluştu: " + e.getMessage());
        }
        return false;
    }

    @Override
    public String toString() {
        return city + " (" + address + ")";
    }
}
