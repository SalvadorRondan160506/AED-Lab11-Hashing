package hashopen;

public class Node<T> {
    Register<T> data;
    Node<T> next;

    public Node(Register<T> data) {
        this.data = data;
        this.next = null;
    }
}