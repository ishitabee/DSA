//Java code to convert infix expression to postfix following the BODMAS rule.
import java.util.*;

public class InfixToPostfix {

    static int priority(char ch) {

        if (ch == '+' || ch == '-')
            return 1;

        if (ch == '*' || ch == '/' || ch == '%')
            return 2;

        if (ch == '^')
            return 3;

        return 0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter infix expression (without spaces): ");
        String infix = sc.nextLine();

        java.util.Stack<Character> stack = new java.util.Stack<>();
        String postfix = "";

        for (int i = 0; i < infix.length(); i++) {

            char ch = infix.charAt(i);

            // If it is a letter or digit
            if (Character.isLetterOrDigit(ch)) {

                postfix = postfix + ch;
            }

            // If opening bracket
            else if (ch == '(') {

                stack.push(ch);
            }

            // If closing bracket
            else if (ch == ')') {

                while (!stack.isEmpty() && stack.peek() != '(') {

                    postfix = postfix + stack.pop();
                }

                if (!stack.isEmpty())
                    stack.pop();

                else {
                    System.out.println("Invalid expression");
                    return;
                }
            }

            // If it is a valid operator
            else if (ch == '+' || ch == '-' ||
                     ch == '*' || ch == '/' ||
                     ch == '%' || ch == '^') {

                while (!stack.isEmpty() &&
                       stack.peek() != '(' &&
                       priority(ch) <= priority(stack.peek())) {

                    postfix = postfix + stack.pop();
                }

                stack.push(ch);
            }

            // If anything unnecessary is used
            else {

                System.out.println("Invalid character: " + ch);
                return;
            }
        }

        // Pop remaining operators
        while (!stack.isEmpty()) {

            if (stack.peek() == '(') {
                System.out.println("Invalid expression");
                return;
            }

            postfix = postfix + stack.pop();
        }

        System.out.println("Postfix expression: " + postfix);

        sc.close();
    }
}
