import java.util.Scanner;

public class SplitWithoutBuiltin {

    // Method to find length without using length()
    public static int findLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (Exception e) {}
        return count;
    }

    // Count number of words
    public static int countWords(String str) {
        int len = findLength(str);
        int count = 1;

        for (int i = 0; i < len; i++) {
            if (str.charAt(i) == ' ') {
                count++;
            }
        }
        return count;
    }

    // Store space indexes
    public static int[] getSpaceIndexes(String str) {
        int len = findLength(str);
        int wordCount = countWords(str);

        int[] spaces = new int[wordCount - 1];
        int index = 0;

        for (int i = 0; i < len; i++) {
            if (str.charAt(i) == ' ') {
                spaces[index++] = i;
            }
        }

        return spaces;
    }

    // Create words manually
    public static String[] splitManually(String str) {
        int len = findLength(str);
        int wordCount = countWords(str);
        int[] spaces = getSpaceIndexes(str);

        String[] words = new String[wordCount];

        int start = 0;

        for (int i = 0; i < wordCount; i++) {
            int end;

            if (i == wordCount - 1) {
                end = len;
            } else {
                end = spaces[i];
            }

            String word = "";
            for (int j = start; j < end; j++) {
                word += str.charAt(j);
            }

            words[i] = word;
            start = end + 1;
        }

        return words;
    }

    // Compare two string arrays
    public static boolean compareArrays(String[] a1, String[] a2) {

        if (a1.length != a2.length) return false;

        for (int i = 0; i < a1.length; i++) {
            if (!a1[i].equals(a2[i])) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        String[] manual = splitManually(text);
        String[] builtIn = text.split(" ");

        System.out.println("\nManual Split:");
        for (String w : manual) System.out.println(w);

        System.out.println("\nBuilt-in Split:");
        for (String w : builtIn) System.out.println(w);

        boolean result = compareArrays(manual, builtIn);

        System.out.println("\nBoth results same? " + result);
    }
}