# BMB203 Dönem Ödevi - Teknik Servis

- Ödev kodu: NYP-TSV-606015
- Öğrenci: Nur Selin Karataş
- Öğrenci no: 1250606015
- Dil: Java
- GitHub deposu: https://github.com/nurselinkaratas/BMB203-1250606015

## Nasıl derlenir ve çalıştırılır

Gereksinim: JDK 21 veya üstü (Java 25 ile denendi). Komutlar proje klasöründe (README.md'nin olduğu yer) çalıştırılır.

Windows (PowerShell):

```
javac -encoding UTF-8 -d out src\*.java
java -cp out Main
```

Linux / macOS:

```
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

Derleme çıktıları `out/` klasörüne yazılır, `.gitignore` sayesinde depoya girmez.

## UML Sınıf Diyagramı

![UML Sınıf Diyagramı](docs/uml.png)

## Main Senaryosu Konsol Çıktısı

Ekran görüntüleri: [1](docs/konsol-cikti-1.png), [2](docs/konsol-cikti-2.png)

```text
=== 1. Servis oluşturuluyor ===
Kapasite: 60, strateji: YuzdeIndirim(%20)

=== 2. Cihaz kabulü ===
Kabul edildi: Telefon{Cihaz{id=1, seriNo=TEL-001, marka=Samsung}, ekranInc=6.1} (3 saat)
Kabul edildi: Telefon{Cihaz{id=2, seriNo=TEL-002, marka=Apple}, ekranInc=7.0} (9 saat)
Kabul edildi: Laptop{Cihaz{id=3, seriNo=LAP-001, marka=Lenovo}, ramGb=16} (4 saat)
Kabul edildi: Laptop{Cihaz{id=4, seriNo=LAP-002, marka=Asus}, ramGb=32} (6 saat)
Kabul edildi: BeyazEsya{Cihaz{id=5, seriNo=BEY-001, marka=Arçelik}, enerjiSinifi=3} (2 saat)
Kabul edildi: BeyazEsya{Cihaz{id=6, seriNo=BEY-002, marka=Bosch}, enerjiSinifi=5} (5 saat)
Bekleyen cihaz sayısı: 6

=== 3. Telefon (EkranInc = 7) için 9 saatlik hesap ===
Ek ücret uygulandı mı (7 inç): true
EkranInc 6,1 telefon, 9 saat: 303,75 TL
EkranInc 7 telefon, 9 saat (ek ücretli): 364,50 TL
Ek ücret: 60,75 TL
İndirim sonrası (YuzdeIndirim(%20)): 291,60 TL

=== 4. Kural ihlali denemesi ===
Onarım tamamlandı ve teslim edildi: Telefon{Cihaz{id=1, seriNo=TEL-001, marka=Samsung}, ekranInc=6.1}, ücret: 81,00 TL
Kural ihlali yakalandı: Teslim edilmiş cihaza yeni işlem eklenemez. Cihaz id: 1
İlgili cihaz id: 1

=== 5. İstisna tetikleme, program devam ediyor ===
CihazTeslimEdildiException yakalandı: Teslim edilmiş cihaza yeni işlem eklenemez. Cihaz id: 1
Program çökmeden devam ediyor. Bekleyen cihaz sayısı: 5

=== 6. Strateji değişimi: Laptop, 9 saat ===
YuzdeIndirim(%20)                      | EsikUstuIndirim(1500 TL ustune %20)
405,00 TL                              | 506,25 TL

=== 7. Onarımları tamamlama ve kayıt listesi ===
Onarım tamamlandı: Laptop{Cihaz{id=3, seriNo=LAP-001, marka=Lenovo}, ramGb=16}, ücret: 225,00 TL
Onarım tamamlandı: BeyazEsya{Cihaz{id=5, seriNo=BEY-001, marka=Arçelik}, enerjiSinifi=3}, ücret: 67,50 TL
Tüm kayıtlar:
  Telefon{Cihaz{id=1, seriNo=TEL-001, marka=Samsung}, ekranInc=6.1}, tahminiSaat=3, teslimEdildi=true, servisUcreti=81.0
  Telefon{Cihaz{id=2, seriNo=TEL-002, marka=Apple}, ekranInc=7.0}, tahminiSaat=9, teslimEdildi=false, servisUcreti=0.0
  Laptop{Cihaz{id=3, seriNo=LAP-001, marka=Lenovo}, ramGb=16}, tahminiSaat=4, teslimEdildi=true, servisUcreti=225.0
  Laptop{Cihaz{id=4, seriNo=LAP-002, marka=Asus}, ramGb=32}, tahminiSaat=6, teslimEdildi=false, servisUcreti=0.0
  BeyazEsya{Cihaz{id=5, seriNo=BEY-001, marka=Arçelik}, enerjiSinifi=3}, tahminiSaat=2, teslimEdildi=true, servisUcreti=67.5
  BeyazEsya{Cihaz{id=6, seriNo=BEY-002, marka=Bosch}, enerjiSinifi=5}, tahminiSaat=5, teslimEdildi=false, servisUcreti=0.0
Toplam servis ücreti: 373,50 TL

=== 8. Ek görevler ===
-- Geri al (undo) --
Geri alınabilir işlem sayısı: 3
Başlangıç: bekleyen=3, toplam ücret=373,50 TL
1. geri alma sonrası: bekleyen=4, toplam ücret=306,00 TL
2. geri alma sonrası: bekleyen=5, toplam ücret=81,00 TL
3. geri alma sonrası: bekleyen=6, toplam ücret=0,00 TL
4. geri alma reddedildi: Geri alınacak işlem yok

-- Builder --
Builder ile oluşturuldu: Telefon{Cihaz{id=7, seriNo=TEL-003, marka=Xiaomi}, ekranInc=6.5}
İsteğe bağlı alan (marka) verilmedi: Telefon{Cihaz{id=8, seriNo=TEL-004, marka=Bilinmiyor}, ekranInc=5.5}
Eksik zorunlu alan yakalandı: Zorunlu alan eksik: ekranInc
Geçersiz değer yakalandı: Ekran inc 4-7 arasında olmalı: 9.0
```
## Tasarım Soruları

### 1. Neden abstract sınıf, neden interface kullandınız?

`Cihaz` sınıfını abstract yaptım çünkü Telefon, Laptop ve BeyazEsya'nın hepsinde Id, SeriNo, Marka gibi ortak verileri ve setter doğrulamaları gibi ortak kodları var. Ayrıca `Cihaz` tek başına bir cihaz türü olmadığı için doğrudan örneklenmesi de istenmez. Hesapla(saat) metodunu da her cihazın hesabı ve katsayısı farklı olduğu için abstract yaptım.

`IIndirimPolitikasi` ve `IIslem` interface'tir, çünkü bunlarda paylaşılan bir durum yoktur, sadece bir davranış sözleşmesi vardır. Farklı sınıflar aynı sözleşmeyi kendi yöntemiyle uygular.`TeknikServis` sınıfı da arka planda hangi indirimin kullanıldığını bilmeden sadece Uygula() çağırır. Bu sayede kodu değiştirmeden farklı indirimleri constructor ile verip kullanabiliyorum.

 ### 2. Sınıf değişmezlerini hangi noktalarda korudunuz?

 - Tüm alanları private tuttum ve erişimi getter/setter üzerinden sağladım. Boş seri no, geçersiz ekran boyutu, RAM veya enerji sınıfı gibi kontrolleri doğrudan setter içine yazdım. Constructor da bu setter'ları çağırdığı için nesne ilk oluşturulurken bile hatalı veri girilmesini önledim.
 - `Cihaz.id` alanını final yaptım ve static bir sayaçla her cihaza tekil bir id verdim, sonradan değiştirilemiyor.
 - `TeknikServis` içindeki kayıt listesini 
dışarıya doğrudan açmadım. `kayitlariListele()` metodu sadece okunabilen bir kopyasını döndürüyor. Listeye ekleme ya da silme işlemleri sadece servisin kendi metotları üzerinden yapılıyor.
- `CihazKabul` kısmında üç kuralı kontrol ettim. Teslim edilmiş cihaza tekrar işlem eklenmesine izin vermedim(`CihazTeslimEdildiException`), bekleyen cihaz sayısı kapasiteyi geçemiyor ve tahmini süre 5 saati aşarsa müşteri onayı olmadan devam etmiyor(`OnayGerekliException`).
- `ServisKaydi` sınıfındaki teslim durumu dışarıdan rastgele değiştirilemiyor, sadece `teslimEt` ve `teslimiGeriAl` metotlarıyla güncelleniyor.
- `TelefonBuilder.Build()` çağrıldığında zorunlu alanlardan biri eksikse hata fırlatarak eksik nesne oluşmasını önledim.

### 3. Yeni bir alt tür eklemek için hangi dosyalara dokunmak gerekir?

Yeni bir cihaz türü (örneğin Tablet) eklemek istersem sadece `Tablet.java` adında yeni bir dosya açmam yeterli oluyor. Bu sınıfı `Cihaz`'dan türetip kendi özel alanlarının kontrollerini ekliyorum ve `Hesapla` metodunu kendine göre override ediyorum. `Cihaz` ve `TeknikServis` değişmez, çünkü servis cihazlarla yalnızca `Cihaz` tipi üzerinden çalışır. Çalıştığını görmek için de `Main.java` içinde bir kullanım örneği ekliyorum.

## Yapay Zeka Kullanım Beyanı

- **Kullanılan araç:** Claude (Anthropic)
- **Kullanım amacı:** Java'yı ilk kez kullandığım için, ödevin gereksinimlerini adım adım anlamak, Java'daki sözdizimi farklarını öğrenmek ve ödevin kurallara uygun olduğundan emin olmak için kullandım.
- **Neler için kullandım:** 
  - Ödevin yapısını planlamak ve günlere bölmek için yardım aldım.
  - Sınıflar, istisnalar ve desen mantığını kontrol etmek için yardım aldım.
  - UML diyagramını Mermaid ile hazırlarken yardım aldım.
  
## Notlar

- Telefon için EkranInc geçerli aralığı 4-7 olarak verildiği için "EkranInc > 7" koşulu hiçbir zaman sağlanamaz. Main senaryosu EkranInc = 7 için ek ücretin uygulanmasını beklediğinden, ek ücret EkranInc >= 7 için uygulanmıştır.
- `TelefonBuilder`'da `marka` isteğe bağlıdır (varsayılan "Bilinmiyor"), `seriNo` ve `ekranInc` zorunludur.