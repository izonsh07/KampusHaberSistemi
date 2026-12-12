package exception;

/** [YER TUTUCU - 4. Öğrenci] Tüm özel hataların üst sınıfı. */
public class KampusException extends Exception {
    public KampusException(String mesaj) { super(mesaj); }
}
