//Java code for showing how Prefix notations are evaluated through Stacks.
//Prefix notations are read from Right to Left.
//Time complexity for this is O(n^2).


import java.util.*;

public class PrefixEvaluation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        java.util.Stack<Integer> stack = new java.util.Stack<>();

        System.out.print("Enter prefix expression with spaces: ");
        String expression = sc.nextLine();

        String[] tokens = expression.split(" ");

        System.out.println("\n PREFIX EVALUATION ");

        // Read from RIGHT to LEFT
        for (int i = tokens.length - 1; i >= 0; i--) {

            String token = tokens[i];

            System.out.println("\nToken: " + token);

            // If token is a number
            if (Character.isDigit(token.charAt(0))) {

                int number = Integer.parseInt(token);

                stack.push(number);

                System.out.println("Push " + number);
            }

            // If token is an operator
            else {

                int a = stack.pop();
                int b = stack.pop();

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

            // Display stack
            System.out.println("Stack:");

            System.out.println("  ------");

            for (int j = stack.size() - 1; j >= 0; j--) {
                System.out.println("  | " + stack.get(j) + " |");
            }

            System.out.println("  ------");
        }

        System.out.println("\nFinal Answer = " + stack.pop());

        sc.close();
    }
}
