// SRP Practice Exercise — starter code. Refactor this so each responsibility
// (data, calculation, printing, saving, emailing) lives in its own class.
// See README.md in this folder for the full task and requirements.


class Invoice {
    public final String customerName;
    public final double[] itemPrices;

    public Invoice(String customerName, double[] itemPrices){
        this.customerName = customerName;
        this.itemPrices = itemPrices;
    }
}

class Calculator{
    
    public double calculateTotal(double[] itemPrices){
        double total = 0;
        for (double price : itemPrices){
            total += price;
        }
        return total;
    }
}


class Printer{
    private final Calculator calculator;

    public Printer(Calculator calculator){
        this.calculator = calculator; 
    }

    public void printInvoice(Invoice invoice) {
        System.out.println("Invoice for: " + invoice.customerName);
        for (double price : invoice.itemPrices) {
            System.out.println(" - $" + price);
        }
        System.out.println("Total: $" + calculator.calculateTotal(invoice.itemPrices));
    }
}

class Storage{
    public void saveToFile(Invoice invoice, String filename) {
        System.out.println("Saving invoice to " + filename);
    }
}


class Mailer{
    public void emailInvoice(Invoice invoice, String emailAddress) {
        System.out.println("Emailing invoice to " + emailAddress);
    }
}


public class InvoiceApp {
    public static void main(String[] args) {
        Invoice invoice = new Invoice("Jane Doe", new double[] {19.99, 42.50, 5.00});
        Printer printer = new Printer(new Calculator());
        Storage storage = new Storage();
        Mailer mailer = new Mailer();

        printer.printInvoice(invoice);
        storage.saveToFile(invoice, "example.txt");
        mailer.emailInvoice(invoice, "example@gmail.com");
    }
}
