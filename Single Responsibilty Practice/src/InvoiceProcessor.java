public class InvoiceProcessor {
    // This is Facade Design Pattern implementation
    // This class is responsible for coordinating the invoice processing tasks
    private InvoicePrinter invoicePrinter;
    private InvoiceCalculator invoiceCalculator;    
    private InvoiceSaver invoiceSaver;
    public InvoiceProcessor() {
        this.invoicePrinter = new InvoicePrinter();
        this.invoiceCalculator = new InvoiceCalculator();
        this.invoiceSaver = new InvoiceSaver();
    }
    public void print(){
        invoicePrinter.printInvoiceDetails();
    }
    public void calculate(){
        invoiceCalculator.calculateTotalAmount();
    }
    public void save(){
        invoiceSaver.saveInvoice();
    }
}
