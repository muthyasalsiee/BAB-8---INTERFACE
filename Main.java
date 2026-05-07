package Bab8;

public class Main {
    public static void main(String[] args) {

        Manusia m = new Manusia("Muthya", 19);

        m.tampilkanNama();
        m.tampilkanUmur();
        m.makan();
        m.berjalan();
        m.bersuara();

        System.out.println("---");

        Hewan h = new Hewan();

        h.tampilkanNama();
        h.tampilkanUmur();
        h.makan();
        h.berjalan();
        h.bersuara();

        System.out.println("---");

        Burung burung = new Burung();

        burung.makan();
        burung.berjalan();
        burung.bersuara();
        burung.terbang();
    }
}