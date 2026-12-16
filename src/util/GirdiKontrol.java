package util;

import exception.BosAlanException;

public class GirdiKontrol {
    public static String zorunluMetin(String deger, String alanAdi) throws BosAlanException {
        if (deger == null || deger.isBlank()) throw new BosAlanException(alanAdi + " boş olamaz.");
        return deger.trim();
    }
    public static int pozitifSayi(String deger, String alanAdi) throws BosAlanException {
        try { int sayi = Integer.parseInt(zorunluMetin(deger, alanAdi)); if (sayi <= 0) throw new NumberFormatException(); return sayi; }
        catch (NumberFormatException e) { throw new BosAlanException(alanAdi + " pozitif sayı olmalıdır."); }
    }
}
