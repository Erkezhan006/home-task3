package SRP;

public class Main {
    public static void main(String[] args) {
        Order order = new Order("Laptop", 2, 1000);

        PriceCalculator calculator = new PriceCalculator();
        double total = calculator.calculateTotalPrice(order);
        System.out.println("Total price: " + total);

        PaymentProcessor paymentProcessor = new PaymentProcessor();
        paymentProcessor.processPayment("Credit Card");

        NotificationService notificationService = new NotificationService();
        notificationService.sendConfirmationEmail("user@example.com");
    }
}

