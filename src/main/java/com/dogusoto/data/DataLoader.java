package com.dogusoto.data;

import com.dogusoto.model.*;
import com.dogusoto.service.InventoryManager;

import java.util.ArrayList;
import java.util.List;

/**
 * Başlangıç verilerini yükleyen sınıf.
 * Araç modelleri, donanım paketleri (Trims), google maps gerçek bayi listesi
 * ve paket bazlı stok durumu .
 * Sunum notu: Tüm metotları static yaptık ki DataLoader'dan nesne (new) üretmeden doğrudan verileri çekebilelim.
 */
public class DataLoader {

    public static List<Brand> createInitialBrands() {
        List<Brand> brands = new ArrayList<>();

        brands.add(new Brand(
                "Volkswagen",
                "Das Auto / Bizden İyisi Yok",
                "Almanya (Wolfsburg)",
                "Alman mühendisliğinin güvenilirlik, teknoloji ve konfor simgesi. Geniş model yelpazesiyle her segmente hitap eden otomobil devi.",
                "1994 yılından beri Doğuş Otomotiv distribütörlüğünde Türkiye pazarının en çok tercih edilen lider otomotiv markalarından biridir."
        ));

        brands.add(new Brand(
                "Audi",
                "Vorsprung durch Technik (Teknoloji ile Bir Adım Önde)",
                "Almanya (Ingolstadt)",
                "Premium segmentte üstün işçilik, quattro dört tekerlekten çekiş teknolojisi ve elektrikli e-tron vizyonuyla lüksün öncüsü.",
                "Doğuş Otomotiv güvencesiyle Türkiye'de premium otomobil pazarında estetik, performans ve yüksek dijital inovasyon sunmaktadır."
        ));

        brands.add(new Brand(
                "Cupra",
                "Another Way (Sıra Dışı Bir Yol)",
                "İspanya (Barselona)",
                "Sıra dışı tasarım, sportif sürüş tutkusu ve elektrifikasyon odaklı performans markası. Cesur karakteriyle yeni nesil mobiliteyi temsil eder.",
                "Doğuş Otomotiv bünyesine katılan CUPRA, özel 'CUPRA Garage' ve 'CUPRA City Garage' konseptleriyle benzersiz deneyimler sunar."
        ));

        brands.add(new Brand(
                "Porsche",
                "There is no substitute (Yeri Doldurulamaz)",
                "Almanya (Stuttgart)",
                "Pistlerin efsanevi safkan spor otomobil üreticisi. Kusursuz yol tutuş, ikonik silüetler ve üst düzey lüks performansın buluşma noktası.",
                "Doğuş Otomotiv çatısı altında Porsche Studio ve Porsche Center'lar aracılığıyla spor otomobil tutkunlarına en üst düzey hizmeti verir."
        ));

        return brands;
    }

