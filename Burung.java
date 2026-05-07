package Bab8;

public class Burung implements MakhlukHidup {

    @Override
    public void makan() {
        System.out.println("Burung makan biji-bijian");
    }

    @Override
    public void berjalan() {
        System.out.println("Burung berjalan dengan dua kaki kecil");
    }

    @Override
    public void bersuara() {
        System.out.println("Burung berkicau");
    }

    public void terbang() {
        System.out.println("Burung dapat terbang");
    }
}
