package hashopen;

public class TestHashOpen {
    public static void main(String[] args) {

        HashO<String> table = new HashO<>(7);

        table.insert(new Register<>(10, "Jesus"));
        table.insert(new Register<>(17, "Salvador"));
        table.insert(new Register<>(24, "Allison"));
        table.insert(new Register<>(31, "Antonella"));
        table.insert(new Register<>(5, "Pedro"));
        table.insert(new Register<>(12, "Carla"));

        table.printTable();

        System.out.println("\nBuscando clave 24:");
        System.out.println(table.search(24));

        System.out.println("\nEliminando clave 17:");
        table.delete(17);

        table.printTable();
    }
}