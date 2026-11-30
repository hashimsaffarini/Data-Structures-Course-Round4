package tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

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

    static boolean searchBT(Node root, int key) {
        if (root == null) {
            return false;
        } else if (root.val == key) {
            return true;
        }
        return searchBT(root.left, key) || searchBT(root.right, key);
    }

    static int maxBST(Node root) {
        Node curr = root;
        while (curr.right != null) {
            curr = curr.right;
        }
        return curr.val;
    }

    static int maxBT(Node root) {
        if (root == null) {
            return Integer.MIN_VALUE;
        }
        return Math.max(root.val, Math.max(maxBT(root.left), maxBT(root.right)));
    }

    static boolean isSymmetric(Node root) {
        return isMirror(root.left, root.right);
    }

    static boolean isMirror(Node a, Node b) {
        if (a == null || b == null) {
            return a == b;
        }
        if (a.val != b.val) {
            return false;
        }
        return isMirror(a.left, b.right) && isMirror(a.right, b.left);
    }

    static boolean isSameTree(Node a, Node b) {
        if (a == null || b == null) {
            return a == b;
        }
        if (a.val != b.val) {
            return false;
        }
        return isMirror(a.left, b.left) && isMirror(a.right, b.right);
    }

    static List<List<Integer>> levelOrder(Node root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) {
            return res;
        }
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            int size = q.size();
            List<Integer> list = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                Node curr = q.poll();
                list.add(curr.val);
                if (curr.left != null) {
                    q.offer(curr.left);
                }
                if (curr.right != null) {
                    q.offer(curr.right);
                }
            }
            res.add(list);
        }
        return res;
    }

    List<Integer> rightView(Node root) {
        List<Integer> res = new ArrayList<>();
        rightViewHelper(root, 0, res);
        return res;
    }

    void rightViewHelper(Node root, int level, List<Integer> list) {
        if (root == null) return;
        if (level == list.size()) {
            list.add(root.val);
        }
        rightViewHelper(root.right, level + 1, list);
        rightViewHelper(root.left, level + 1, list);
    }


}
