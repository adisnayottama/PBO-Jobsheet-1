package TugasPrakt1;

public class Jendela {
    private String bahan;
    private boolean statusTerbuka;

    public void setBahan(String bahan) {
        this.bahan = bahan;
    }

    public void bukaJendela() {
        this.statusTerbuka = true;
    }

    public void cetakInformasi() {
        System.out.println("Bahan Jendela : " + bahan);
        System.out.println("Status Jendela: " + (statusTerbuka ? "Terbuka" : "Tertutup"));
    }
}