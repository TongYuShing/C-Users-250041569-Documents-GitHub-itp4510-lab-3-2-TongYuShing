import java.util.Stack;
import java.util.Scanner;

public class EvaPostfix {

    // Method to evaluate a postfix expression
    public static int evaluatePostfix(String postfix) {
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < postfix.length(); i++) {
            char c = postfix.charAt(i);

            // If the character is a whitespace, skip it
            if (c == ' ') {
                continue;
            }

            // If the character is a digit, push it to the stack
            else if (Character.isDigit(c)) {
                int num = 0;
                // Handle multi-digit numbers
                while (Character.isDigit(c)) {
                    num = num * 10 + (int)(c - '0');
                    i++;
                    if (i < postfix.length()) {
                        c = postfix.charAt(i);
                    } else {
                        break;
                    }
                }
                i--; // Decrement i to correct the loop increment
                stack.push(num);
            }

            // If the character is an operator, pop two operands and apply the operator
            else {
                int val2 = stack.pop();
                int val1 = stack.pop();

                switch(c) {
                    case '+':
                        stack.push(val1 + val2);
                        break;
                    case '-':
                        stack.push(val1 - val2);
                        break;
                    case '*':
                        stack.push(val1 * val2);
                        break;
                    case '/':
                        stack.push(val1 / val2);
                        break;
                }
            }
        }

        // The final result is the only element left in the stack
        return stack.pop();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter postfix expression (use spaces to separate tokens):");
        String postfixExp = scanner.nextLine();
        scanner.close();

        int result = evaluatePostfix(postfixExp);
        System.out.println("Result: " + result);
    }
}