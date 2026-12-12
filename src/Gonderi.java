
public abstract class Gonderi {

    private final String takipNo;
    private String gonderen;
    private String alici;
    private double agirlikKg;

    public Gonderi(String takipNo, String gonderen, String alici, double agirlikKg) {

        if (takipNo == null || !takipNo.startsWith("KG") || takipNo.length() != 8) {
            throw new IllegalArgumentException("Takip numarasi KG ile baslamali ve 8 karakter olmalidir.");
        }

        if (gonderen == null || gonderen.isBlank()) {
            throw new IllegalArgumentException("Gonderen bos olamaz.");
        }

        if (alici == null || alici.isBlank()) {
            throw new IllegalArgumentException("Alici bos olamaz.");
        }

        if (agirlikKg <= 0 || agirlikKg > 50) {
            throw new IllegalArgumentException("Agirlik 0'dan buyuk ve en fazla 50 kg olmalidir.");
        }

        this.takipNo = takipNo;
        this.gonderen = gonderen;
        this.alici = alici;
        this.agirlikKg = agirlikKg;
    }

    public String getTakipNo() {
        return takipNo;
    }

    public String getGonderen() {
        return gonderen;
    }

    public String getAlici() {
        return alici;
    }

    public double getAgirlikKg() {
        return agirlikKg;
    }

    public abstract double ucretHesapla();

    public abstract int teslimGunu();

    protected double agirlikUcreti(double kgBasinaUcret) {
        return agirlikKg * kgBasinaUcret;
    }

    public double ucretHesapla(double indirimYuzdesi) {

        if (indirimYuzdesi < 0 || indirimYuzdesi > 50) {
            throw new IllegalArgumentException("Indirim 0 ile 50 arasinda olmalidir.");
        }

        return ucretHesapla() * (1 - indirimYuzdesi / 100);
    }

    @Override
    public String toString() {
        return "Takip No: " + takipNo +
                ", Gonderen: " + gonderen +
                ", Alici: " + alici +
                ", Agirlik: " + agirlikKg + " kg";
    }

    public final void etiketYazdir() {
        System.out.println("--------------------------------");
        System.out.println("       KARGO GONDERI ETIKETI");
        System.out.println("--------------------------------");
        System.out.println("Takip No: " + takipNo);
        System.out.println("Alici: " + alici);
        System.out.println("Ucret: " + ucretHesapla() + " TL");
        System.out.println("Teslim Gunu: " + teslimGunu());
        System.out.println("--------------------------------");
    }
}

