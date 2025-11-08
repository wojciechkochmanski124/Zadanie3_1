import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String decyzja;

        do {
            System.out.print("Podaj pierwszą liczbę (całkowitą, parzystą, różną od zera, w zakresie <-10;10>): ");
            int a = scanner.nextInt();

            System.out.print("Podaj drugą liczbę (całkowitą, parzystą, różną od zera, w zakresie <-10;10>): ");
            int b = scanner.nextInt();

            // Sprawdzenie poprawności danych
            if (a == 0 || b == 0) {
                System.out.println("Błąd: liczby nie mogą być równe zero!");
            } else if (a % 2 != 0 || b % 2 != 0) {
                System.out.println("Błąd: obie liczby muszą być parzyste!");
            } else if (a < -10 || a > 10 || b < -10 || b > 10) {
                System.out.println("Błąd: liczby muszą być w zakresie od -10 do 10!");
            } else {
                // Porównanie, jeśli wszystko OK
                if (a > b) {
                    System.out.println("Większa liczba to: " + a);
                } else if (b > a) {
                    System.out.println("Większa liczba to: " + b);
                } else {
                    System.out.println("Liczby są równe.");
                }
            }

            // Zapytanie o kontynuację
            System.out.print("\nCzy chcesz porównać kolejne liczby? (tak/nie): ");
            decyzja = scanner.next();

        } while (decyzja.equalsIgnoreCase("tak")); // kontynuacja tylko gdy 'tak' lub 'Tak'

        System.out.println("\nProgram zakończony. Do zobaczenia!");
        scanner.close();
    }
}