    // Polimorfizm örneği: Liste tipi Vehicle ama içine hem CombustionVehicle hem ElectricVehicle ekliyoruz
    public static List<Vehicle> createInitialVehicles() {
        List<Vehicle> vehicles = new ArrayList<>();

        // 1. CUPRA (List.of() ile her paketin donanım özelliklerini kısa yoldan liste olarak veriyoruz)
        Vehicle leon = new CombustionVehicle("CUP-LEON", "Cupra", "Leon", BodyType.HATCHBACK, 1_800_000, 1498);
        leon.addTrim(new Trim("V1", 1_800_000, List.of("1.5 eTSI 150 PS DSG", "18\" Çift Renkli Jantlar", "10\" Dokunmatik Ekran", "Şerit Takip Asistanı")));
        leon.addTrim(new Trim("VZ-Line", 2_150_000, List.of("1.5 eTSI 150 PS", "Bucket Yarış Koltukları", "BeatsAudio Ses Sistemi", "Bakır Tasarım Detayları", "Full Matrix LED")));
        vehicles.add(leon);

        Vehicle born = new ElectricVehicle("CUP-BORN", "Cupra", "Born", BodyType.HATCHBACK, 2_200_000, 58, 420);
        born.addTrim(new Trim("Standard", 2_200_000, List.of("204 PS Elektrikli Motor", "58 kWh Batarya", "420 km Menzil", "19\" Aero Jantlar", "Geri Görüş Kamerası")));
        born.addTrim(new Trim("e-Boost Pack", 2_480_000, List.of("231 PS e-Boost", "77 kWh Büyük Batarya", "540 km Uzun Menzil", "Head-Up Display", "Dinamica Koltuklar")));
        vehicles.add(born);

        // 2. PORSCHE
        Vehicle panamera = new CombustionVehicle("POR-PANA", "Porsche", "Panamera", BodyType.SEDAN, 9_000_000, 2894);
        panamera.addTrim(new Trim("Base", 9_000_000, List.of("2.9 V6 Biturbo 353 PS", "8 İleri PDK", "Adaptif Havalı Süspansiyon", "14 Yönlü Hafızalı Konfor Koltukları")));
        panamera.addTrim(new Trim("4 E-Hybrid", 10_600_000, List.of("470 PS Hibrit Güç", "Spor Egzoz Sistemi", "Sport Chrono Paketi", "21\" Panamera SportDesign Jantlar")));
        vehicles.add(panamera);

        Vehicle cayenne = new CombustionVehicle("POR-CAYC", "Porsche", "Cayenne Coupé", BodyType.SUV, 10_000_000, 2995);
        cayenne.addTrim(new Trim("Standard", 10_000_000, List.of("3.0 V6 Turbo 353 PS", "Sabit Panoramik Cam Tavan", "Sport Chrono Paketi", "20\" Cayenne Design Jantlar")));
        cayenne.addTrim(new Trim("E-Hybrid Platinum", 11_900_000, List.of("470 PS Hibrit Motor", "21\" RS Spyder Jantlar", "Bose Surround Ses", "Soft-Close Vakumlu Kapılar")));
        vehicles.add(cayenne);

        // 3. AUDI
        Vehicle a5 = new CombustionVehicle("AUD-A5SB", "Audi", "A5 Sportback", BodyType.SEDAN, 3_500_000, 1984);
        a5.addTrim(new Trim("Advanced", 3_500_000, List.of("40 TDI 204 PS quattro", "Matrix LED Farlar", "Audi Sanal Kokpit Plus", "Elektrikli Akıllı Bagaj Kapağı")));
        a5.addTrim(new Trim("S line", 3_950_000, List.of("40 TDI 204 PS quattro", "S line Spor Süspansiyon", "Bang & Olufsen 3D Ses", "19\" Çok Kollu Spor Jantlar")));
        vehicles.add(a5);

        Vehicle etron = new ElectricVehicle("AUD-ETGT", "Audi", "e-tron GT", BodyType.GT, 7_500_000, 93, 500);
        etron.addTrim(new Trim("quattro", 7_500_000, List.of("530 PS Çift Elektrikli Motor", "93.4 kWh Batarya", "500 km Menzil", "Adaptif 3 Odacıklı Havalı Süspansiyon")));
        etron.addTrim(new Trim("RS Dynamic", 8_900_000, List.of("646 PS Boost Gücü", "Tungsten Karbür Kaplama Frenler", "Karbon Tavan", "Audi Lazer Işıklı Farlar")));
        vehicles.add(etron);

        // 4. VOLKSWAGEN
        Vehicle golf = new CombustionVehicle("VW-GOLF", "Volkswagen", "Golf", BodyType.HATCHBACK, 1_500_000, 1498);
        golf.addTrim(new Trim("Life", 1_500_000, List.of("1.5 eTSI 115 PS Mild-Hybrid", "Dijital Kokpit Pro", "LED Farlar", "Kablosuz Şarj", "16\" Norfolk Jantlar")));
        golf.addTrim(new Trim("R-Line", 1_850_000, List.of("1.5 eTSI 150 PS Mild-Hybrid", "R-Line Spor Koltuklar & Direksiyon", "18\" Bergamo Jant", "Panoramik Cam Tavan", "IQ.LIGHT LED Matrix")));
        vehicles.add(golf);

        Vehicle tayron = new CombustionVehicle("VW-TAYRON", "Volkswagen", "Tayron", BodyType.SUV, 3_200_000, 1984);
        tayron.addTrim(new Trim("Elegance", 3_200_000, List.of("2.0 TDI 193 PS 4Motion", "Masaj Fonksiyonlu Ön Koltuklar", "19\" Catania Jantlar", "30 Renkli Ambiyans")));
        tayron.addTrim(new Trim("R-Line", 3_650_000, List.of("2.0 TDI 193 PS 4Motion", "Black Style Dış Tasarım", "20\" Misano Parlak Jantlar", "Harman Kardon Premium Ses")));
        vehicles.add(tayron);

        return vehicles;
    }

