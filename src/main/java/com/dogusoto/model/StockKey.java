package com.dogusoto.model;

/**
 * Model, donanım paketi ve renk bazında stok takibi yapmak için kullanılan kayıt yapısı.
 * Sunum notu: Java 'record' yapısı getter, equals() ve hashCode() metotlarını otomatik ürettiği için
 * InventoryManager içindeki HashMap'te anahtar (Key) olarak güvenle kullanabiliyoruz.
 */
public record StockKey(String modelId, String trimName, CarColor color) {
    public StockKey {
        if (modelId == null || modelId.isBlank()) {
            throw new IllegalArgumentException("Model ID boş olamaz.");
        }
        if (trimName == null || trimName.isBlank()) {
            trimName = "Standart";
        }
        if (color == null) {
            throw new IllegalArgumentException("Araç rengi belirtilmelidir.");
        }
    }

    public StockKey(String modelId, CarColor color) {
        this(modelId, "Standart", color);
    }
}
