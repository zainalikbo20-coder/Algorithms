public class PrinterAdapter implements Printer {
    private DotMatrixPrinter legacyPrinter;

    public PrinterAdapter(DotMatrixPrinter legacyPrinter) {
        this.legacyPrinter = legacyPrinter;
    }

    @Override
    public void print() {
        legacyPrinter.oldPrint();
    }
}