    public static List<Dealership> createInitialDealerships() {
        List<Dealership> dealerships = new ArrayList<>();

        // PORSCHE
        dealerships.add(new Dealership("POR-01", "Porsche Studio İstanbul",
                new Location("İstanbul", "Sarıyer / Vadi İstanbul, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=Porsche+Studio+%C4%B0stanbul"),
                List.of("Porsche")));

        dealerships.add(new Dealership("POR-02", "Porsche - Doğuş Oto Maslak",
                new Location("İstanbul", "Maslak / Sarıyer, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=Porsche+-+Do%C4%9Fu%C5%9F+Oto+Maslak"),
                List.of("Porsche")));

        dealerships.add(new Dealership("POR-03", "Porsche - Doğuş Oto Kartal",
                new Location("İstanbul", "Kartal, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=Porsche+-+Do%C4%9Fu%C5%9F+Oto+Kartal"),
                List.of("Porsche")));

        dealerships.add(new Dealership("POR-04", "Porsche - Vosmer Otomotiv",
                new Location("İzmir", "Gaziemir / Bornova, İzmir",
                        "https://www.google.com/maps/search/?api=1&query=Porsche+-+Vosmer+Otomotiv"),
                List.of("Porsche")));

        // CUPRA
        dealerships.add(new Dealership("CUP-01", "CUPRA City Garage İstanbul",
                new Location("İstanbul", "Galataport / Karaköy, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=CUPRA+City+Garage+%C4%B0stanbul"),
                List.of("Cupra")));

        dealerships.add(new Dealership("CUP-02", "CUPRA - Altur Otomotiv",
                new Location("İstanbul", "Yenibosna / Bahçelievler, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=CUPRA+-+Altur+Otomotiv"),
                List.of("Cupra")));

        dealerships.add(new Dealership("CUP-03", "CUPRA - Avek Tekstilkent",
                new Location("İstanbul", "Tekstilkent / Esenler, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=CUPRA+-+Avek+Tekstilkent"),
                List.of("Cupra")));

        dealerships.add(new Dealership("CUP-04", "CUPRA - Kayadibi Otomotiv",
                new Location("İstanbul", "Çekmeköy, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=CUPRA+-+Kayadibi+Otomotiv"),
                List.of("Cupra")));

        dealerships.add(new Dealership("CUP-05", "Erya Otomotiv - CUPRA Yetkili Satıcısı",
                new Location("İstanbul", "Kartal, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=Erya+Otomotiv+-+CUPRA+Yetkili+Sat%C4%B1c%C4%B1s%C4%B1"),
                List.of("Cupra")));

        // AUDI
        dealerships.add(new Dealership("AUD-01", "Audi - Doğuş Oto (Maslak)",
                new Location("İstanbul", "Maslak / Sarıyer, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=Audi+-+Do%C4%9Fu%C5%9F+Oto+Maslak"),
                List.of("Audi")));

        dealerships.add(new Dealership("AUD-02", "Audi - Doğuş Oto (Kartal)",
                new Location("İstanbul", "Kartal, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=Audi+-+Do%C4%9Fu%C5%9F+Oto+Kartal"),
                List.of("Audi")));

        dealerships.add(new Dealership("AUD-03", "Audi - Doğuş Oto (Esenyurt)",
                new Location("İstanbul", "Esenyurt, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=Audi+-+Do%C4%9Fu%C5%9F+Oto+Esenyurt"),
                List.of("Audi")));

        dealerships.add(new Dealership("AUD-04", "Audi - Avek Otomotiv Tekstilkent",
                new Location("İstanbul", "Tekstilkent / Esenler, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=Audi+-+Avek+Otomotiv+Tekstilkent"),
                List.of("Audi")));

        dealerships.add(new Dealership("AUD-05", "Audi - Özön Otomotiv",
                new Location("İstanbul", "Çekmeköy, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=Audi+-+%C3%96z%C3%B6n+Otomotiv"),
                List.of("Audi")));

        dealerships.add(new Dealership("AUD-06", "Audi - Vosmer Otomotiv",
                new Location("İzmir", "Bornova / Gaziemir, İzmir",
                        "https://www.google.com/maps/search/?api=1&query=Audi+-+Vosmer+Otomotiv"),
                List.of("Audi")));

        dealerships.add(new Dealership("AUD-07", "Audi - Eröz Otomotiv",
                new Location("İzmir", "Bornova, İzmir",
                        "https://www.google.com/maps/search/?api=1&query=Audi+-+Er%C3%B6z+Otomotiv"),
                List.of("Audi")));

        dealerships.add(new Dealership("AUD-08", "Audi - Avek Otomotiv Karşıyaka",
                new Location("İzmir", "Karşıyaka / Çiğli, İzmir",
                        "https://www.google.com/maps/search/?api=1&query=Audi+-+Avek+Otomotiv+Kar%C5%9F%C4%B1yaka"),
                List.of("Audi")));

        dealerships.add(new Dealership("AUD-09", "Audi Yetkili Servisi Otomol İzmir",
                new Location("İzmir", "Bornova, İzmir",
                        "https://www.google.com/maps/search/?api=1&query=Audi+Yetkili+Servisi+Otomol+%C4%B0zmir"),
                List.of("Audi")));

        // VOLKSWAGEN
        dealerships.add(new Dealership("VW-01", "Volkswagen - Doğuş Oto Maslak",
                new Location("İstanbul", "Maslak / Sarıyer, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=Volkswagen+-+Do%C4%9Fu%C5%9F+Oto+Maslak"),
                List.of("Volkswagen")));

        dealerships.add(new Dealership("VW-02", "Volkswagen - Doğuş Oto Kartal",
                new Location("İstanbul", "Kartal, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=Volkswagen+-+Do%C4%9Fu%C5%9F+Oto+Kartal"),
                List.of("Volkswagen")));

        dealerships.add(new Dealership("VW-03", "Volkswagen - Doğuş Oto Esenyurt",
                new Location("İstanbul", "Esenyurt, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=Volkswagen+-+Do%C4%9Fu%C5%9F+Oto+Esenyurt"),
                List.of("Volkswagen")));

        dealerships.add(new Dealership("VW-04", "Volkswagen - Altur",
                new Location("İstanbul", "Yenibosna / Bahçelievler, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=Volkswagen+-+Altur"),
                List.of("Volkswagen")));

        dealerships.add(new Dealership("VW-05", "Volkswagen - Avek Tekstilkent",
                new Location("İstanbul", "Tekstilkent / Esenler, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=Volkswagen+-+Avek+Tekstilkent"),
                List.of("Volkswagen")));

        dealerships.add(new Dealership("VW-06", "Volkswagen - Avek Ümraniye",
                new Location("İstanbul", "Ümraniye, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=Volkswagen+-+Avek+%C3%9Cmraniye"),
                List.of("Volkswagen")));

        dealerships.add(new Dealership("VW-07", "Volkswagen - Acarlar",
                new Location("İstanbul", "Beykoz / Kavacık, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=Volkswagen+-+Acarlar"),
                List.of("Volkswagen")));

        dealerships.add(new Dealership("VW-08", "Volkswagen - Özön İstanbul",
                new Location("İstanbul", "Çekmeköy, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=Volkswagen+-+%C3%96z%C3%B6n+%C4%B0stanbul"),
                List.of("Volkswagen")));

        dealerships.add(new Dealership("VW-09", "Volkswagen - Tamaş",
                new Location("İstanbul", "Bakırköy, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=Volkswagen+-+Tama%C5%9F"),
                List.of("Volkswagen")));

        dealerships.add(new Dealership("VW-10", "Volkswagen - Aykan Kağıthane",
                new Location("İstanbul", "Kağıthane, İstanbul",
                        "https://www.google.com/maps/search/?api=1&query=Volkswagen+-+Aykan+Ka%C4%9F%C4%B1thane"),
                List.of("Volkswagen")));

        dealerships.add(new Dealership("VW-11", "Volkswagen - Aykan Gebze",
                new Location("Kocaeli", "Gebze, Kocaeli",
                        "https://www.google.com/maps/search/?api=1&query=Volkswagen+-+Aykan+Gebze"),
                List.of("Volkswagen")));

        dealerships.add(new Dealership("VW-12", "Volkswagen - Vosmer Gaziemir",
                new Location("İzmir", "Gaziemir, İzmir",
                        "https://www.google.com/maps/search/?api=1&query=Volkswagen+-+Vosmer+Gaziemir"),
                List.of("Volkswagen")));

        dealerships.add(new Dealership("VW-13", "Volkswagen - Vosmer Bornova",
                new Location("İzmir", "Bornova, İzmir",
                        "https://www.google.com/maps/search/?api=1&query=Volkswagen+-+Vosmer+Bornova"),
                List.of("Volkswagen")));

        dealerships.add(new Dealership("VW-14", "Volkswagen - Avek Karşıyaka",
                new Location("İzmir", "Karşıyaka / Çiğli, İzmir",
                        "https://www.google.com/maps/search/?api=1&query=Volkswagen+-+Avek+Kar%C5%9F%C4%B1yaka"),
                List.of("Volkswagen")));

        dealerships.add(new Dealership("VW-15", "Volkswagen - Demoto Manisa",
                new Location("Manisa", "Merkez, Manisa",
                        "https://www.google.com/maps/search/?api=1&query=Volkswagen+-+Demoto+Manisa"),
                List.of("Volkswagen")));

        return dealerships;
    }

