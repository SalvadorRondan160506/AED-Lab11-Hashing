package hashopen;

public class HashO<T> {
    private MyLinkedList<T>[] table;
    private int size;

    @SuppressWarnings("unchecked")
    public HashO(int size) {
        this.size = size;
        table = (MyLinkedList<T>[]) new MyLinkedList[size];

        for (int i = 0; i < size; i++) {
            table[i] = new MyLinkedList<>();
        }
    }

    private int hash(int key) {
        return Math.abs(key) % size;
    }

    public void insert(Register<T> reg) {
        int pos = hash(reg.getKey());
        table[pos].insert(reg);
        System.out.println("Insertado " + reg + " en indice " + pos);
    }

    public Register<T> search(int key) {
        int pos = hash(key);
        return table[pos].search(key);
    }

    public void delete(int key) {
        int pos = hash(key);
        table[pos].delete(key);
        System.out.println("Eliminado: " + key);
    }

    public void printTable() {
        System.out.println("\nTABLA HASH ABIERTA");

        for (int i = 0; i < size; i++) {
            System.out.print(i + " -> ");
            table[i].printList();
        }
    }
}