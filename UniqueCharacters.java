import java.util.Scanner;

public class UniqueCharacters {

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

    // Method to find unique characters
    public static char[] findUniqueChars(String str) {

        int len = findLength(str);

        // Temporary array (max possible size)
        char[] temp = new char[len];
        int index = 0;

        for (int i = 0; i < len; i++) {

            char current = str.charAt(i);
            boolean isUnique = true;

            // Check with previous characters
            for (int j = 0; j < i; j++) {
                if (current == str.charAt(j)) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                temp[index++] = current;
            }
        }

        // Create final array of exact size
        char[] result = new char[index];

        for (int i = 0; i < index; i++) {
            result[i] = temp[i];
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.next();

        char[] uniqueChars = findUniqueChars(text);

        System.out.println("Unique characters are:");
        for (char c : uniqueChars) {
            System.out.print(c + " ");
        }
    }
}