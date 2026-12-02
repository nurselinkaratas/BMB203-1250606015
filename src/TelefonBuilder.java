public class TelefonBuilder {
    private String seriNo;
    private String marka = "Bilinmiyor";
    private Double ekranInc;

    public TelefonBuilder seriNo(String seriNo) {
        this.seriNo = seriNo;
        return this;
    }

    public TelefonBuilder marka(String marka) {
        this.marka = marka;
        return this;
    }

    public TelefonBuilder ekranInc(double ekranInc) {
        this.ekranInc = ekranInc;
        return this;
    }

    public Telefon Build() {
        if (seriNo == null || seriNo.isBlank())
            throw new IllegalStateException("Zorunlu alan eksik: seriNo");
        if (ekranInc == null)
            throw new IllegalStateException("Zorunlu alan eksik: ekranInc");
        return new Telefon(seriNo, marka, ekranInc);
    }
}