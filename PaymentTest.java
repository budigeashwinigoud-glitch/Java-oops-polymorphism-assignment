class Payment {
    protected double amount;

    public void process_payment(double amount) {
        this.amount = amount;
        System.out.println("Processing generic payment of $" + amount);
    }

    public void get_payment_details() {
        System.out.println("Payment Method: Generic | Amount: $" + amount);
    }
}

class CreditCardPayment extends Payment {
    String card_number;

    public CreditCardPayment(String card_number) {
        this.card_number = card_number;
    }

    @Override
    public void process_payment(double amount) {
        this.amount = amount;
        System.out.println("Processing credit card payment of $" + amount + " using card " + card_number);
    }

    @Override
    public void get_payment_details() {
        System.out.println("Payment Method: Credit Card | Card Number: " + card_number + " | Amount: $" + amount);
    }
}

class PayPalPayment extends Payment {
    String email_address;

    public PayPalPayment(String email_address) {
        this.email_address = email_address;
    }

    @Override
    public void process_payment(double amount) {
        this.amount = amount;
        System.out.println("Processing PayPal payment of $" + amount + " for account " + email_address);
    }

    @Override
    public void get_payment_details() {
        System.out.println("Payment Method: PayPal | Email: " + email_address + " | Amount: $" + amount);
    }
}

public class PaymentTest {
    public static void main(String[] args) {
       
        System.out.println("--- Direct Subclass Instances ---");
        CreditCardPayment ccPayment = new CreditCardPayment("4532-XXXX-XXXX-8891");
        ccPayment.process_payment(120.50);
        ccPayment.get_payment_details();

        PayPalPayment ppPayment = new PayPalPayment("user@example.com");
        ppPayment.process_payment(75.00);
        ppPayment.get_payment_details();

        
        System.out.println("\n--- Polymorphic Base Class References ---");
        Payment polyPayment1 = new CreditCardPayment("5412-XXXX-XXXX-3340");
        polyPayment1.process_payment(250.00);
        polyPayment1.get_payment_details();

        Payment polyPayment2 = new PayPalPayment("ashwini@example.com");
        polyPayment2.process_payment(49.99);
        polyPayment2.get_payment_details();
    }
}