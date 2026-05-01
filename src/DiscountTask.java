@FunctionalInterface
interface DiscountCalculator {
    double calculate(double price);
}

public class DiscountTask {
    public static void main(String[] args) {
        DiscountCalculator tenPercent = price -> price - (price * 0.10);
        DiscountCalculator twentyFivePercent = price -> price - (price * 0.25);

        double price = 100;

        // ===== TODO 4 =====
        System.out.println("Final price after 10% discount: " + tenPercent.calculate(price));

        // ===== TODO 5 =====
        System.out.println("Final price after 25% discount: " + twentyFivePercent.calculate(price));
    }
}