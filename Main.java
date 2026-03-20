public class Main {
    public static void main(String[] args) {
        HashTable tabella = new HashTable(5);

        tabella.add("ilario", "17");
        tabella.add("giacomo", "17");
        tabella.add("federico", "16");
        tabella.add("michele", "45");
        tabella.add("brahim", "18");
        tabella.add("deyae", "16");

        tabella.add("michele", "46");

        tabella.stampa();

        System.out.println("\n"+ "età di ilario: " + tabella.get("ilario"));
        System.out.println("età di michele: " + tabella.get("michele"));
    }
}