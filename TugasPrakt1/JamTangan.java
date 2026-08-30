package TugasPrakt1;

public class JamTangan extends Jam {
    private String bahanStrap;
    private boolean antiAir;

    public void setBahanStrap(String bahan) {
        this.bahanStrap = bahan;
    }

    public void setAntiAir() {
        this.antiAir = true;
    }

    @Override
    public void cetakInformasi() {
        super.cetakInformasi(); // Memanggil method dari Jam
        System.out.println("Bahan Strap   : " + bahanStrap);
        System.out.println("Anti Air      : " + (antiAir ? "Ya" : "Tidak"));
    }
}