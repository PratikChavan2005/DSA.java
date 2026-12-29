import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeatingCharacter {

    // Returns the first character that occurs exactly once.
    // Returns '\\0' if every character repeats.
    public static char findFirstNonRepeating(String text) {
        Map<Character, Integer> frequency = new LinkedHashMap<>();

        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            frequency.put(current, frequency.getOrDefault(current, 0) + 1);
        }

        // LinkedHashMap preserves the order in which characters were inserted.
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            if (frequency.get(current) == 1) {
                return current;
            }
        }

        return '\\0';
    }

    public static void main(String[] args) {
        String input = "swiss";
        char answer = findFirstNonRepeating(input);

        if (answer == '\\0') {
            System.out.println("No non-repeating character found.");
        } else {
            System.out.println("First non-repeating character: " + answer);
        }
    }
}
