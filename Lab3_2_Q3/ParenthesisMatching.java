import java.util.*;

public class ParenthesisMatching {
    public static void main(String [ ] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Expression? ");
        String exp = keyboard.nextLine();

        if (parenthesisMatching(exp)) 
            System.out.println("Parenthesis matched");
        else
            System.out.println("Parenthesis not matched");
    }

    public static boolean parenthesisMatching(String exp) {
        Stack stack = new ArrayStack(10);
        for (int i = 0; i < 10; i++) {
            char c = exp.charAt(i);

            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } 

            else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty())
                    return false;

                char top = (char) stack.pop();
                
                if ((c == ')' && top != '(') ||
                (c == ']' && top != '[') ||
                (c == '}' && top != '{')) {
                    return false;
                }
            }
        }
        
        return stack.isEmpty();
    }
}