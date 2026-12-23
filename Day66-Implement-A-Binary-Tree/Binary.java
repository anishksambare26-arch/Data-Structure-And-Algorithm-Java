import java.util.*;
public class Binary {
    static class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data = data;
        }
    }
    Node root;
    public void insert(int data) {
        Node newNode = new Node(data);
        if (root == null) {
            root = newNode;
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node curr = q.poll();
            if (curr.left == null) {
                curr.left = newNode;
                return;
            } else {
                q.add(curr.left);
            }
            if (curr.right == null) {
                curr.right = newNode;
                return;
            } else {
                q.add(curr.right);
            }
        }
    }
    public void inorder(Node node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }
    public void preorder(Node node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }
    public void postorder(Node node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }
    public static void main(String[] args) {
        Binary tree = new Binary();
        tree.insert(1);
        tree.insert(2);
        tree.insert(3);
        tree.insert(4);
        tree.insert(5);
        System.out.print("Inorder: ");
        tree.inorder(tree.root);
        System.out.println();
        System.out.print("Preorder: ");
        tree.preorder(tree.root);
        System.out.println();
        System.out.print("Postorder: ");
        tree.postorder(tree.root);
        System.out.println();
    }
}
