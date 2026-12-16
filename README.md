# Kampüs Haber ve Duyuru Yönetim Sistemi

TOPKAPI ÜNİVERSİTESİ Bilgisayar Mühendisliği Bölümü EFC203 Nesne Tabanlı Programlama dönem projesi için geliştirilen Java konsol uygulamasıdır.

## Özellikler

- Beş kullanıcı rolü: öğrenci, akademisyen, kulüp başkanı, editör ve admin
- Kampüs haberi, etkinlik duyurusu ve acil duyuru türleri
- İçerik oluşturma, arama, yorumlama, onaylama ve yayımlama akışı
- Beğeni ve kaydedilen içerik modeli
- E-posta ve uygulama bildirimleri
- Özel istisna sınıfları ve bellek içi repository katmanı
- `rapor.txt` metin dosyasına rapor çıktısı

## Proje Paketleri

- `model.user`: kullanıcı ve roller
- `model.content`: içerik ve içerik türleri
- `model.interaction`: yorum, beğeni, kayıt ve bildirimler
- `interfaces`: yayınlama, arama ve bildirim arayüzleri
- `repository`: in-memory veri saklama
- `exception`: özel hata sınıfları
- `service`: iş akışı servisleri
- `util`: dosya işlemleri, girdi ve tarih yardımcıları
- `app`: konsol menüsü ve ana uygulama

## Derleme ve Çalıştırma

Windows PowerShell:

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem src -Recurse -Filter *.java | ForEach-Object FullName)
java -cp out app.KampusHaberApp
```

Uygulama örnek kullanıcı ID'lerini açılışta gösterir: 1 Öğrenci, 2 Akademisyen, 3 Kulüp Başkanı, 4 Editör, 5 Admin.

## Ekip Görevleri

Proje beş öğrenciye göre ayrıştırılmıştır:

1. Öğrenci 1: Kullanıcı modelleri ve roller
2. Öğrenci 2: İçerik ve duyuru modelleri
3. Öğrenci 3: Etkileşim, bildirimler ve interface'ler
4. Öğrenci 4: Repository'ler ve özel hata sınıfları
5. Öğrenci 5: Servisler, dosya işlemleri ve konsol uygulaması

Detaylı görev, rapor ve liderlik dağılımı için [EKIP_GOREV_DAGITIMI.md](EKIP_GOREV_DAGITIMI.md) dosyasına bakınız.

## Katkıda Bulunanlar

Katkıda bulunan ekip üyelerinin GitHub profilleri ve pull request bağlantıları için [CONTRIBUTORS.md](CONTRIBUTORS.md) dosyasına bakınız.