package com.dogusoto;

import com.dogusoto.data.DataLoader;
import com.dogusoto.exception.OutOfStockException;
import com.dogusoto.model.*;
import com.dogusoto.service.InventoryManager;
import com.dogusoto.service.SearchCriteria;
import com.dogusoto.service.SearchService;
import com.dogusoto.ui.DogusOtoPortalFrame;
import com.dogusoto.util.RaporYazici;

import javax.swing.SwingUtilities;
import java.util.List;
import java.util.Scanner;

// Projenin ana giriş sınıfı. Önce konsolda derste gördüğümüz OOP ve Java yapılarını çalıştırıp özetliyoruz,
// ardından Swing masaüstü arayüzünü ve etkileşimli terminal menüsünü başlatıyoruz.
public class Main {

    // Sunum notu: static tanımladığımız için bu değişken tek bir nesneye değil doğrudan Main sınıfına aittir.
    // Konsolda her işlem yapıldığında ortak sayacı 1 artırıyoruz.
    private static int aramaAdedi = 0;

    public static void main(String[] args) {

        // Temel veri tipleri (int, double, boolean, char, String).
        // PROJE_ADI 'final' olduğu için sabitlenir, program çalışırken değeri değiştirilemez.
        int yil = 2024;
        double vergiOran = 0.5;
        boolean guiAcik = true;
        char sistem = 'D';
        final String PROJE_ADI = "Doğuş Otomotiv Stok Sistemi";
        String yazarlar = "Seher Berra Demirel";

        // Sunum notu: println alt satıra geçirir; printf ise %s (metin), %d (tam sayı), %.0f (ondalık) gibi yer tutucularla hizalı çıktı verir.
        System.out.println("================================================================");
        System.out.printf("   %s%n", PROJE_ADI);
        System.out.printf("   Proje Sahipleri : %s%n", yazarlar);
        System.out.printf("   Yıl : %d  |  Vergi Oranı : %.0f%%%n", yil, vergiOran * 100);
        System.out.printf("   Sistem Kodu : %c  |  Arayüz Aktif : %b%n", sistem, guiAcik);
        System.out.println("================================================================\n");

        // Başlangıç verilerini DataLoader'daki static metotlardan çekip servislerimizi 'new' ile oluşturuyoruz.
        List<Vehicle> vehicles = DataLoader.createInitialVehicles();
        List<Dealership> dealerships = DataLoader.createInitialDealerships();
        InventoryManager invManager = DataLoader.createInitialInventory();
        SearchService searchSvc = new SearchService(dealerships, vehicles, invManager);

        // Sunum notu (Polimorfizm & for-each): Liste Vehicle tipinde ama içinde hem CombustionVehicle hem ElectricVehicle var.
        // Döngüde v.calculateTax() dediğimizde Java aracın gerçek sınıfına bakıp doğru vergi formülünü otomatik çalıştırıyor.
        System.out.println(">>> TÜM ARAÇLAR VE VERGİ HESAPLAMALARI:");
        System.out.printf("%-10s | %-12s | %-16s | %-10s | %s%n",
                "KOD", "MARKA", "MODEL", "KASA", "VERGİ (TL)");
        System.out.println("-------------------------------------------------------------------");
        for (Vehicle v : vehicles) {
            System.out.printf("%-10s | %-12s | %-16s | %-10s | %,.0f TL%n",
                    v.getId(), v.getBrand(), v.getModel(),
                    v.getBodyType(), v.calculateTax());
        }

        // Sunum notu (Interface & instanceof): Tüm araçlar içinde sadece Chargeable arayüzünü implemente edenleri
        // 'instanceof' ile ayıklıyoruz. Böylece benzinli araçlarda olmayan batarya ve menzil metotlarını güvenle çağırabiliyoruz.
        System.out.println("\n>>> ELEKTRİKLİ ARAÇLAR:");
        for (Vehicle v : vehicles) {
            if (v instanceof Chargeable c) {
                System.out.printf("⚡ %s %s → Batarya: %.0f kWh | Menzil: %d km%n",
                        v.getBrand(), v.getModel(),
                        c.getBatteryKwh(), c.getRangeKm());
            }
        }

        // Sunum notu (Dizi / Array): Sabit 4 markayı normal dizide tutup klasik for döngüsüyle index numarasına göre yazdırıyoruz.
        // Araba/bayi listelerinde ArrayList kullanırken burada sabit sayı olduğu için String[] dizisi tercih ettik.
        System.out.println("\n>>> PORTALDAKİ MARKALAR:");
        String[] markalar = {"Volkswagen", "Audi", "Cupra", "Porsche"};
        for (int i = 0; i < markalar.length; i++) {
            System.out.printf("  [%d] %s%n", i + 1, markalar[i]);
        }

        // Aritmetik (+), karşılaştırma (>, >=) ve mantıksal (&& ve) operatörler + if / else if / else yapısı
        System.out.println("\n>>> SİSTEM ÖZETİ:");
        int toplamArac = vehicles.size();
        int toplamBayi = dealerships.size();
        System.out.printf("  Toplam kayıt (araç + bayi) : %d%n", toplamArac + toplamBayi);

        boolean buyukSistem = (toplamBayi > 10) && (toplamArac >= 8);
        System.out.println("  Geniş bayi ağı aktif mi? " + buyukSistem);

        if (toplamBayi > 20) {
            System.out.println("  ✅ 20'den fazla yetkili bayi ile hizmet veriliyor.");
        } else if (toplamBayi > 10) {
            System.out.println("  ⚠️  10–20 arası bayi mevcut.");
        } else {
            System.out.println("  ❌ Az sayıda bayi.");
        }

        // Sunum notu (Metot Overloading): Aşağıdaki 3 çağrı da aynı 'formatInfo' metoduna gidiyor
        // ama gönderdiğimiz parametre sayısına göre Java hangisinin çalışacağını kendisi seçiyor.
        System.out.println("\n>>> ÖRNEK ARAÇ KARTLARI:");
        System.out.println(formatInfo("Volkswagen Golf"));
        System.out.println(formatInfo("Volkswagen Golf", "Siyah"));
        System.out.println(formatInfo("Porsche Panamera", "Mavi", 9_000_000));

        // Sunum notu (Exception Handling): İlk satış normal geçiyor. İkinci satırda stoktan fazla (999 adet) istiyoruz;
        // InventoryManager içindeki reduceStock() metodu 'throw new OutOfStockException' ile hata fırlatıyor, catch yakalıyor.
        // finally bloğu ise hata yakalansa da yakalanmasa da en sonda mutlaka çalışıyor.
        System.out.println("\n>>> STOK DÜŞME VE HATA KONTROLÜ:");
        try {
            invManager.reduceStock("CUP-01", "Leon", CarColor.SIYAH, 2);
            System.out.println("  ✅ 2 adet satış başarılı.");
            invManager.reduceStock("CUP-01", "Leon", CarColor.SIYAH, 999);
        } catch (OutOfStockException e) {
            System.out.println("  ⚠️  Yakalanan Stok Hatası: " + e.getMessage());
        } finally {
            System.out.println("  Stok kontrol adımı tamamlandı.");
        }

        // Sunum notu (Dosya I/O): RaporYazici sınıfı PrintWriter ile 'dogus_rapor.txt' dosyasına yazıyor,
        // ardından Scanner kullanarak aynı dosyadan geri okuyor.
        System.out.println("\n>>> RAPOR DOSYASI İŞLEMLERİ:");
        RaporYazici.raporYaz(vehicles, dealerships);
        RaporYazici.raporOku();

        // Sunum notu (Swing GUI): Arayüz bileşenlerinin güvenli ve donmadan açılması için SwingUtilities.invokeLater kullanıyoruz.
        System.out.println("\n================================================================");
        System.out.println("🌐 Doğuş Otomotiv Web Portalı açılıyor...");
        System.out.println("================================================================");

        SwingUtilities.invokeLater(() -> {
            DogusOtoPortalFrame portal = new DogusOtoPortalFrame(searchSvc, invManager);
            portal.setVisible(true);
        });

        // Sunum notu (Thread): Scanner.nextLine() kullanıcıdan girdi beklerken programı durdurur.
        // GUI açıkken terminal menüsünün de aynı anda kullanılabilmesi için konsol menüsünü ayrı bir Thread'de başlatıyoruz.
        Thread konsolThread = new Thread(() ->
                konsolMenusu(vehicles, dealerships, invManager, searchSvc, markalar)
        );
        konsolThread.setDaemon(true); // Ana uygulama penceresi kapatılınca arka plandaki bu thread de otomatik kapanır
        konsolThread.start();
    }

