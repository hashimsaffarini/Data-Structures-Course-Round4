package tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class MyTree {

    static boolean insertUnique(MyBST tree, int val) {
        if (tree.search(val)) return false;
        tree.insert(val);
        return true;
    }

    static int removeAll(MyBST tree, int val) {
        int count = 0;
        while (tree.search(val)) {
            tree.delete(val);
            count++;
        }

        return count;
    }

    static int getRange(MyBST tree) {
        if (tree.isEmpty()) return 0;

        return tree.max().getData() - tree.min().getData();
    }

    static void removeOutsideRange(MyBST tree, int low, int high) {
        while (!tree.isEmpty() && tree.min().getData() < low) {
            tree.delete(tree.min().getData());
        }

        while (!tree.isEmpty() && tree.max().getData() > high) {
            tree.delete(tree.max().getData());
        }
    }

    static void sortStack(Stack<Integer> s) {
        MyBST tree = new MyBST();
        while (!s.isEmpty()) {
            tree.insert(s.pop());
        }

        while (!tree.isEmpty()) {
            int val = tree.max().getData();
            s.push(val);
            tree.delete(val);
        }
    }

    static void sortQueue(Queue<Integer> q) {
        MyBST tree = new MyBST();
        while (!q.isEmpty()) {
            tree.insert(q.remove());
        }

        while (!tree.isEmpty()) {
            int val = tree.min().getData();
            q.offer(val);
            tree.delete(val);
        }
    }

    static ArrayList<Integer> findCommon(ArrayList<Integer> list, MyBST tree) {
        ArrayList<Integer> res = new ArrayList<>();
        for (int val : list) {
            if (tree.search(val)) {
                res.add(val);
            }
        }
        return res;
    }

    static void transferElements(MyBST source, MyBST target) {
        if (source.isEmpty()) return;
        int x = source.min().getData();
        target.insert(x);
        source.delete(x);
        transferElements(source, target);
    }

    static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    static int findGcd(MyBST tree) {
        Queue<Integer> q = new LinkedList<>();
        int res = 0;
        while (!tree.isEmpty()) {
            int x = tree.min().getData();
            tree.delete(x);
            res = gcd(res, x);
            q.add(x);
        }

        while (!q.isEmpty()) {
            tree.insert(q.remove());
        }
        return res;
    }

    static boolean isPrime(int x) {
        if (x < 2) return false;

        for (int i = 2; i <= x / i; i++) {
            if (x % i == 0) return false;
        }
        return true;
    }

    static int removePrimes(MyBST tree) {
        Queue<Integer> q = new LinkedList<>();
        int c = 0;

        while (!tree.isEmpty()) {
            int x = tree.min().getData();
            tree.delete(x);
            if (isPrime(x)) {
                c++;
            } else {
                q.add(x);
            }
        }
        while (!q.isEmpty()) {
            tree.insert(q.remove());
        }
        return c;
    }


    public static void main(String[] args) {

    }
}
