import java.util.*;
class Generate {
    public List<String>  generateParenthesis(int n) {
        List<String>  ans = new ArrayList<>();
        backtrack("",0, 0, n, ans);
        return ans;
    } 
    void backtrack(String curr, int open, int close, int n, List<String> ans) {
         // Base case: string is complete
        if (curr.length() == 2 * n) {
            ans.add(curr);
            return;
        }

        // Choice 1  Add '(' if we still have open left
        if (open < n) {
            backtrack(curr + "(", open + 1, close, n, ans);
        }

        // Choice 2: Add ')' only if close < open
        if (close < open) {
            backtrack(curr + ")",open, close + 1,n ,ans);
        }
    }
    public static void main(String[] args) {
        Generate g= new Generate();
        System.out.println(g.generateParenthesis(3));
    }
}