    public static InventoryManager createInitialInventory() {
        InventoryManager inventory = new InventoryManager();

        // 1. PORSCHE (Panamera: Base & 4 E-Hybrid | Cayenne Coupé: Standard & E-Hybrid Platinum)
        inventory.addStock("POR-01", "Panamera", "Base", CarColor.SIYAH, 2);
        inventory.addStock("POR-01", "Panamera", "4 E-Hybrid", CarColor.SIYAH, 1);
        inventory.addStock("POR-01", "Cayenne Coupé", "E-Hybrid Platinum", CarColor.MAVI, 2);

        inventory.addStock("POR-02", "Panamera", "4 E-Hybrid", CarColor.MAVI, 2);
        inventory.addStock("POR-02", "Cayenne Coupé", "Standard", CarColor.SIYAH, 3);
        inventory.addStock("POR-02", "Cayenne Coupé", "E-Hybrid Platinum", CarColor.SIYAH, 1);

        inventory.addStock("POR-03", "Panamera", "Base", CarColor.SIYAH, 1);
        inventory.addStock("POR-03", "Cayenne Coupé", "Standard", CarColor.SIYAH, 2);

        inventory.addStock("POR-04", "Panamera", "4 E-Hybrid", CarColor.SIYAH, 2);
        inventory.addStock("POR-04", "Cayenne Coupé", "E-Hybrid Platinum", CarColor.MAVI, 1);

        // 2. CUPRA (Born: Standard & e-Boost Pack | Leon: V1 & VZ-Line)
        inventory.addStock("CUP-01", "Born", "e-Boost Pack", CarColor.SIYAH, 4);
        inventory.addStock("CUP-01", "Born", "Standard", CarColor.MAVI, 3);
        inventory.addStock("CUP-01", "Leon", "VZ-Line", CarColor.SIYAH, 2);

        inventory.addStock("CUP-02", "Leon", "V1", CarColor.SIYAH, 4);
        inventory.addStock("CUP-02", "Leon", "VZ-Line", CarColor.MAVI, 3);
        inventory.addStock("CUP-02", "Born", "e-Boost Pack", CarColor.SIYAH, 2);

        inventory.addStock("CUP-03", "Leon", "VZ-Line", CarColor.MAVI, 3);
        inventory.addStock("CUP-03", "Born", "Standard", CarColor.SIYAH, 2);

        inventory.addStock("CUP-04", "Leon", "V1", CarColor.SIYAH, 3);
        inventory.addStock("CUP-04", "Born", "e-Boost Pack", CarColor.MAVI, 2);

        inventory.addStock("CUP-05", "Leon", "VZ-Line", CarColor.MAVI, 2);
        inventory.addStock("CUP-05", "Born", "e-Boost Pack", CarColor.SIYAH, 3);

        // 3. AUDI (A5 Sportback: Advanced & S line | e-tron GT: quattro & RS Dynamic)
        inventory.addStock("AUD-01", "A5 Sportback", "S line", CarColor.SIYAH, 3);
        inventory.addStock("AUD-01", "A5 Sportback", "Advanced", CarColor.MAVI, 2);
        inventory.addStock("AUD-01", "e-tron GT", "RS Dynamic", CarColor.SIYAH, 2);

        inventory.addStock("AUD-02", "A5 Sportback", "Advanced", CarColor.MAVI, 2);
        inventory.addStock("AUD-02", "e-tron GT", "quattro", CarColor.SIYAH, 1);

        inventory.addStock("AUD-03", "A5 Sportback", "S line", CarColor.SIYAH, 2);
        inventory.addStock("AUD-04", "A5 Sportback", "S line", CarColor.SIYAH, 3);
        inventory.addStock("AUD-04", "e-tron GT", "quattro", CarColor.MAVI, 2);

        inventory.addStock("AUD-05", "A5 Sportback", "Advanced", CarColor.MAVI, 2);
        inventory.addStock("AUD-06", "A5 Sportback", "S line", CarColor.SIYAH, 3);
        inventory.addStock("AUD-06", "e-tron GT", "RS Dynamic", CarColor.SIYAH, 1);

        inventory.addStock("AUD-07", "A5 Sportback", "Advanced", CarColor.MAVI, 2);
        inventory.addStock("AUD-08", "A5 Sportback", "S line", CarColor.SIYAH, 2);
        inventory.addStock("AUD-09", "e-tron GT", "quattro", CarColor.MAVI, 1);

        // 4. VOLKSWAGEN (Golf: Life & R-Line | Tayron: Elegance & R-Line)
        inventory.addStock("VW-01", "Golf", "R-Line", CarColor.SIYAH, 4);
        inventory.addStock("VW-01", "Golf", "Life", CarColor.MAVI, 3);
        inventory.addStock("VW-01", "Tayron", "R-Line", CarColor.SIYAH, 2);

        inventory.addStock("VW-02", "Golf", "Life", CarColor.SIYAH, 3);
        inventory.addStock("VW-02", "Tayron", "Elegance", CarColor.MAVI, 2);

        inventory.addStock("VW-03", "Golf", "R-Line", CarColor.MAVI, 3);
        inventory.addStock("VW-03", "Tayron", "R-Line", CarColor.SIYAH, 2);

        inventory.addStock("VW-04", "Golf", "R-Line", CarColor.SIYAH, 2);
        inventory.addStock("VW-04", "Tayron", "Elegance", CarColor.MAVI, 2);

        inventory.addStock("VW-05", "Golf", "Life", CarColor.MAVI, 3);
        inventory.addStock("VW-05", "Tayron", "R-Line", CarColor.SIYAH, 2);

        inventory.addStock("VW-06", "Golf", "Life", CarColor.SIYAH, 2);
        inventory.addStock("VW-07", "Golf", "R-Line", CarColor.MAVI, 2);
        inventory.addStock("VW-08", "Tayron", "R-Line", CarColor.SIYAH, 2);
        inventory.addStock("VW-09", "Golf", "Life", CarColor.SIYAH, 3);
        inventory.addStock("VW-10", "Golf", "R-Line", CarColor.MAVI, 2);

        inventory.addStock("VW-11", "Golf", "R-Line", CarColor.SIYAH, 3); // Gebze, Kocaeli
        inventory.addStock("VW-11", "Tayron", "Elegance", CarColor.SIYAH, 2);

        inventory.addStock("VW-12", "Golf", "R-Line", CarColor.SIYAH, 2); // Gaziemir, İzmir
        inventory.addStock("VW-12", "Tayron", "R-Line", CarColor.MAVI, 2);

        inventory.addStock("VW-13", "Golf", "Life", CarColor.MAVI, 3); // Bornova, İzmir
        inventory.addStock("VW-14", "Golf", "R-Line", CarColor.SIYAH, 2); // Karşıyaka, İzmir

        inventory.addStock("VW-15", "Golf", "Life", CarColor.SIYAH, 3); // Manisa
        inventory.addStock("VW-15", "Tayron", "R-Line", CarColor.MAVI, 2);

        return inventory;
    }
}
