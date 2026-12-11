public class Main {

    public static void main(String[] args) {
        System.out.println("=== 1. Servis oluşturuluyor ===");
        TeknikServis servis = new TeknikServis(60, new YuzdeIndirim());
        System.out.println("Kapasite: " + servis.getKapasite()
                + ", strateji: " + servis.getIndirimPolitikasi());

        System.out.println();
        System.out.println("=== 2. Cihaz kabulü ===");
        Telefon telefon1 = new Telefon("TEL-001", "Samsung", 6.1);
        Telefon telefon2 = new Telefon("TEL-002", "Apple", 7);
        Laptop laptop1 = new Laptop("LAP-001", "Lenovo", 16);
        Laptop laptop2 = new Laptop("LAP-002", "Asus", 32);
        BeyazEsya camasir = new BeyazEsya("BEY-001", "Arçelik", 3);
        BeyazEsya buzdolabi = new BeyazEsya("BEY-002", "Bosch", 5);

        cihazKabulEt(servis, telefon1, 3, false);
        cihazKabulEt(servis, telefon2, 9, true);
        cihazKabulEt(servis, laptop1, 4, false);
        cihazKabulEt(servis, laptop2, 6, true);
        cihazKabulEt(servis, camasir, 2, false);
        cihazKabulEt(servis, buzdolabi, 5, false);
        System.out.println("Bekleyen cihaz sayısı: " + servis.bekleyenSayisi());
        
        System.out.println();
        System.out.println("=== 3. Telefon (EkranInc = 7) için 9 saatlik hesap ===");
        double normalUcret = telefon1.Hesapla(9);
        double ekUcretliUcret = telefon2.Hesapla(9);
        System.out.println("Ek ücret uygulandı mı (7 inç): " + telefon2.ekUcretVarMi());
        System.out.printf("EkranInc 6,1 telefon, 9 saat: %.2f TL%n", normalUcret);
        System.out.printf("EkranInc 7 telefon, 9 saat (ek ücretli): %.2f TL%n", ekUcretliUcret);
        System.out.printf("Ek ücret: %.2f TL%n", ekUcretliUcret - normalUcret);
        System.out.printf("İndirim sonrası (%s): %.2f TL%n",
                servis.getIndirimPolitikasi(), servis.UcretHesapla(telefon2, 9));
                
        System.out.println();
        System.out.println("=== 4. Kural ihlali denemesi ===");
        try {
            double ucret = servis.OnarimTamamla(telefon1.getId());
            System.out.printf("Onarım tamamlandı ve teslim edildi: %s, ücret: %.2f TL%n", telefon1, ucret);
            servis.CihazKabul(telefon1, 2, false);
            System.out.println("Bu satır görünmemeli");
        } catch (CihazTeslimEdildiException e) {
            System.out.println("Kural ihlali yakalandı: " + e.getMessage());
            System.out.println("İlgili cihaz id: " + e.getCihazId());
        } catch (OnayGerekliException e) {
            System.out.println("Onay gerekli: " + e.getMessage());
        }
        
        System.out.println();
        System.out.println("=== 5. İstisna tetikleme, program devam ediyor ===");
        try {
            servis.OnarimTamamla(telefon1.getId());
            System.out.println("Bu satır görünmemeli");
        } catch (CihazTeslimEdildiException e) {
            System.out.println("CihazTeslimEdildiException yakalandı: " + e.getMessage());
        }
        System.out.println("Program çökmeden devam ediyor. Bekleyen cihaz sayısı: " + servis.bekleyenSayisi());
        
        System.out.println();
        System.out.println("=== 6. Strateji değişimi: Laptop, 9 saat ===");
        String eskiStrateji = servis.getIndirimPolitikasi().toString();
        double eskiSonuc = servis.UcretHesapla(laptop1, 9);

        servis.setIndirimPolitikasi(new EsikUstuIndirim());
        String yeniStrateji = servis.getIndirimPolitikasi().toString();
        double yeniSonuc = servis.UcretHesapla(laptop1, 9);

        System.out.printf("%-38s | %s%n", eskiStrateji, yeniStrateji);
        System.out.printf("%-38s | %s%n",
                String.format("%.2f TL", eskiSonuc),
                String.format("%.2f TL", yeniSonuc));
        
        System.out.println();
        System.out.println("=== 7. Onarımları tamamlama ve kayıt listesi ===");
        try {
            double ucret1 = servis.OnarimTamamla(laptop1.getId());
            System.out.printf("Onarım tamamlandı: %s, ücret: %.2f TL%n", laptop1, ucret1);
            double ucret2 = servis.OnarimTamamla(camasir.getId());
            System.out.printf("Onarım tamamlandı: %s, ücret: %.2f TL%n", camasir, ucret2);
        } catch (CihazTeslimEdildiException e) {
            System.out.println("Beklenmeyen hata: " + e.getMessage());
        }

        System.out.println("Tüm kayıtlar:");
        for (ServisKaydi kayit : servis.kayitlariListele()) {
            System.out.println("  " + kayit);
        }
        System.out.printf("Toplam servis ücreti: %.2f TL%n", servis.toplamServisUcreti());
        
        System.out.println();
        System.out.println("=== 8. Ek görevler ===");
        System.out.println("-- Geri al (undo) --");
        System.out.println("Geri alınabilir işlem sayısı: " + servis.geriAlinabilirIslemSayisi());
        System.out.printf("Başlangıç: bekleyen=%d, toplam ücret=%.2f TL%n",
                servis.bekleyenSayisi(), servis.toplamServisUcreti());
        for (int i = 1; i <= 3; i++) {
            servis.SonIslemiGeriAl();
            System.out.printf("%d. geri alma sonrası: bekleyen=%d, toplam ücret=%.2f TL%n",
                    i, servis.bekleyenSayisi(), servis.toplamServisUcreti());
        }
        try {
            servis.SonIslemiGeriAl();
        } catch (IllegalStateException e) {
            System.out.println("4. geri alma reddedildi: " + e.getMessage());
        }
        
        System.out.println();
        System.out.println("-- Builder --");
        Telefon builderTelefon = new TelefonBuilder()
                .seriNo("TEL-003")
                .marka("Xiaomi")
                .ekranInc(6.5)
                .Build();
        System.out.println("Builder ile oluşturuldu: " + builderTelefon);

        Telefon markasiz = new TelefonBuilder()
                .seriNo("TEL-004")
                .ekranInc(5.5)
                .Build();
        System.out.println("İsteğe bağlı alan (marka) verilmedi: " + markasiz);

        try {
            new TelefonBuilder().seriNo("TEL-005").Build();
        } catch (IllegalStateException e) {
            System.out.println("Eksik zorunlu alan yakalandı: " + e.getMessage());
        }

        try {
            new TelefonBuilder().seriNo("TEL-006").ekranInc(9).Build();
        } catch (IllegalArgumentException e) {
            System.out.println("Geçersiz değer yakalandı: " + e.getMessage());
        }
    }

    private static void cihazKabulEt(TeknikServis servis, Cihaz cihaz, int saat, boolean onay) {
        try {
            servis.CihazKabul(cihaz, saat, onay);
            System.out.println("Kabul edildi: " + cihaz + " (" + saat + " saat)");
        } catch (CihazTeslimEdildiException | OnayGerekliException e) {
            System.out.println("Kabul edilemedi: " + e.getMessage());
        }
    }
}