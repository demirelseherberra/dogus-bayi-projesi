package com.dogusoto.model;

/**
 * İçten yanmalı (benzin/dizel) araç sınıfı. Vehicle soyut sınıfından extends ile kalıtım alır.
 * Proje Sahipleri: Seher Berra Demirel
 */
public class CombustionVehicle extends Vehicle {

    // Sunum notu: static sayaç tüm CombustionVehicle nesneleri arasında ortaktır; her yeni araçta 1 artar
    private static int nesneAdedi = 0;

    // Motor hacmi fabrika çıkışı sabit olduğu için final yaptık
    private final int engineCc;
    private int horsePower;

    // Tam parametreli constructor
    public CombustionVehicle(String id, String brand, String model,
                             BodyType bodyType, double price,
                             int engineCc, int horsePower) {
        super(id, brand, model, bodyType, price); // Üst sınıf (Vehicle) constructor'ını çağırıyoruz
        this.engineCc = engineCc;                 // 'this' ile sınıfın alanı ve parametre karışmasın diye ayırıyoruz
        setHorsePower(horsePower);                // Doğrulama çalışsın diye setter kullandık
        nesneAdedi++;
    }

    // Constructor overloading: DataLoader'da beygir gücü girilmezse 'this(...)' ile üstteki constructor'a 150 HP yollar
    public CombustionVehicle(String id, String brand, String model,
                             BodyType bodyType, double price, int engineCc) {
        this(id, brand, model, bodyType, price, engineCc, 150);
    }

    public int getEngineCc() { return engineCc; }
    public int getHorsePower() { return horsePower; }

    // Kapsülleme ve doğrulama: Geçersiz (<= 0) beygir gücü gelirse hata fırlatıyoruz
    public void setHorsePower(int horsePower) {
        if (horsePower <= 0) {
            throw new IllegalArgumentException("Beygir gücü pozitif olmalı!");
        }
        this.horsePower = horsePower;
    }

    // static metot: Nesne oluşturmadan sınıf adıyla kaç araç üretildiğini alabiliriz
    public static int getNesneAdedi() { return nesneAdedi; }

    // Polimorfizm (@Override): İçten yanmalı araçlarda motor hacmine (engineCc) göre kademeli vergi hesaplanır
    @Override
    public double calculateTax() {
        if (engineCc <= 1600) {
            return getBasePrice() * 0.45;
        } else if (engineCc <= 2000) {
            return getBasePrice() * 0.60;
        } else {
            return getBasePrice() * 0.80;
        }
    }

    @Override
    public String getSpecs() {
        return engineCc + " cc, " + horsePower + " HP";
    }

    // super.toString() ile "Marka Model" bilgisini alıp sonuna motor gücünü ekliyoruz
    @Override
    public String toString() {
        return super.toString() + " (" + engineCc + " cc, " + horsePower + " HP)";
    }
}
