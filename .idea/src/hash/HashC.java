package hash;

public class HashC<T> {

    private static final int EMPTY = 0;
    private static final int OCCUPIED = 1;
    private static final int DELETED = 2;

    private static class Element<E> {
        Register<E> register;
        int status;

        Element() {
            register = null;
            status = EMPTY;
        }
    }

    private Element<T>[] table;
    private int size;

    @SuppressWarnings("unchecked")
    public HashC(int size) {
        this.size = size;
        table = (Element<T>[]) new Element[size];

        for (int i = 0; i < size; i++) {
            table[i] = new Element<>();
        }
    }

    private int hash(int key) {
        return Math.abs(key) % size;
    }

    public void insert(Register<T> reg) {
        int pos = hash(reg.getKey());
        int start = pos;

        do {
            if (table[pos].status == EMPTY || table[pos].status == DELETED) {
                table[pos].register = reg;
                table[pos].status = OCCUPIED;
                System.out.println("Insertado " + reg + " en posicion " + pos);
                return;
            }

            if (table[pos].register.getKey() == reg.getKey()) {
                System.out.println("Clave repetida: " + reg.getKey());
                return;
            }

            pos = (pos + 1) % size;

        } while (pos != start);

        System.out.println("Tabla llena");
    }

    public Register<T> search(int key) {
        int pos = hash(key);
        int start = pos;

        do {
            if (table[pos].status == EMPTY) {
                return null;
            }

            if (table[pos].status == OCCUPIED &&
                    table[pos].register.getKey() == key) {
                return table[pos].register;
            }

            pos = (pos + 1) % size;

        } while (pos != start);

        return null;
    }

    public void delete(int key) {
        int pos = hash(key);
        int start = pos;

        do {
            if (table[pos].status == EMPTY) {
                System.out.println("No encontrado: " + key);
                return;
            }

            if (table[pos].status == OCCUPIED &&
                    table[pos].register.getKey() == key) {
                table[pos].register = null;
                table[pos].status = DELETED;
                System.out.println("Eliminado logicamente: " + key);
                return;
            }

            pos = (pos + 1) % size;

        } while (pos != start);

        System.out.println("No encontrado: " + key);
    }

    public void printTable() {
        System.out.println("\nTABLA HASH CERRADA");

        for (int i = 0; i < size; i++) {
            System.out.print(i + " -> ");

            if (table[i].status == EMPTY) {
                System.out.println("EMPTY");
            } else if (table[i].status == DELETED) {
                System.out.println("DELETED");
            } else {
                System.out.println(table[i].register);
            }
        }
    }
}