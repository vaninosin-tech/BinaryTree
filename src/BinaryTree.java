public class BinaryTree<T extends Comparable<T>> {
    private class Node {
        T data;
        Node left, right;
        Node(T data) { this.data = data; }
    }

    private Node root;

    public void insert(T data) {
        if (root == null) root = new Node(data);
        else insertRec(root, data);
    }

    private void insertRec(Node node, T data) {
        if (data.compareTo(node.data) < 0) {
            if (node.left == null) node.left = new Node(data);
            else insertRec(node.left, data);
        } else if (data.compareTo(node.data) > 0) {
            if (node.right == null) node.right = new Node(data);
            else insertRec(node.right, data);
        }
    }

    public void delete(T data) {
        root = deleteRec(root, data);
    }

    private Node deleteRec(Node node, T data) {
        if (node == null) return null;

        int cmp = data.compareTo(node.data);
        if (cmp < 0) node.left = deleteRec(node.left, data);
        else if (cmp > 0) node.right = deleteRec(node.right, data);
        else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            Node minNode = node.right;
            while (minNode.left != null) minNode = minNode.left;
            node.data = minNode.data;
            node.right = deleteRec(node.right, node.data);
        }
        return node;
    }

    public void inorder() {
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(Node node) {
        if (node == null) return;
        inorderRec(node.left);
        System.out.print(node.data + " ");
        inorderRec(node.right);
    }

    public void preorder() {
        preorderRec(root);
        System.out.println();
    }

    private void preorderRec(Node node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preorderRec(node.left);
        preorderRec(node.right);
    }

    public void postorder() {
        postorderRec(root);
        System.out.println();
    }

    private void postorderRec(Node node) {
        if (node == null) return;
        postorderRec(node.left);
        postorderRec(node.right);
        System.out.print(node.data + " ");
    }
}