import java.util.*;

public class Main {
    public static int longestValidParentheses(String s) {
        // Store indices of unmatched parentheses
        Stack<Integer> a = new Stack<>();
        a.push(-1);
        int b = 0;
        // Traverse the string
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                a.push(i);
            } else {
                a.pop();
                // Reset the base index if no matching '(' exists
                if (a.isEmpty()) {
                    a.push(i);
                }
                // Update the maximum valid substring length
                else {
                    b = Math.max(b, i - a.peek());
                }
            }
        }
        return b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(longestValidParentheses(s));
        sc.close();
    }
}