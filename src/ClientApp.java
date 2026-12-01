public class ClientApp {
    public static void main(String[] args) {

        DotMatrixPrinter legacyPrinter = new DotMatrixPrinter();


        Printer modernPrinter = new PrinterAdapter(legacyPrinter);

        modernPrinter.print();
    }
}