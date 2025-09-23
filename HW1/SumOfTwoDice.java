import java.util.Random;

public class SumOfTwoDice {
    public static void main(String[] args) {
        Random rand = new Random();
        int a = 1 + rand.nextInt(5);
        int b = 1 + rand.nextInt(5);
        System.out.println(a + " " + b );
        System.out.println("Sum: " + (a+b));
    }
}
