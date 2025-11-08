import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String decyzja;

        do {
            System.out.print("Podaj liczbę: ");
            int liczba = scanner.nextInt();

            boolean pierwsza = true;

            if (liczba <= 1) {
                pierwsza = false; // liczby <=1 nie są pierwsze
            } else {
                for (int i = 2; i <= Math.sqrt(liczba); i++) {
                    if (liczba % i == 0) {
                        pierwsza = false;
                        break;
                    }
                }
            }

            if (pierwsza) {
                System.out.println(liczba + " jest liczbą pierwszą.");
            } else {
                System.out.println(liczba + " nie jest liczbą pierwszą.");
            }

            // zapytanie o kontynuację
            System.out.print("Czy chcesz sprawdzić kolejną liczbę? (tak/nie): ");
            decyzja = scanner.next();

        } while (decyzja.equalsIgnoreCase("tak")); // działa dla 'tak' lub 'Tak'

        System.out.println("Program zakończony. Do zobaczenia!");
        scanner.close();
    }
}
