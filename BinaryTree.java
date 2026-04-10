class Node<E> {
    E data;
    Node<E> left, right;

    public Node(E data) {
        this.data = data;
    }
}

public class BinaryTree<E extends Comparable<E>> {
    private Node<E> root;

    public void insert(E value) {
        root = insertRec(root, value);
    }

    private Node<E> insertRec(Node<E> node, E value) {
        if (node == null) return new Node<>(value);

        if (value.compareTo(node.data) < 0)
            node.left = insertRec(node.left, value);
        else
            node.right = insertRec(node.right, value);

        return node;
    }

    public E search(E value) {
        return searchRec(root, value);
    }

    private E searchRec(Node<E> node, E value) {
        if (node == null) return null;

        if (value.compareTo(node.data) == 0)
            return node.data;

        if (value.compareTo(node.data) < 0)
            return searchRec(node.left, value);
        else
            return searchRec(node.right, value);
    }
}