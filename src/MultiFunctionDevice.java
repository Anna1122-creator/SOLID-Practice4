public class MultiFunctionDevice implements IPrinter, IScanner, IFax {

    @Override
    public void print() {
        System.out.println("Пристрій друкує документ");
    }

    @Override
    public void scan() {
        System.out.println("Пристрій сканує документ");
    }

    @Override
    public void fax() {
        System.out.println("Пристрій надсилає факс");
    }
}