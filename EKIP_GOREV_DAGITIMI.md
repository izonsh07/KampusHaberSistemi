# Ekip Görev Dağılımı

Bu belge, EFC203 dönem projesindeki beş öğrencinin sorumluluklarını ve sunumda savunacakları modülleri açıkça belirtir.

| Öğrenci | Sorumlu Modül | Kod Kapsamı | Sunumda Savunulacak Konular |
|---|---|---|---|
| Öğrenci 1 | Kullanıcı Modeli ve Yetkiler | `src/model/user/*.java` | Kalıtım, soyutlama, kullanıcı rollerinin yetki sınırları |
| Öğrenci 2 | Haber ve Duyuru Modeli | `src/model/content/*.java` | İçerik hiyerarşisi, çok biçimlilik, fakülte ve kategori ilişkileri |
| Öğrenci 3 | Etkileşim, Bildirim ve Arayüzler | `src/model/interaction/*.java`, `src/interfaces/*.java` | Yorum/beğeni/kayıt, bildirim kanalları, interface kullanımı |
| Öğrenci 4 | Veri Saklama ve Özel Hatalar | `src/repository/*.java`, `src/exception/*.java` | ArrayList depolama, repository katmanı, özel exception tasarımı |
| Öğrenci 5 | Servisler, Dosya I/O ve Ana Menü | `src/service/*.java`, `src/util/*.java`, `src/app/*.java` | İş akışı, dosya raporu, yardımcı sınıflar ve konsol akışı |

## Görev İletişim Kuralları

1. Her öğrenci yalnızca kendi sorumlu paketindeki ana kodu açıklar.
2. Ortak değişiklikler için GitHub üzerinde ayrı branch veya Pull Request kullanılır.
3. Commit mesajı değiştirilen modülü belirtmelidir.
4. Birleşik kodun derlenmesi Üye 5 tarafından kontrol edilir.
5. Hata düzeltmeleri değişiklik yapan öğrenci ve ilgili modül sorumlusu tarafından birlikte doğrulanır.

## Önerilen Commit Formatı

```text
[Üye 1 - Kullanıcı] Kullanıcı rolleri güncellendi
[Üye 2 - İçerik] Kampüs haberi sınıfı eklendi
[Üye 3 - Etkileşim] Yorum ve bildirim sınıfları eklendi
[Üye 4 - Repository] Veri saklama katmanı eklendi
[Üye 5 - Uygulama] Konsol menüsü ve rapor akışı eklendi
```

## GitHub Hesabı

- **Üye 5:** [mohibullahmukhtar](https://github.com/mohibullahmukhtar)
