package ISP;

public class Main {
    public static void main(String[] args) {
        Printer printer = new BasicPrinter();
        printer.print("Hello world!");

        AllInOnePrinter aio = new AllInOnePrinter();
        aio.scan("Document");
        aio.fax("Contract");
    }
}