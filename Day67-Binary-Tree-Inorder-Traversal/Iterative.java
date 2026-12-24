import java.util.*;
class Tree2 {
    int val;
    Tree2 left, right;
    Tree2(int val) { this.val = val; }
}
class Main {
    public static void main(String[] args) {
        Tree2 root = new Tree2(1);
        root.right = new Tree2(2);
        root.right.left = new Tree2(3);
        List<Integer> ans = new ArrayList<>();
        Stack<Tree2> stack = new Stack<>();
        Tree2 curr = root;
        while (curr != null || !stack.isEmpty()) {
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }
            curr = stack.pop();
            ans.add(curr.val);
            curr = curr.right;
        }
        System.out.println("Iterative: " + ans);
    }
}
