package com.dogusoto.exception;

/**
 * Belirtilen ID veya kriterlere uygun bayi bulunamadığında cıkan sey (Custom Exception).
 * Sunum notu: Exception sınıfından kalıtım alarak kendi özel hata tipimizi oluşturduk.
 */
public class DealerNotFoundException extends Exception {
    public DealerNotFoundException(String message) {
        super(message);
    }
}
