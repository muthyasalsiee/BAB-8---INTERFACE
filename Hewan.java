package Bab8;

public class Hewan implements MakhlukHidup, Identitas {

    @Override
    public void makan() {
        System.out.println("Makan pakai tangan dan mulut");
    }

    @Override
    public void berjalan() {
        System.out.println("Jalan pakai 4 kaki");
    }

    @Override
    public void bersuara() {
        System.out.println("Suaranya tidak jelas");
    }

    @Override
    public void tampilkanNama() {
        System.out.println("Nama hewan: Kucing");
    }

    @Override
    public void tampilkanUmur() {
        System.out.println("Umur hewan: 2 tahun");
    }
}