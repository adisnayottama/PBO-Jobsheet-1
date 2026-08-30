package TugasPrakt1;

public class TV {
    private String merk;
    private int volume;

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public void naikkanVolume(int tambahan) {
        this.volume += tambahan;
    }

    public void cetakInformasi() {
        System.out.println("Merk TV       : " + merk);
        System.out.println("Volume        : " + volume);
    }
}