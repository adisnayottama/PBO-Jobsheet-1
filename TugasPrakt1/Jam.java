package TugasPrakt1;

public class Jam {
    private String merk;
    private String jenisMesin;

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public void setJenisMesin(String jenis) {
        this.jenisMesin = jenis;
    }

    public void cetakInformasi() {
        System.out.println("Merk Jam      : " + merk);
        System.out.println("Jenis Mesin   : " + jenisMesin);
    }
}