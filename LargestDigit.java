import java.util.*;

public class LargestDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        int maxDigit = 0;

        while (number > 0) {
            int digit = number % 10;

            if (digit > maxDigit) {
                maxDigit = digit;
            }

            number = number / 10;
        }

        System.out.println("Largest digit: " + maxDigit);
    }
}
