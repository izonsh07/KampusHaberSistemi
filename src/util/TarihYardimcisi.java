package util;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class TarihYardimcisi {
    public static LocalDate oku(String metin) {
        if (metin == null || metin.isBlank()) throw new IllegalArgumentException("Tarih boş olamaz.");
        try { return LocalDate.parse(metin.trim()); } catch (DateTimeParseException e) { throw new IllegalArgumentException("Tarih yyyy-AA-gg biçiminde olmalıdır."); }
    }
}
