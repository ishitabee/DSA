//This code finds the length of the longest substring that does not contain any repeated characters.
import java.util.*;

class SubstringNoRepetition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {
            String sub = "";

            for (int j = i; j < s.length(); j++) {
                char ch = s.charAt(j);

                if (sub.contains(String.valueOf(ch))) {
                    break;
                }

                sub = sub + ch;

                maxLength = Math.max(maxLength, sub.length());
            }
        }

        System.out.println("Length of longest substring without repeating characters: " + maxLength);
    }
}
