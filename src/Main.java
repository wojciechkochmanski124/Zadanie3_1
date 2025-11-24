import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Podaj wysokość choinki:");
            int h =sc.nextInt();
        char znak = '#';
        for (int i = 0; i<=h; i++) {
            for (int s=0; s<=i; s++){
                System.out.print(znak);
            }
            System.out.println();
        }
    }
}
        
