import java.util.Scanner;

public class operadores {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Quanto anos você tem?");
        var age = scanner.nextInt();
        var canDrive = age >= 18;
        System.out.printf("Você pode dirigir? (%s)", canDrive);
        if(canDrive == true){
        System.out.println("SIM!");
        }
        else {
        System.out.println("Não");
        }
        scanner.close();
    }
}

