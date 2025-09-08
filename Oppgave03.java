
import java.util.Scanner;

public class Oppgave03 {
    public static void main(String[] args) {

        int tall;
        Scanner scanner = new Scanner(System.in);

            System.out.print("Skriv inn ett tall som er større enn 0: ");
            tall = scanner.nextInt();

            double fakultet = 1;

        System.out.print(tall + "! = ");
            for (int i = 1; i <= tall; i++) {
                fakultet *= i;
                System.out.print(i);
                if (tall > i) {
                    System.out.print(" * ");
                }
            }
        System.out.println(" = "+fakultet);
            scanner.close();
        }
    }


