import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many Fibonacci terms should be printed? ");
        int count = scanner.nextInt();

        if (count <= 0) {
            System.out.println("Please enter a positive number.");
        } else {
            long first = 0;
            long second = 1;

            System.out.print("Fibonacci series: ");
            for (int i = 0; i < count; i++) {
                System.out.print(first);
                if (i < count - 1) {
                    System.out.print(" ");
                }

                long next = first + second;
                first = second;
                second = next;
            }
            System.out.println();
        }

        scanner.close();
    }
}
