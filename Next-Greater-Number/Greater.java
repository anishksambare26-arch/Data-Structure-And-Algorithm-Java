import java.util.*;
public class Main {
    // Function to find the Next Greater Element for each array element
    public static int[] nextGreaterElement(int[] arr) {
        int n = arr.length;
        // Array to store the answers
        int[] ans = new int[n];
        // Stack to keep track of possible greater elements
        Stack<Integer> st = new Stack<>();
        // Traverse the array from right to left
        for (int i = n - 1; i >= 0; i--) {
            // Remove elements smaller than or equal to the current element
            // because they cannot be the Next Greater Element
            while (!st.isEmpty() && st.peek() <= arr[i]) {
                st.pop();
            }
            // If stack is empty, no greater element exists
            if (st.isEmpty()) {
                ans[i] = -1;
            } else {
                // Top element of stack is the Next Greater Element
                ans[i] = st.peek();
            }
            // Push current element into the stack
            // so it can be a possible greater element for next elements
            st.push(arr[i]);
        }
        // Return the array containing Next Greater Elements
        return ans;
    }
    public static void main(String[] args) {
        int[] arr = {4, 5, 2, 25};
        // Find and print Next Greater Elements
        int[] result = nextGreaterElement(arr);
        System.out.println(Arrays.toString(result));
        int[] arr2 = {13, 7, 6, 12};
        System.out.println(Arrays.toString(nextGreaterElement(arr2)));
    }
}
