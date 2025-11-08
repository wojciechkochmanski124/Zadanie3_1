public class Main {
    public static void main(String[] args) {

        System.out.println("=== Program TRZY-PIĘĆ ===");
        System.out.println("Liczby od 1 do 100:");

        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("TRZY-PIĘĆ");
            } else if (i % 3 == 0) {
                System.out.println("TRZY");
            } else if (i % 5 == 0) {
                System.out.println("PIĘĆ");
            } else {
                System.out.println(i);
            }
        }

        System.out.println("\nProgram zakończony.");
    }
}
