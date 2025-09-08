import java.util.Scanner;

public class OppgaveO1 {
    public static void main(String []args){

        double lonn;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Skriv inn bruttolønna di: ");
        lonn = scanner.nextDouble();
        if (lonn >=1410751) {
            System.out.println("Du må betale: "+ lonn*0.177+" i trinnskatt" );
        }else if (lonn>=942401) {
            System.out.println("Du må betale: "+ lonn*0.167+" i trinnskatt" );
        } else if (lonn>=687151) {
            System.out.println("Du må betale: "+ lonn*0.137+" i trinnskatt" );
        } else if (lonn>=306051) {
            System.out.println("Du må betale: "+ lonn*0.04+" i trinnskatt" );
        } else if (lonn>=217401){
            System.out.println("Du må betale: "+ lonn*0.017+" i trinnskatt" );
        } else if (217400 >= lonn){
            System.out.println("Trinnskatten din er på 0 prosent!");
        }
        scanner.close();
    }
}
