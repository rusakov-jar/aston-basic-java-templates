package creational;

public class PizzaWithBuilder {
    final private String base;
    final private boolean cheese;
    final private boolean pepperoni;
    final private boolean sauce;

    public String getBase(){
        return this.base;
    }

    public boolean getCheese(){
        return this.cheese;
    }

    public boolean getPepperoni(){
        return this.pepperoni;
    }

    public boolean getSauce(){
        return this.sauce;
    }

    private PizzaWithBuilder(Builder bb){
        this.base = bb.base;
        this.cheese = bb.cheese;
        this.pepperoni = bb.pepperoni;
        this.sauce = bb.sauce;

    }

    public static class Builder {
        private String base;
        private boolean cheese;
        private boolean pepperoni;
        private boolean sauce;

        public Builder(String s){
            System.out.println("Готовим " + s + " тесто");
            this.base = s;
        }

        public Builder addPepperoni(boolean b){
            if(b){
                System.out.println("+Колбаса");
            }
            this.pepperoni = b;
            return this;
        }

        public Builder addCheese(boolean b){
            if(b){
                System.out.println("+сыр");
            }
            this.cheese = b;
            return this;
        }
        
        public Builder addSauce(boolean b){
            if(b){
                System.out.println("+соус");
            }
            this.sauce = b;
            return this;
        }

        public PizzaWithBuilder build(){
            return new PizzaWithBuilder(this);
        }

    }

    public static void main(String[] args){
        PizzaWithBuilder fristPizza = new PizzaWithBuilder.Builder("простое")
            .addPepperoni(true)
            .addCheese(true)
            .addSauce(false)
            .build();
        System.out.println(fristPizza.getBase());
    }
}

