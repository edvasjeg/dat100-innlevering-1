import java.util.Scanner;

public class OppgaveO2c {
public static void main(String []args) {

    Scanner scanner = new Scanner(System.in);
int poeng;

    for (int i = 1; i <= 10; i++) {
        while (true) {
            System.out.print("Skriv inn poengsummen din (0-100) " + i + ": ");
            poeng = scanner.nextInt();
            if (poeng >= 0 && poeng <= 100) {
                break;
            } else {
                System.out.println("Ugyldig poengsum! Prøv igjen.");
            }
        }

        if (poeng >= 90) {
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
        }

    }
    scanner.close();
}
}

