package tree;

public class BST {

    class Node {
        int val;
        Node left;
        Node right;

        Node(int val) {
            this.val = val;
        }
    }

    private Node root;

    private Node add(Node root, int val) {
        if (root == null) {
            root = new Node(val);
            return root;
        }
        if (val > root.val) {
            root.right = add(root.right, val);
        } else if (val < root.val) {
            root.left = add(root.left, val);
        }
        return root;
    }

    void add(int val) {
        root = add(root, val);
    }

    private int count(Node root) {
        if (root == null) {
            return 0;
        }
        return 1 + count(root.left) + count(root.right);
    }

    int count() {
        return count(root);
    }

    private int sum(Node root) {
        if (root == null) {
            return 0;
        }
        return root.val + sum(root.left) + sum(root.right);
    }


    int sum() {
        return sum(root);
    }

    boolean isLeaf(Node root) {
        return root.left == null && root.right == null;
    }

    private int countLeafs(Node root) {
        if (root == null) {
            return 0;
        } else if (isLeaf(root)) {
            return 1;
        }
        return countLeafs(root.left) + countLeafs(root.right);
    }

    int countLeafs() {
        return countLeafs(root);
    }

    private boolean searchBST(Node root, int key) {
        if (root == null) {
            return false;
        } else if (root.val > key) {
            return searchBST(root.left, key);
        } else if (root.val < key) {
            return searchBST(root.right, key);
        }
        return true;
    }


    boolean searchBST(int key) {
        return searchBST(root, key);
    }
}
