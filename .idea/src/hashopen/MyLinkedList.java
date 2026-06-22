package hashopen;

public class MyLinkedList<T> {
    private Node<T> head;

    public void insert(Register<T> reg) {
        Node<T> newNode = new Node<>(reg);

        if (head == null) {
            head = newNode;
            return;
        }

        Node<T> current = head;

        while (current != null) {
            if (current.data.getKey() == reg.getKey()) {
                System.out.println("Clave repetida: " + reg.getKey());
                return;
            }

            if (current.next == null) {
                break;
            }

            current = current.next;
        }

        current.next = newNode;
    }

    public Register<T> search(int key) {
        Node<T> current = head;

        while (current != null) {
            if (current.data.getKey() == key) {
                return current.data;
            }

            current = current.next;
        }

        return null;
    }

    public void delete(int key) {
        if (head == null) {
            return;
        }

        if (head.data.getKey() == key) {
            head = head.next;
            return;
        }

        Node<T> current = head;

        while (current.next != null) {
            if (current.next.data.getKey() == key) {
                current.next = current.next.next;
                return;
            }

            current = current.next;
        }
    }

    public void printList() {
        Node<T> current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }
}