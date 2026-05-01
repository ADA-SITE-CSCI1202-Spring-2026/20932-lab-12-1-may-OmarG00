@FunctionalInterface
interface DiscountCalculator {
    double calculate(double price);
}
 
public class Q3 {
    public static void main(String[] args) {
 
        DiscountCalculator ten = price -> price * 0.90;
 
        DiscountCalculator twentyFive = price -> price * 0.75;
 
        double price = 100;
 
        System.out.println("Final price after 10% discount: " + ten.calculate(price));
 
        System.out.println("Final price after 25% discount: " + twentyFive.calculate(price));
    }
}