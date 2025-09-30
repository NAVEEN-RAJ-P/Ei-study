interface PaymentStrategy {
    void pay(double amount);
}

class CreditCardPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " with Credit Card");
    }
}

class PayPalPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " with PayPal");
    }
}

class PaymentContext {
    private PaymentStrategy strategy;
    public void setStrategy(PaymentStrategy s) { this.strategy = s; }
    public void pay(double amount) { strategy.pay(amount); }
}

public class StrategyExample {
    public static void main(String[] args) {
        PaymentContext ctx = new PaymentContext();
        ctx.setStrategy(new CreditCardPayment());
        ctx.pay(50.0);

        ctx.setStrategy(new PayPalPayment());
        ctx.pay(25.0);
    }
}
