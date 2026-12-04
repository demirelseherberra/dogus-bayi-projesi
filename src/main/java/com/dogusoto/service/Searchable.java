package com.dogusoto.service;

import com.dogusoto.model.Dealership;
import java.util.List;

/**
 * Bayi arama ve filtreleme işlemlerini soyutlayan Interface.
 * Çok Biçimlilik ve Soyutlama (Abstraction) ilkesi.
 */
public interface Searchable {
    List<Dealership> search(SearchCriteria criteria);
    List<Dealership> findByCity(String city);
    List<Dealership> findByBrand(String brand);
}
