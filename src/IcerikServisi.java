import java.util.ArrayList;

// Haber ekleme ve arama işlemleri
public class IcerikServisi {

    private GirisServisi giris;
    private ArrayList<String> basliklar = new ArrayList<>();
    private ArrayList<String> durumlar = new ArrayList<>();

    public IcerikServisi(GirisServisi giris) {
        this.giris = giris;
    }

    public void ekle(String baslik) {
        if (giris.getAktifRol().equals("Ogrenci")) {
            System.out.println("Öğrenci haber ekleyemez!");
            return;
        }
        basliklar.add(baslik);
        durumlar.add("ONAY_BEKLIYOR");
    }

    // Kelime ile ara
    public void ara(String kelime) {
        for (String b : basliklar) {
            if (b.contains(kelime)) System.out.println("Bulundu: " + b);
        }
    }

    // Numara ile ara (Overloading)
    public void ara(int no) {
        System.out.println("Bulundu: " + basliklar.get(no));
    }

    public ArrayList<String> getBasliklar() {
        return basliklar;
    }

    public ArrayList<String> getDurumlar() {
        return durumlar;
    }
}
