public class LongestCommonPrefix {

    public static String findPrefix(String[] words) {
        if (words == null || words.length == 0) {
            return "";
        }

        String prefix = words[0];

        for (int i = 1; i < words.length; i++) {
            while (!words[i].startsWith(prefix)) {
                if (prefix.isEmpty()) {
                    return "";
                }

                // Remove the last character and check again.
                prefix = prefix.substring(0, prefix.length() - 1);
            }
        }

        return prefix;
    }

    public static void main(String[] args) {
        String[] words = {"flower", "flow", "flight"};

        System.out.println("Longest common prefix: " + findPrefix(words));
    }
}
