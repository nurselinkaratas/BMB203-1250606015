public class CihazKabulIslemi implements IIslem {
    private final TeknikServis servis;
    private final Cihaz cihaz;
    private final int tahminiSaat;
    private final boolean musteriOnayi;

    public CihazKabulIslemi(TeknikServis servis, Cihaz cihaz, int tahminiSaat, boolean musteriOnayi) {
        if (servis == null || cihaz == null)
            throw new IllegalArgumentException("Servis ve cihaz boş olamaz");
        this.servis = servis;
        this.cihaz = cihaz;
        this.tahminiSaat = tahminiSaat;
        this.musteriOnayi = musteriOnayi;
    }

    @Override
    public void Uygula() throws CihazTeslimEdildiException, OnayGerekliException {
        servis.kabulEt(cihaz, tahminiSaat, musteriOnayi);
    }

    @Override
    public void GeriAl() {
        servis.kayitCikar(cihaz.getId());
    }

    @Override
    public String toString() {
        return "CihazKabulIslemi(cihazId=" + cihaz.getId() + ")";
    }
}