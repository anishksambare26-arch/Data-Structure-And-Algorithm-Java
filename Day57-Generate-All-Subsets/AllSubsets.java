import java.util.*;
public class AllSubsets {

    // This is the main backtracking function
    static void backtrack(int[] nums, int index, List<Integer> current, List<List<Integer>> result) {
        
        // STEP 1: Add whatever is in 'current' to answer
        result.add(new ArrayList<>(current));
        // STEP 2: Try to add every remaining number one by one
        for (int i = index; i < nums.length; i++) {
            // CHOICE 1: TAKE this number
            // Add nums[i] to current subset
            current.add(nums[i]); 
            // This will explore all subsets starting with current
            backtrack(nums, i + 1, current, result);
            // CHOICE 2: SKIP this number (BACKTRACK)
            // Remove last added number to go back to previous state
            current.remove(current.size() - 1); 
        }
    }
    // This function starts the process
    static List<List<Integer>> subsets(int[] nums) {
        // result will store all subsets
        List<List<Integer>> result = new ArrayList<>();
        // Start backtracking from index 0 with empty current list
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }
    public static void main(String[] args) {
        // Test array
        int[] nums = {1, 2, 3};
        // Print all subsets
        System.out.println(subsets(nums));
        // Output: [[], [1], [1, 2], [1, 2, 3], [1, 3], [2], [2, 3], [3]]
    }
}
