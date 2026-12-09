import java.util.*;
public class Evaluate {
    public static int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                int b = st.pop(); // second number - IMPORTANT order
                int a = st.pop(); // first number
                if (token.equals("+")) st.push(a + b);
                else if (token.equals("-")) st.push(a - b);
                else if (token.equals("*")) st.push(a * b);
                else if (token.equals("/")) st.push(a / b);
            } else {
                st.push(Integer.parseInt(token)); // number
            }
        }
        return st.pop();
    }
    public static void main(String[] args) {
        String[] tokens = {"2", "1", "+", "3", "*"};
        System.out.println(evalRPN(tokens)); // Output: 9
        String[] tokens2 = {"4", "13", "5", "/", "+"};
        System.out.println(evalRPN(tokens2)); // Output: 6
    }
}
