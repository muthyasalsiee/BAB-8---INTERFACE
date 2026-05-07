package Bab8;

public class Employee implements Payable {

    private int registrationNumber;
    private String name;
    private int salaryPerMonth;
    private Invoice[] invoices;

    public Employee(int registrationNumber, String name, int salaryPerMonth, Invoice[] invoices) {
        this.registrationNumber = registrationNumber;
        this.name = name;
        this.salaryPerMonth = salaryPerMonth;
        this.invoices = invoices;
    }

    public int getTotalBelanja() {
        int total = 0;

        for (Invoice invoice : invoices) {
            total += invoice.getPayableAmount();
        }

        return total;
    }

    @Override
    public int getPayableAmount() {
        return salaryPerMonth - getTotalBelanja();
    }

    public void displayEmployee() {

        System.out.println("Nomor Registrasi : " + registrationNumber);
        System.out.println("Nama Karyawan    : " + name);
        System.out.println("Gaji Per Bulan   : Rp" + salaryPerMonth);

        System.out.println("\nDaftar Belanja:");

        for (Invoice invoice : invoices) {
            System.out.println("Produk : " + invoice.getProductName());
            System.out.println("Jumlah : " + invoice.getQuantity());
            System.out.println("Harga  : Rp" + invoice.getPricePerItem());
            System.out.println("Total  : Rp" + invoice.getPayableAmount());
            System.out.println();
        }

        System.out.println("Total Belanja : Rp" + getTotalBelanja());
        System.out.println("Gaji Setelah Dipotong : Rp" + getPayableAmount());
    }
}
