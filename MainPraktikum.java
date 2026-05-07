package Bab8;

public class MainPraktikum {
    public static void main(String[] args) {

        Invoice invoice1 = new Invoice("Beras", 2, 70000);
        Invoice invoice2 = new Invoice("Minyak", 3, 25000);
        Invoice invoice3 = new Invoice("Gula", 1, 18000);

        Invoice[] invoices = {invoice1, invoice2, invoice3};

        Employee employee = new Employee(101, "Muthya", 3000000, invoices);

        employee.displayEmployee();
    }
}
