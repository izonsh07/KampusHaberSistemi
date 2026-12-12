import java.util.ArrayList;

// Kullanıcı kayıt ve giriş işlemleri
public class GirisServisi {

    private ArrayList<String> kullanicilar = new ArrayList<>();
    private ArrayList<String> roller = new ArrayList<>();
    private String aktifRol; // giriş yapan kişinin rolü

    public void kayitOl(String ad, String rol) {
        kullanicilar.add(ad);
        roller.add(rol);
    }

    public void girisYap(String ad) {
        int i = kullanicilar.indexOf(ad);
        aktifRol = roller.get(i);
        System.out.println("Giriş: " + ad + " (" + aktifRol + ")");
    }

    public String getAktifRol() {
        return aktifRol;
    }

    // ============ PROGRAM BURADAN BAŞLAR ============
    public static void main(String[] args) {
        GirisServisi giris = new GirisServisi();
        IcerikServisi icerik = new IcerikServisi(giris);
        OnayServisi onay = new OnayServisi(giris, icerik);
        DosyaYoneticisi dosya = new DosyaYoneticisi();
        RaporServisi rapor = new RaporServisi(icerik, dosya);

        giris.kayitOl("zeynep", "Editor");
        giris.kayitOl("ali", "Ogrenci");

        // Editör haber ekler ve onaylar
        giris.girisYap("zeynep");
        icerik.ekle("Yapay Zeka Semineri");
        onay.onayla(0);

        // Öğrenci arar ve haber eklemeye çalışır
        giris.girisYap("ali");
        icerik.ara("Seminer");
        icerik.ekle("Deneme");

        // Rapor
        rapor.raporuKaydet();
        System.out.println(dosya.oku("rapor.txt"));
    }
}
