//Java code for converting an Infix expression to Postfix expression.

import java.util.*;

public class InfixToPostfix {

    static int priority(char ch) {

        if (ch == '+' || ch == '-')
            return 1;

        if (ch == '*' || ch == '/')
            return 2;

        if (ch == '^')
            return 3;

        return 0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter infix expression: ");
        String infix = sc.nextLine();

        java.util.Stack<Character> stack = new java.util.Stack<>();
        String postfix = "";

        for (int i = 0; i < infix.length(); i++) {

            char ch = infix.charAt(i);

            // If it is an operand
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

                stack.pop(); // Remove '('
            }

            // If it is an operator
            else {

                while (!stack.isEmpty() &&
                       priority(ch) <= priority(stack.peek())) {

                    postfix = postfix + stack.pop();
                }

                stack.push(ch);
            }
        }

        // Pop remaining operators
        while (!stack.isEmpty()) {
            postfix = postfix + stack.pop();
        }

        System.out.println("Postfix expression: " + postfix);

        sc.close();
    }
}