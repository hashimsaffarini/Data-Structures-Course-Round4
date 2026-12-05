package tree;

import java.util.Queue;
import java.util.LinkedList;

public class MyBST {

    public static class Node {

        private Node left;
        private Node right;
        private Integer data;

        public Node(Integer data) {
            this.data = data;
        }

        public Node getLeft() {
            return left;
        }

        public void setLeft(Node left) {
            this.left = left;
        }

        public Node getRight() {
            return right;
        }

        public void setRight(Node right) {
            this.right = right;
        }

        public Integer getData() {
            return data;
        }

        public void setData(Integer data) {
            this.data = data;
        }
    }

    private Node root;

    // 1. Insert
    public void insert(Integer value) {
        if (root == null) {
            root = new Node(value);
        } else {
            Node curr = root;

            while (true) {
                if (value < curr.getData()) {
                    if (curr.getLeft() == null) {
                        curr.setLeft(new Node(value));
                        break;
                    } else {
                        curr = curr.getLeft();
                    }
                } else {
                    if (curr.getRight() == null) {
                        curr.setRight(new Node(value));
                        break;
                    } else {
                        curr = curr.getRight();
                    }
                }
            }
        }
    }

    // 2. Search
    public boolean search(Integer x) {
        return search(root, x);
    }

    private boolean search(Node curr, Integer x) {
        if (curr == null) {
            return false;
        } else if (x < curr.getData()) {
            return search(curr.getLeft(), x);
        } else if (x > curr.getData()) {
            return search(curr.getRight(), x);
        } else {
            return true;
        }
    }

    // 3. Inorder
    public void inorder() {
        inorder(root);
    }

    private void inorder(Node root) {
        if (root != null) {
            inorder(root.getLeft());
            System.out.print(root.getData() + " ");
            inorder(root.getRight());
        }
    }

    // 4. Postorder
    public void postorder() {
        postorder(root);
    }

    private void postorder(Node root) {
        if (root != null) {
            postorder(root.getLeft());
            postorder(root.getRight());
            System.out.print(root.getData() + " ");
        }
    }

    // 5. Preorder
    public void preorder() {
        preorder(root);
    }

    private void preorder(Node root) {
        if (root != null) {
            System.out.print(root.getData() + " ");
            preorder(root.getLeft());
            preorder(root.getRight());
        }
    }

    // 6. Minimum
    public Node min() {
        if (root == null)
            return null;

        return min(root);
    }

    private Node min(Node curr) {
        if (curr.getLeft() == null) {
            return curr;
        } else {
            return min(curr.getLeft());
        }
    }

    // 7. Maximum
    public Node max() {
        if (root == null)
            return null;

        return max(root);
    }

    private Node max(Node curr) {
        if (curr.getRight() == null) {
            return curr;
        } else {
            return max(curr.getRight());
        }
    }

    // 8. Breadth First Search
    public void bfs() {
        if (root == null)
            return;

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            Node temp = q.remove();

            if (temp.getLeft() != null) {
                q.add(temp.getLeft());
            }

            if (temp.getRight() != null) {
                q.add(temp.getRight());
            }

            System.out.print(temp.getData() + " ");
        }
    }

    // 9. Delete
    public Node delete(Integer x) {
        root = delete(root, x);
        return root;
    }

    private Node delete(Node curr, Integer x) {
        if (curr == null) {
            return null;
        }

        if (x < curr.getData()) {
            curr.setLeft(delete(curr.getLeft(), x));
        } else if (x > curr.getData()) {
            curr.setRight(delete(curr.getRight(), x));
        } else {
            if (curr.getLeft() == null) {
                return curr.getRight();
            }

            if (curr.getRight() == null) {
                return curr.getLeft();
            }

            curr.setData(min(curr.getRight()).getData());

            curr.setRight(
                    delete(curr.getRight(), curr.getData())
            );
        }

        return curr;
    }

    // 10. Is Empty
    public boolean isEmpty() {
        return root == null;
    }
}

