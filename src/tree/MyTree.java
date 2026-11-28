package tree;

public class MyTree {
    public static void main(String[] args) {
        BST t = new BST();
        t.add(5);
        t.add(10);
        t.add(20);

        System.out.println(t.count());
    }
}
