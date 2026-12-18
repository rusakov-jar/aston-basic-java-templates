package structural;

public class Adapter {
    public static class LegacyPrinter{
        public void printOld(String string){
            System.out.println(string + ".Напечатано старым принтером");
        }
    }

    interface ModernPrinter{
        void printNew(String message);
    }
    public static class MyAdapter implements ModernPrinter{
        LegacyPrinter printer;

        MyAdapter(LegacyPrinter lp){
            printer = lp;
        }
        @Override
        public void printNew(String message){
            printer.printOld(message);    
        }
    }

    public static void main(String[] args){
        ModernPrinter printer = new MyAdapter(new LegacyPrinter());
        printer.printNew("null");
    }
}
