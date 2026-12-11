# BMB203 Dönem Ödevi - Teknik Servis

- Ödev kodu: NYP-TSV-606015
- Öğrenci: Nur Selin Karataş
- Öğrenci no: 1250606015
- Dil: Java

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

## Notlar

- Telefon için EkranInc geçerli aralığı 4-7 olarak verildiği için "EkranInc > 7" koşulu hiçbir zaman sağlanamaz. Main senaryosu EkranInc = 7 için ek ücretin uygulanmasını beklediğinden, ek ücret EkranInc >= 7 için uygulanmıştır.