package app;

import java.util.Scanner;

public class KonsolMenu {
    private final Scanner scanner;

    public KonsolMenu() { this.scanner = new Scanner(System.in); }
    public KonsolMenu(Scanner scanner) { this.scanner = scanner; }

    public void baslik(String metin) { System.out.println("\n=== " + metin + " ==="); }
    public void satir(String metin) { System.out.println(metin); }
    public String oku(String mesaj) { System.out.print(mesaj); return scanner.nextLine(); }
    public int secimOku(String mesaj) { try { return Integer.parseInt(oku(mesaj).trim()); } catch (NumberFormatException e) { return -1; } }
}
