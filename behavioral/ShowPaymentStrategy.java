package behavioral;

public class ShowPaymentStrategy {
    interface PaymentStrategy{
        public void pay(double amount);
    }

    public static class CardPayment implements PaymentStrategy{
        @Override
        public void pay(double amount){
            System.out.println("Оплачено " + amount + "$ картой.");
        }
    }

    public static class CashPayment implements PaymentStrategy{
        @Override
        public void pay(double amount){
            System.out.println("Оплачено " + amount + "$ наличными. ");
        }
    }

    public static class Store{
        private PaymentStrategy transactionStrategy;
        Store(PaymentStrategy strategy){
            this.transactionStrategy = strategy;
        }
        public void doTransaction(double amount){
            transactionStrategy.pay(amount);
        }
    }
    public static  void main(String[] args){
        Store cashStore = new Store(new CashPayment());
        Store cardStore = new Store(new CardPayment());
        cashStore.doTransaction(19.99);
        cardStore.doTransaction(29.99);
    }
    
}
