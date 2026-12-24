import java.util.*;
class Tree {
    int val;
    Tree left, right;
    Tree(int val) { this.val = val; }
}
class Main {
    static void inorder(Tree root, List<Integer> ans) {
        if (root == null) return;
        inorder(root.left, ans);  // Left
        ans.add(root.val);        // Root
        inorder(root.right, ans); // Right
    }
    public static void main(String[] args) {
        Tree root = new Tree(1);
        root.right = new Tree(2);
        root.right.left = new Tree(3);
        List<Integer> ans = new ArrayList<>();
        inorder(root, ans);
        System.out.println("Recursive: " + ans);
    }
}
