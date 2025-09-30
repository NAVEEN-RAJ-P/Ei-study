interface Beverage {
    String getDescription();
    double cost();
}

class SimpleCoffee implements Beverage {
    public String getDescription() { return "Coffee"; }
    public double cost() { return 2.0; }
}

abstract class AddOnDecorator implements Beverage {
    protected final Beverage base;
    AddOnDecorator(Beverage b) { this.base = b; }
}

class Milk extends AddOnDecorator {
    Milk(Beverage b) { super(b); }
    public String getDescription() { return base.getDescription() + " + Milk"; }
    public double cost() { return base.cost() + 0.5; }
}

class Sugar extends AddOnDecorator {
    Sugar(Beverage b) { super(b); }
    public String getDescription() { return base.getDescription() + " + Sugar"; }
    public double cost() { return base.cost() + 0.2; }
}

public class DecoratorExample {
    public static void main(String[] args) {
        Beverage coffee = new SimpleCoffee();
        coffee = new Milk(coffee);
        coffee = new Sugar(coffee);

        System.out.println(coffee.getDescription() + " costs $" + coffee.cost());
    }
}
