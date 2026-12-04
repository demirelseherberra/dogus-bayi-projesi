# Doğuş Otomotiv Bayi & Stok Sorgulama Sistemi

Doğuş Otomotiv'in dört markasının (Volkswagen, Audi, Cupra, Porsche) modellerini, donanım paketlerini ve renklerini seçip **hangi bayide stokta olduğunu** anında gören bir Java masaüstü uygulaması. Bayiye çift tıklayınca Google Maps'te açılır.

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-build-C71A36?logo=apachemaven&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-blue)
![OOP](https://img.shields.io/badge/Konu-Nesne%20Yönelimli%20Programlama-success)

<p align="center">
  <img src="docs/ekran-goruntusu-1.png" alt="Cupra Born stok sorgulama ekranı" width="49%">
  <img src="docs/ekran-goruntusu-2.png" alt="Audi e-tron GT stok sorgulama ekranı" width="49%">
</p>

## Özellikler

- **Görsel araç seçimi:** 4 marka, 8 model, her model için siyah ve mavi renk ve ön / yan / arka / iç mekan fotoğrafları
- **Donanım paketi bazlı stok:** Her modelin 2 paketi var (örn. Golf Life / R-Line); paket değişince stok ve fiyat anında güncellenir
- **33 yetkili bayi:** İstanbul, İzmir, Kocaeli ve Manisa; şehre göre filtreleme
- **Google Maps entegrasyonu:** Seçilen bayi varsayılan tarayıcıda açılır
- **Vergi simülasyonu:** Elektrikli araçlarda %10, benzinli araçlarda motor hacmine göre kademeli oran
- **Rapor çıktısı:** Araç ve bayi listesi `dogus_rapor.txt` dosyasına yazılır
- **Konsol menüsü:** Pencere ile birlikte terminalden de sorgulama yapılabilir

## Nasıl kullanılır?

1. Üstteki logolardan bir **marka** seç
2. **Model** ve **renk** seç, açı butonlarıyla aracı farklı yönlerden gör
3. Bir **donanım paketi** seç
4. Sağ tarafta o pakette stoğu olan bayiler listelenir, istersen şehre göre filtrele
5. Bayiye **çift tıkla** veya "Google Maps'te Aç" butonuna bas

## Çalıştırma

**Gereksinimler:** JDK 17 veya üzeri, Maven (IntelliJ IDEA'da hazır gelir)

```bash
git clone https://github.com/demirelseherberra/dogus-bayi-projesi.git
cd dogus-bayi-projesi
mvn compile
java -cp target/classes com.dogusoto.Main
```

IntelliJ IDEA kullanıyorsan projeyi aç ve `Main.java` dosyasını çalıştır.

## Kullanılan OOP kavramları

| Kavram | Projedeki örneği |
|---|---|
| **Kalıtım (Inheritance)** | `Vehicle` → `CombustionVehicle`, `ElectricVehicle` |
| **Soyut sınıf ve soyut metot** | `Vehicle` sınıfı, `calculateTax()` ve `getSpecs()` |
| **Arayüz (Interface)** | `Chargeable` (elektrikli araçlar), `Searchable` (arama servisi) |
| **Çok biçimlilik (Polymorphism)** | `List<Vehicle>` içinde farklı araç türleri, her biri kendi `calculateTax()` formülüyle |
| **Kapsülleme (Encapsulation)** | `private` alanlar, get/set metotları, set içinde doğrulama |
| **Composition (has-a)** | `Dealership` → `Location`, `Vehicle` → `Trim` |
| **Enum** | `CarColor`, `BodyType` |
| **Record** | `StockKey` (stok anahtarı) |
| **Overloading** | Constructor'lar, `addStock`, `getStock`, `reduceStock`, `formatInfo` |
| **static ve final** | Nesne sayaçları, sabitler |
| **Özel exception** | `OutOfStockException`, `DealerNotFoundException` |
| **Hata yönetimi** | `try / catch / finally`, `throw`, `throws` |
| **Koleksiyonlar ve Generics** | `ArrayList`, `HashMap`, `List<Vehicle>` |
| **Stream API** | Bayi arama ve filtreleme |
| **Dosya işlemleri** | `File`, `PrintWriter`, `Scanner` (`RaporYazici`) |
| **Swing arayüz** | `JFrame`, `JTable`, `BorderLayout`, olay dinleyicileri |
| **Thread** | Konsol menüsü ayrı iş parçacığında çalışır |

## Proje yapısı

```
src/main/java/com/dogusoto/
├── Main.java                  Programın başlangıç noktası ve konsol menüsü
├── model/                     Vehicle, CombustionVehicle, ElectricVehicle, Trim,
│                              Dealership, Location, Brand, StockKey, enum'lar, Chargeable
├── service/                   SearchService, InventoryManager, SearchCriteria, Searchable
├── data/                      DataLoader (marka, araç, bayi ve stok verileri)
├── exception/                 OutOfStockException, DealerNotFoundException
├── ui/                        DogusOtoPortalFrame, BayiSorgulamaFrame
└── util/                      RaporYazici
src/main/resources/images/     Marka logoları ve araç görselleri
```

## Not

Bayi ve stok verileri **örnek (mock) veridir**, gerçek stok durumunu yansıtmaz. Bayi adları Google Maps'teki yetkili bayilerden alınmıştır.

Bu proje bir ders çalışmasıdır, resmi bir Doğuş Otomotiv ürünü değildir. Marka adları, logoları ve araç görselleri ilgili şirketlerin mülkiyetindedir.

## Geliştirici

**Seher Berra Demirel**, Nesne Yönelimli Programlama dersi dönem projesi
