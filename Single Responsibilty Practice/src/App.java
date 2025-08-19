public class App {
    public static void main(String[] args) throws Exception {
        InvoiceProcessor invoiceProcessor = new InvoiceProcessor();
        invoiceProcessor.print();
        invoiceProcessor.calculate();   
        invoiceProcessor.save();
        System.out.println("Invoice processing completed.");
    }
}
