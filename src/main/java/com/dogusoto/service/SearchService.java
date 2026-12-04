package com.dogusoto.service;

import com.dogusoto.model.CarColor;
import com.dogusoto.model.Dealership;
import com.dogusoto.model.Vehicle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Kullanıcının marka, model, donanım paketi, renk ve şehir seçimine göre bayileri süzen servis.
 * Sunum notu: Searchable arayüzünü (interface) implemente ediyoruz ve Java Stream API (stream + filter + collect)
 * kullanarak tüm bayiler içinden sadece kriterlere uyanları filtreliyoruz.
 */
public class SearchService implements Searchable {
    private final List<Dealership> dealerships;
    private final List<Vehicle> vehicles;
    private final InventoryManager inventoryManager;

    public SearchService(List<Dealership> dealerships, List<Vehicle> vehicles, InventoryManager inventoryManager) {
        this.dealerships = dealerships != null ? new ArrayList<>(dealerships) : new ArrayList<>();
        this.vehicles = vehicles != null ? new ArrayList<>(vehicles) : new ArrayList<>();
        this.inventoryManager = inventoryManager != null ? inventoryManager : new InventoryManager();
    }

    // 3 katmanlı filtre: Önce şehir uyuyor mu, sonra marka yetkisi var mı, en son seçilen pakette stok var mı bakılır
    @Override
    public List<Dealership> search(SearchCriteria criteria) {
        return dealerships.stream()
                .filter(dealer -> matchesCity(dealer, criteria.getCity()))
                .filter(dealer -> matchesBrand(dealer, criteria.getBrand()))
                .filter(dealer -> matchesStock(dealer, criteria))
                .collect(Collectors.toList());
    }

    @Override
    public List<Dealership> findByCity(String city) {
        if (city == null || city.isBlank()) return Collections.unmodifiableList(dealerships);
        return dealerships.stream()
                .filter(d -> d.getLocation().getCity().equalsIgnoreCase(city.trim()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Dealership> findByBrand(String brand) {
        if (brand == null || brand.isBlank()) return Collections.unmodifiableList(dealerships);
        return dealerships.stream()
                .filter(d -> d.isAuthorizedFor(brand))
                .collect(Collectors.toList());
    }

    private boolean matchesCity(Dealership dealer, String city) {
        if (city == null || city.isBlank() || city.equalsIgnoreCase("Tümü")) {
            return true;
        }
        return dealer.getLocation().getCity().equalsIgnoreCase(city.trim());
    }

    private boolean matchesBrand(Dealership dealer, String brand) {
        if (brand == null || brand.isBlank() || brand.equalsIgnoreCase("Tümü")) {
            return true;
        }
        return dealer.isAuthorizedFor(brand);
    }

    private boolean matchesStock(Dealership dealer, SearchCriteria criteria) {
        String model = criteria.getModel();
        String trimName = criteria.getTrimName();
        CarColor color = criteria.getColor();

        if ((model == null || model.isBlank() || model.equalsIgnoreCase("Tümü")) && color == null) {
            return true;
        }

        // Model, Paket ve Renk belirtilmişse
        if (model != null && !model.isBlank() && !model.equalsIgnoreCase("Tümü") && color != null) {
            if (trimName != null && !trimName.isBlank() && !trimName.equalsIgnoreCase("Tümü")) {
                return inventoryManager.hasStock(dealer.getId(), model, trimName, color);
            }
            return inventoryManager.getStock(dealer.getId(), model, color) > 0;
        }

        if (model != null && !model.isBlank() && !model.equalsIgnoreCase("Tümü")) {
            return !inventoryManager.getAvailableColors(dealer.getId(), model).isEmpty();
        }

        return true;
    }

    public List<Dealership> getDealerships() {
        return Collections.unmodifiableList(dealerships);
    }

    public List<Vehicle> getVehicles() {
        return Collections.unmodifiableList(vehicles);
    }

    public InventoryManager getInventoryManager() {
        return inventoryManager;
    }
}
