public class BinaryTreeTest {
    public static void main(String[] args) {
        BinaryTree<Integer> tree = new BinaryTree<>();

        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);

        System.out.println("In-order: ");
        tree.inorder();

        System.out.println("Pre-order: ");
        tree.preorder();

        System.out.println("Post-order: ");
        tree.postorder();

        System.out.println("Delete 30: ");
        tree.delete(30);
        tree.inorder();

        System.out.println("Delete 50: ");
        tree.delete(50);
        tree.inorder();
    }
}