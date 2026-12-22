import java.util.*;
public class Palindrome {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        List<String> current = new ArrayList<>();
        backtrack(s, 0, current, result);
        return result;
    }
    private void backtrack(String s, int start, List<String> current, List<List<String>> result) {
        // Base case: reached end, found one valid partition
        if (start == s.length()) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int end = start; end < s.length(); end++) {
            if (isPalindrome(s, start, end)) {
                // Choose
                current.add(s.substring(start, end + 1));
                // Explore
                backtrack(s, end + 1, current, result);
                // Un-choose / Backtrack
                current.remove(current.size() - 1);
            }
        }
    }
    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public static void main(String[] args) {
        Palindrome sol = new Palindrome();
        String s = "aab";
        List<List<String>> ans = sol.partition(s);
        System.out.println(ans);
        // Output: [[a, a, b], [aa, b]]
    }
}
