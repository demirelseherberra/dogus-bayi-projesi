package com.dogusoto.util;

import com.dogusoto.model.Dealership;
import com.dogusoto.model.Vehicle;

import java.io.File;
import java.io.PrintWriter;
import java.util.List;
import java.util.Scanner;

/**
 * Araç ve bayi özetini metin dosyasına (dogus_rapor.txt) kaydedip tekrar okuyan sınıf.
 * Sunum notu: Dosya işlemlerinde File, PrintWriter (yazma) ve Scanner (okuma) kullandık.
 * Proje Sahipleri: Seher Berra Demirel
 */
public class RaporYazici {

    // Raporun kaydedileceği dosya adı (değişmeyecek sabit değer olduğu için static final)
    private static final String DOSYA_YOLU = "dogus_rapor.txt";

    // PrintWriter kullanarak sistemdeki araç ve bayileri satır satır metin dosyasına yazar
    public static void raporYaz(List<Vehicle> vehicles, List<Dealership> dealerships) {
        File dosya = new File(DOSYA_YOLU);
        PrintWriter yazar = null;

        try {
            yazar = new PrintWriter(dosya);

            yazar.println("===== DOĞUŞ OTOMOTİV RAPORU =====");
            yazar.printf("Yazarlar: Seher Berra Demirel%n");
            yazar.println("--- ARAÇLAR ---");

            // for-each ile tüm araçları gezip calculateTax() sonucunu formatlı şekilde dosyaya yazdırıyoruz
            for (Vehicle v : vehicles) {
                yazar.printf("[%s] %s %s – Vergi: %,.0f TL%n",
                        v.getId(), v.getBrand(), v.getModel(), v.calculateTax());
            }

            yazar.println("--- BAYİLER ---");
            for (Dealership d : dealerships) {
                yazar.printf("[%s] %s / %s%n",
                        d.getId(), d.getName(), d.getLocation().getCity());
            }

            yazar.println("===== RAPOR SONU =====");
            System.out.println("  ✅ Rapor yazıldı: " + dosya.getAbsolutePath());

        } catch (Exception e) {
            System.out.println("  ❌ Dosya yazma hatası: " + e.getMessage());
        } finally {
            // Sunum notu: Hata oluşsa bile açık kalan dosya kaynağını kapatmak için finally içinde close() çağırıyoruz
            if (yazar != null) {
                yazar.close();
            }
        }
    }

    // Oluşturulan dosyayı exists() ile kontrol edip Scanner ile satır satır okur
    public static void raporOku() {
        File dosya = new File(DOSYA_YOLU);

        if (!dosya.exists()) {
            System.out.println("  ⚠️ Okunacak dosya bulunamadı.");
            return;
        }

        Scanner okuyucu = null;
        try {
            okuyucu = new Scanner(dosya); // Scanner bu sefer System.in yerine File nesnesinden okuyor
            System.out.println("  -- Dosya İçeriği (ilk 5 satır) --");

            int satirSayisi = 0;
            // hasNextLine() sonraki satır var mı diye bakar; ilk 5 satırı örnek olarak ekrana basıyoruz
            while (okuyucu.hasNextLine() && satirSayisi < 5) {
                String satir = okuyucu.nextLine();
                System.out.println("  " + satir);
                satirSayisi++;
            }
        } catch (Exception e) {
            System.out.println("  ❌ Dosya okuma hatası: " + e.getMessage());
        } finally {
            if (okuyucu != null) {
                okuyucu.close();
            }
        }
    }
}
