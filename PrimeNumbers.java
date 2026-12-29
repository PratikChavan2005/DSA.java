import java.util.Scanner;

public class PrimeNumbers {

    // A number is prime if it has exactly two factors: 1 and itself.
    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }

        // Checking up to sqrt(number) is sufficient.
        for (int i = 2; i <= number / i; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void printPrimes(int limit) {
        for (int number = 2; number <= limit; number++) {
            if (isPrime(number)) {
                System.out.print(number + " ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Print prime numbers up to: ");
        int limit = scanner.nextInt();

        printPrimes(limit);
        scanner.close();
    }
}
