import java.util.Scanner;

public class AULA_01  {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Olá informe o seu nome: ");
        String name = scanner.nextLine();
        System.out.println("Informe sua idade: ");
        int age = scanner.nextInt();
        System.out.printf("Olá %s sua idade é %s", name, age);
        scanner.close();
    }
    
}