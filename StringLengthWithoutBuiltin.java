import java.util.Scanner;

public class StringLengthWithoutBuiltin {

    // Method to find length using charAt() + exception
    public static int findLength(String str) {
        int count = 0;

        try {
            while (true) {
                str.charAt(count); // will throw exception at end
                count++;
            }
        } catch (Exception e) {
            // Exception means end of string
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.next();

        int manualLength = findLength(str);
        int builtInLength = str.length();

        System.out.println("Length using charAt(): " + manualLength);
        System.out.println("Length using built-in length(): " + builtInLength);
    }
}