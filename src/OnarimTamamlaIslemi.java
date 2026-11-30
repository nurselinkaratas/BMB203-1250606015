public class OnarimTamamlaIslemi implements IIslem {
    private final TeknikServis servis;
    private final int cihazId;
    private double ucret;

    public OnarimTamamlaIslemi(TeknikServis servis, int cihazId) {
        if (servis == null)
            throw new IllegalArgumentException("Servis boş olamaz");
        this.servis = servis;
        this.cihazId = cihazId;
    }

    public double getUcret() { return ucret; }

    @Override
    public void Uygula() throws CihazTeslimEdildiException {
        this.ucret = servis.onarimiBitir(cihazId);
    }

    @Override
    public void GeriAl() {
        servis.onarimiGeriAl(cihazId);
        this.ucret = 0;
    }

    @Override
    public String toString() {
        return "OnarimTamamlaIslemi(cihazId=" + cihazId + ")";
    }
}