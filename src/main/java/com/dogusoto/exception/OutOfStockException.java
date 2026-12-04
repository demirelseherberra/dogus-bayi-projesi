package com.dogusoto.exception;

/**
 * İstenen araç veya renkte stok kalmadığında cıkan sey (Custom Exception).
 * Sunum notu: Java'daki Exception sınıfından extends ederek kendi özel hata sınıfımızı yazdık,
 * super(message) ile hata mesajını üst sınıfa iletiyoruz.
 */
public class OutOfStockException extends Exception {
    public OutOfStockException(String message) {
        super(message);
    }
}