    // Metot Overloading: Parametre sayısı farklı 3 adet aynı isimli formatInfo metodu
    static String formatInfo(String arac) {
        return "  🚗 " + arac;
    }

    static String formatInfo(String arac, String renk) {
        return "  🚗 " + arac + " – " + renk;
    }

    static String formatInfo(String arac, String renk, double fiyat) {
        return String.format("  🚗 %-25s – %-6s – %,.0f TL", arac, renk, fiyat);
    }

    // Sunum notu: Scanner ile klavyeden veri alıp while döngüsü ve switch-case ile yönlendirdiğimiz konsol menüsü
    static void konsolMenusu(List<Vehicle> vehicles,
                             List<Dealership> dealerships,
                             InventoryManager invManager,
                             SearchService searchSvc,
                             String[] markalar) {

        Scanner scanner = new Scanner(System.in);
        boolean devam = true;

        while (devam) {
            System.out.println("\n╔══════════════════════════╗");
            System.out.println("║      KONSOL MENÜSÜ       ║");
            System.out.println("╠══════════════════════════╣");
            System.out.println("║ 1. Tüm araçları listele  ║");
            System.out.println("║ 2. Marka seç             ║");
            System.out.println("║ 3. Bayi listesi          ║");
            System.out.println("║ 4. Stok sorgula          ║");
            System.out.println("║ 5. Çıkış                 ║");
            System.out.println("╚══════════════════════════╝");
            System.out.print("Seçiminiz (1-5): ");

            // trim() ile kullanıcının başta veya sonda bıraktığı gereksiz boşlukları temizliyoruz
            String girdi = scanner.nextLine().trim();
            aramaAdedi++;

            switch (girdi) {
                case "1" -> {
                    System.out.println("\n-- Tüm Araçlar --");
                    for (int i = 0; i < vehicles.size(); i++) {
                        // Araç nesnesini yazdırırken Vehicle/alt sınıflarda ezdiğimiz (Override) toString() otomatik çağrılır
                        System.out.printf("  %d) %s%n", i + 1, vehicles.get(i).toString());
                    }
                }
                case "2" -> {
                    System.out.println("Markalar:");
                    for (int i = 0; i < markalar.length; i++) {
                        System.out.printf("  %d) %s%n", i + 1, markalar[i]);
                    }
                    System.out.print("Numara girin: ");
                    String secim = scanner.nextLine().trim();
                    try {
                        // Kullanıcı metin olarak girdiği sayıyı Integer.parseInt ile int'e çeviriyoruz; harf girerse catch yakalar
                        int idx = Integer.parseInt(secim) - 1;
                        if (idx >= 0 && idx < markalar.length) {
                            String secilenMarka = markalar[idx];
                            for (Vehicle v : vehicles) {
                                // equalsIgnoreCase büyük-küçük harf farkını önemsemeden eşitlik kontrolü yapar
                                if (v.getBrand().equalsIgnoreCase(secilenMarka)) {
                                    System.out.printf("  → %-16s | %s%n",
                                            v.getModel(), v.getSpecs());
                                }
                            }
                        } else {
                            System.out.println("Geçersiz numara.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Lütfen geçerli bir sayı giriniz!");
                    }
                }
                case "3" -> {
                    for (Dealership d : dealerships) {
                        // Composition örneği: d.getLocation().getCity() ile bayi içindeki Location nesnesinin şehrine ulaşıyoruz
                        System.out.printf("  🏢 %-32s | %s%n",
                                d.getName(), d.getLocation().getCity());
                    }
                }
                case "4" -> {
                    System.out.print("Model adı (örn: Golf, Leon): ");
                    String modelAdi = scanner.nextLine().trim();
                    System.out.print("Renk (SIYAH/MAVI): ");
                    String renkStr = scanner.nextLine().trim().toUpperCase();

                    // Ternary (üçlü) operatör ile girilen metni CarColor enum tipine çeviriyoruz
                    CarColor renk = renkStr.equals("MAVI") ? CarColor.MAVI : CarColor.SIYAH;

                    SearchCriteria kriter = new SearchCriteria(null, modelAdi, renk, null);
                    List<Dealership> sonuclar = searchSvc.search(kriter);

                    if (sonuclar.isEmpty()) {
                        System.out.println("❌ Stok bulunamadı.");
                    } else {
                        System.out.printf("✅ %d bayide stok var:%n", sonuclar.size());
                        for (Dealership d : sonuclar) {
                            System.out.printf("   • %s – %s%n",
                                    d.getName(), d.getLocation().getCity());
                        }
                    }
                    System.out.printf("Toplam yapılan işlem: %d%n", aramaAdedi());
                }
                case "5" -> {
                    System.out.println("Konsol menüsü kapatılıyor...");
                    devam = false;
                }
                default -> System.out.println("1-5 arası bir değer girin.");
            }
        }
        scanner.close();
    }

    // static metot: Nesne oluşturmadan Main.aramaAdedi() şeklinde veya sınıf içinden doğrudan çağrılabilir
    public static int aramaAdedi() {
        return aramaAdedi;
    }
}
