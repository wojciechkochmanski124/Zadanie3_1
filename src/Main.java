import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String decyzja;

        do {
            System.out.print("Podaj liczbę całkowitą n (0 ≤ n ≤ 20): ");

            // Sprawdzenie, czy użytkownik wpisał liczbę
            while (!scanner.hasNextInt()) {
                System.out.println("Błąd: musisz podać liczbę całkowitą!");
                System.out.print("Podaj liczbę n (0 ≤ n ≤ 20): ");
                scanner.next(); // odrzucenie błędnego wejścia
            }

            int n = scanner.nextInt();

            // Sprawdzenie zakresu
            if (n < 0 || n > 20) {
                System.out.println("Błąd: liczba musi być w zakresie od 0 do 20!");
            } else {
                // Obliczanie silni iteracyjnie
                long silnia = 1;
                for (int i = 1; i <= n; i++) {
                    silnia *= i;
                }

                System.out.println(n + "! = " + silnia);
            }

            // Zapytanie o kontynuację
            System.out.print("\nCzy chcesz obliczyć silnię dla innej liczby? (tak/nie): ");
            decyzja = scanner.next();

        } while (decyzja.equalsIgnoreCase("tak")); // kontynuacja tylko przy 'tak' lub 'Tak'

        System.out.println("\nProgram zakończony. Do zobaczenia!");
        scanner.close();
    }
}
