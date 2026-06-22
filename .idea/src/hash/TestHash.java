package hash;

public class TestHash {
    public static void main(String[] args) {

        HashC<String> table = new HashC<>(11);

        table.insert(new Register<>(34, "Jesus"));
        table.insert(new Register<>(3, "Salvador"));
        table.insert(new Register<>(7, "Rondan"));
        table.insert(new Register<>(30, "Medina"));
        table.insert(new Register<>(11, "Allison"));
        table.insert(new Register<>(8, "Antonella"));
        table.insert(new Register<>(7, "Clave repetida"));
        table.insert(new Register<>(23, "Valeriano"));
        table.insert(new Register<>(41, "Arapa"));
        table.insert(new Register<>(16, "Mario"));
        table.insert(new Register<>(34, "Clave repetida"));

        table.printTable();

        System.out.println("\nBuscando clave 23:");
        System.out.println(table.search(23));

        System.out.println("\nEliminando clave 30:");
        table.delete(30);

        table.printTable();
    }
}