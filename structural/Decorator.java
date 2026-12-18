package structural;


public class Decorator {
    interface Coffee{
        double getCost();
        String getDescription();
    }

    public static class Espresso implements Coffee{
        @Override
        public double getCost(){
            return 100;
        }
        @Override
        public String getDescription(){
            return "Стандартный эспрессо";
        }
    }
    
    abstract static class CoffeeDecorator implements Coffee{
        protected Coffee innerCoffee;
        public CoffeeDecorator(Coffee coffee){
            this.innerCoffee = coffee;
        }
    }

    public static class MilkDecorator extends CoffeeDecorator{
        public MilkDecorator(Coffee coffee){
            super(coffee);
        }
        @Override
        public double getCost(){
            return this.innerCoffee.getCost() + 0.65;
        }
        @Override
        public String getDescription(){
            return innerCoffee.getDescription() + " с молоком";
        }
    }

    public static class SugarDecorator extends CoffeeDecorator{
        public SugarDecorator(Coffee coffee){
            super(coffee);
        }
        @Override
        public double getCost(){
            return this.innerCoffee.getCost() + 0.4;
        }
        @Override
        public String getDescription(){
            return innerCoffee.getDescription() + " с сахаром";
        }
    }

    public static void main(String[] args){
        Coffee c1 = new Espresso();
        Coffee c2 = new SugarDecorator(new MilkDecorator(new Espresso()));
        System.out.println(c1.getCost() + " " + c1.getDescription());
        System.out.println(c2.getCost() + " " + c2.getDescription());
    }
}
