class Node {
    int data;
    Node left, right;
    Node(int data) {
        this.data = data;
    }
}

class Main {
    static boolean isIdentical(Node root1, Node root2) {
        if (root1 == null && root2 == null) return true;
        if (root1 == null || root2 == null) return false;
        if (root1.data != root2.data) return false;
        return isIdentical(root1.left, root2.left)
            && isIdentical(root1.right, root2.right);
    }

    public static void main(String[] args) {
        Node a = new Node(1);
        a.left = new Node(2);
        a.right = new Node(3);

        Node b = new Node(1);
        b.left = new Node(2);
        b.right = new Node(3);

        System.out.println(isIdentical(a, b)); 
    }
}
