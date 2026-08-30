package TugasPrakt1;

public class JamDinding extends Jam {
    private int ukuranDiameter;
    private boolean adaBandul;

    public void setUkuran(int diameter) {
        this.ukuranDiameter = diameter;
    }

    public void pasangBandul() {
        this.adaBandul = true;
    }

    @Override
    public void cetakInformasi() {
        super.cetakInformasi();
        System.out.println("Diameter      : " + ukuranDiameter + " cm");
        System.out.println("Terdapat Bandul: " + (adaBandul ? "Ya" : "Tidak"));
    }
}