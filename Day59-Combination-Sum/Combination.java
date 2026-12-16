import java.util.*;
class Combination {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        backtrack(0, candidates, target, curr, ans);
        return ans;
    }
    void backtrack(int index, int[] candidates, int remain, List<Integer> curr, List<List<Integer>> ans) {
        // Base case 1: found a valid combination
        if (remain == 0) {
            ans.add(new ArrayList<>(curr));
            return;
        }
        // Base case 2: out of bounds or overshoot
        if (index == candidates.length || remain < 0) {
            return;
        }
        // Choice 1: Take candidates[index] - can take again, so index stays same
        curr.add(candidates[index]);
        backtrack(index, candidates, remain - candidates[index], curr, ans);
        curr.remove(curr.size() - 1); // backtrack
        // Choice 2: Skip candidates[index] - move to next
        backtrack(index + 1, candidates, remain, curr, ans);
    }

    public static void main(String[] args) {
        Combination c = new Combination();
        System.out.println(c.combinationSum(new int[]{2, 3, 6, 7}, 7));
    }
}
