import java.util.ArrayList;
import java.util.List;

public class SubsequenceGenerator {

    // Generates all subsequences by choosing to include or exclude each element.
    public static void generate(
            int index,
            int[] numbers,
            List<Integer> current,
            List<List<Integer>> result) {

        // Base case: every index has been considered.
        if (index == numbers.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Choice 1: include the current element.
        current.add(numbers[index]);
        generate(index + 1, numbers, current, result);

        // Backtrack: undo the include choice before exploring the other branch.
        current.remove(current.size() - 1);

        // Choice 2: exclude the current element.
        generate(index + 1, numbers, current, result);
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3};
        List<List<Integer>> result = new ArrayList<>();

        generate(0, numbers, new ArrayList<>(), result);

        System.out.println("All subsequences:");
        for (List<Integer> subsequence : result) {
            System.out.println(subsequence);
        }
    }
}
