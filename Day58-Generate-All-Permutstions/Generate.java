import java.util.*;
class Generate{
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        backtrack(nums, curr, used, ans);
        return ans;
    }
    void backtrack(int[] nums, List<Integer> curr, boolean[] used, List<List<Integer>> ans) {
        // Base case: permutation is complete
        if (curr.size() == nums.length) {
            ans.add(new ArrayList<>(curr));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue; // skip already used
            // Choice: take nums[i]
            used[i] = true;
            curr.add(nums[i]);
            backtrack(nums, curr, used, ans);
            // Backtrack: undo
            curr.remove(curr.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        Generate G = new Generate();
        System.out.println(G.permute(new int[]{1, 2, 3}));
    }
}
