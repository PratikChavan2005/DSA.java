import java.util.Arrays;

public class ArrayReverse {

    // Reverses the array in place using two pointers.
    public static void reverse(int[] numbers) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int temp = numbers[left];
            numbers[left] = numbers[right];
            numbers[right] = temp;

            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Before: " + Arrays.toString(numbers));
        reverse(numbers);
        System.out.println("After:  " + Arrays.toString(numbers));
    }
}
