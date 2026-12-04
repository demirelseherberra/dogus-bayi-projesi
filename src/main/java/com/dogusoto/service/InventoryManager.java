package com.dogusoto.service;

import com.dogusoto.exception.OutOfStockException;
import com.dogusoto.model.CarColor;
import com.dogusoto.model.StockKey;

import java.util.*;

/**
 * Bayi, araç modeli, donanım paketi ve renk bazında stok yöneten sınıf.
 * Sunum notu: İç içe HashMap kullanıyoruz: Dış Map'in anahtarı bayi ID'si, iç Map'in anahtarı ise
 * (model + paket + renk) birleşimi olan StockKey kaydı, değeri de stok adedi (Integer).
 */
public class InventoryManager {
    private final Map<String, Map<StockKey, Integer>> inventory = new HashMap<>();

    // Bayiye stok ekler. putIfAbsent() eğer o bayi ilk kez ekleniyorsa yeni iç HashMap açar.
    public void addStock(String dealerId, String modelId, String trimName, CarColor color, int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Eklenecek stok negatif olamaz.");
        }
        inventory.putIfAbsent(dealerId, new HashMap<>());
        Map<StockKey, Integer> dealerStock = inventory.get(dealerId);

        StockKey key = new StockKey(modelId, trimName, color);
        // getOrDefault() mevcut stok varsa onu getirir yoksa 0 alır; üzerine yeni adedi ekleriz
        dealerStock.put(key, dealerStock.getOrDefault(key, 0) + quantity);
    }

    // Metot Overloading: Paket belirtilmezse otomatik "Standart" paket olarak ekler
    public void addStock(String dealerId, String modelId, CarColor color, int quantity) {
        addStock(dealerId, modelId, "Standart", color, quantity);
    }

    public int getStock(String dealerId, String modelId, String trimName, CarColor color) {
        Map<StockKey, Integer> dealerStock = inventory.get(dealerId);
        if (dealerStock == null) return 0;

        StockKey key = new StockKey(modelId, trimName, color);
        return dealerStock.getOrDefault(key, 0);
    }

    // Metot Overloading: Paket ayrımı yapmadan o model+rengin tüm paketlerdeki toplam stoğunu Stream ile toplar
    public int getStock(String dealerId, String modelId, CarColor color) {
        Map<StockKey, Integer> dealerStock = inventory.get(dealerId);
        if (dealerStock == null) return 0;

        return dealerStock.entrySet().stream()
                .filter(e -> e.getKey().modelId().equalsIgnoreCase(modelId) && e.getKey().color() == color)
                .mapToInt(Map.Entry::getValue)
                .sum();
    }

    public boolean hasStock(String dealerId, String modelId, String trimName, CarColor color) {
        return getStock(dealerId, modelId, trimName, color) > 0;
    }

    // Sunum notu (throw / throws): Eğer istenen adet mevcut stoktan büyükse kendi yazdığımız OutOfStockException'ı fırlatıyoruz.
    public void reduceStock(String dealerId, String modelId, String trimName, CarColor color, int quantity) throws OutOfStockException {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Düşülecek miktar pozitif olmalıdır.");
        }
        int currentStock = getStock(dealerId, modelId, trimName, color);
        if (currentStock < quantity) {
            throw new OutOfStockException(String.format(
                    "Yetersiz stok! Bayi: %s, Model: %s, Paket: %s, Renk: %s (Mevcut: %d, İstenen: %d)",
                    dealerId, modelId, trimName, color, currentStock, quantity
            ));
        }

        StockKey key = new StockKey(modelId, trimName, color);
        inventory.get(dealerId).put(key, currentStock - quantity);
    }

    public void reduceStock(String dealerId, String modelId, CarColor color, int quantity) throws OutOfStockException {
        reduceStock(dealerId, modelId, "Standart", color, quantity);
    }

    public List<CarColor> getAvailableColors(String dealerId, String modelId) {
        Map<StockKey, Integer> dealerStock = inventory.get(dealerId);
        if (dealerStock == null) return Collections.emptyList();

        List<CarColor> colors = new ArrayList<>();
        for (Map.Entry<StockKey, Integer> entry : dealerStock.entrySet()) {
            if (entry.getKey().modelId().equalsIgnoreCase(modelId) && entry.getValue() > 0) {
                if (!colors.contains(entry.getKey().color())) {
                    colors.add(entry.getKey().color());
                }
            }
        }
        return colors;
    }

    public Map<StockKey, Integer> getDealerStock(String dealerId) {
        Map<StockKey, Integer> stock = inventory.get(dealerId);
        return stock != null ? Collections.unmodifiableMap(stock) : Collections.emptyMap();
    }
}
