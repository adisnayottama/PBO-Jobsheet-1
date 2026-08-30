package TugasPrakt1;

public class ObjekRumah {
    public static void main(String[] args) {
     
        System.out.println("=== OBJEK JENDELA ===");
        Jendela jendelaDepan = new Jendela();
        jendelaDepan.setBahan("Kayu Jati");
        jendelaDepan.bukaJendela();
        jendelaDepan.cetakInformasi();
        System.out.println();

        System.out.println("=== OBJEK TV ===");
        TV tvKeluarga = new TV();
        tvKeluarga.setMerk("Samsung");
        tvKeluarga.naikkanVolume(15);
        tvKeluarga.cetakInformasi();
        System.out.println(); 

        System.out.println("=== OBJEK JAM DINDING ===");
        JamDinding jamDinding1 = new JamDinding();
        jamDinding1.setMerk("Seiko");
        jamDinding1.setJenisMesin("Analog");
        jamDinding1.setUkuran(30);
        jamDinding1.pasangBandul();
        jamDinding1.cetakInformasi();
        System.out.println();

        JamDinding jamDinding2 = new JamDinding();
        jamDinding2.setMerk("Citizen");
        jamDinding2.setJenisMesin("Digital");
        jamDinding2.setUkuran(25);
        jamDinding2.cetakInformasi();
        System.out.println();

        System.out.println("=== OBJEK JAM TANGAN ===");
        JamTangan jamTangan1 = new JamTangan();
        jamTangan1.setMerk("Casio G-Shock");
        jamTangan1.setJenisMesin("Digital");
        jamTangan1.setBahanStrap("Karet");
        jamTangan1.setAntiAir();
        jamTangan1.cetakInformasi();
        System.out.println();

        JamTangan jamTangan2 = new JamTangan();
        jamTangan2.setMerk("Rolex");
        jamTangan2.setJenisMesin("Automatic");
        jamTangan2.setBahanStrap("Rantai Stainless");
        jamTangan2.setAntiAir();
        jamTangan2.cetakInformasi();
    }
}