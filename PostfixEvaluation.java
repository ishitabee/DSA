//Java code for showing how Postfix notations are evaluated through Stacks.
//Postfix notations are read from Left to Right.
//Time complexity for this is O(n^2).


import java.util.*;
import java.util.Stack;

public class PostfixEvaluation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();

        System.out.print("Enter postfix expression with spaces: ");
        String expression = sc.nextLine();

        String[] tokens = expression.split(" ");

        System.out.println("\n POSTFIX EVALUATION ");

        for (String token : tokens) {

            System.out.println("\nToken: " + token);

            // If token is a number
            if (Character.isDigit(token.charAt(0))) {

                int number = Integer.parseInt(token);

                stack.push(number);

                System.out.println("Push " + number);
            }

            // If token is an operator
            else {

                int b = stack.pop();
                int a = stack.pop();

                int result = 0;

                switch (token) {

                    case "+":
                        result = a + b;
                        break;

                    case "-":
                        result = a - b;
                        break;

                    case "*":
                        result = a * b;
                        break;

                    case "/":
                        result = a / b;
                        break;
                }

                System.out.println("Pop " + a + " and " + b);
                System.out.println(a + " " + token + " " + b + " = " + result);

                stack.push(result);

                System.out.println("Push " + result);
            }

            // Display stack visually
            System.out.println("Stack:");

            System.out.println("  |     |");

            for (int i = stack.size() - 1; i >= 0; i--) {
                System.out.println("  |  " + stack.get(i) + "  |");
            }

            System.out.println("  -------");
        }

        System.out.println("\nFinal Answer = " + stack.pop());

        sc.close();
    }
}
