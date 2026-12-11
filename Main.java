
public class Main {

    public static void main(String[] args) {

        System.out.println("BPR217 Odev 2 | Berrak Su Ozcan | 250053422");

        Gonderi[] gonderiler = {
                new StandartGonderi("KG100001", "Ali Kaya", "Ayse Demir", 2.0),
                new StandartGonderi("KG100002", "Mehmet Can", "Zeynep Yilmaz", 5.0),

                new EkspresGonderi("KG100003", "Ahmet Yildiz", "Elif Acar", 2.0, true),
                new EkspresGonderi("KG100004", "Can Demir", "Ece Kaya", 3.0, false),

                new SogukZincirGonderi("KG100005", "Murat Aslan", "Deniz Kurt", 2.0, -5),
                new SogukZincirGonderi("KG100006", "Selin Ak", "Bora Tas", 4.0, 5),
                new UluslararasiGonderi("KG100007", "Berrak Su", "Ali Yilmaz",
                        3.0, "Almanya", 200),

                new UluslararasiGonderi("KG100008", "Berrak Su", "Ece Demir",
                        5.0, "Fransa", 300)
        };

        // Abstract sinif oldugu icin bu satir derleme hatasi verir:
        // Gonderi hataliGonderi = new Gonderi("KG000001", "Ali Kaya", "Ayse Demir", 2.0);

        double toplamCiro = 0;
        int toplamTeslimGunu = 0;
        Gonderi enPahaliGonderi = gonderiler[0];

        System.out.println("\n--- GONDERI ETIKETLERI ---");

        for (Gonderi gonderi : gonderiler) {

            gonderi.etiketYazdir();

            toplamCiro += gonderi.ucretHesapla();
            toplamTeslimGunu += gonderi.teslimGunu();

            if (gonderi.ucretHesapla() > enPahaliGonderi.ucretHesapla()) {
                enPahaliGonderi = gonderi;
            }
        }

        double ortalamaTeslimGunu =
                toplamTeslimGunu / (double) gonderiler.length;

        System.out.println("\n--- GENEL RAPOR ---");
        System.out.println("Toplam Ciro: " + toplamCiro + " TL");
        System.out.println("En Pahali Gonderi: " + enPahaliGonderi.getTakipNo());
        System.out.println("Ortalama Teslim Gunu: " + ortalamaTeslimGunu);

        int ayniGunEkspresSayisi = 0;

        for (Gonderi gonderi : gonderiler) {

            if (gonderi instanceof EkspresGonderi) {

                EkspresGonderi ekspres =
                        (EkspresGonderi) gonderi;

                if (ekspres.isAyniGun()) {
                    ayniGunEkspresSayisi++;
                }
            }
        }

        System.out.println("Ayni Gun Teslim Edilecek Ekspres Sayisi: "
                + ayniGunEkspresSayisi);

        System.out.println("\n--- INDIRIMLI UCRET ---");
        System.out.println("KG100001 numarali gonderinin %15 indirimli fiyati: "
                + gonderiler[0].ucretHesapla(15) + " TL");
    }
}
