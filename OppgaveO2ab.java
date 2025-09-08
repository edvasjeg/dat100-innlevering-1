import java.util.Scanner;

public class OppgaveO2ab {
    public static void main(String []args) {

        Scanner scanner = new Scanner(System.in);

        for (int i = 1; i <= 10; i++) {
            System.out.print("Skriv inn poengsummen din (1-100) " + i + ":");
            int poeng = scanner.nextInt();
            if (poeng > 100) {
                System.out.println("Ugyldig poengsum!");
            } else if (poeng >= 90) {
                System.out.println("Du fikk A! ");
            } else if (poeng >= 80) {
                System.out.println("Du fikk B! ");
            } else if (poeng >= 60) {
                System.out.println("Du fikk C! ");
            } else if (poeng >= 50) {
                System.out.println("Du fikk D! ");
            } else if (poeng >= 40) {
                System.out.println("Du fikk E! ");
            } else if (poeng >= 0) {
                System.out.println("Du fikk F!");
            } else if (poeng < 0) {
                System.out.println("Ugyldig poengsum!");
            }

        }
        scanner.close();
    }
}


