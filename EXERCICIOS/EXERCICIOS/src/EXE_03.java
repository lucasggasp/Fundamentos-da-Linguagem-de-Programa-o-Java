import java.util.Scanner;

public class EXE_03 {
    public static void main(String[] args){
        var scanner = new Scanner(System.in);
        System.out.println("Pessoa 1 - Digite seu nome: ");
        var name_1 = scanner.nextLine();
        System.out.println("Pessoa 1 - Digite sua idade: ");
        var age_1 = scanner.nextInt();

        scanner.nextLine(); // limpa buffer de enter

        System.out.println("Pessoa 2 - Digite seu nome: ");
        var name_2 = scanner.nextLine();
        System.out.println("Pessoa 2 - Digite sua idade: ");
        var age_2 = scanner.nextInt();
        var age_diference = Math.abs(age_1 - age_2);

        System.out.printf("A diferença de idade entre %s e %s é de %d anos", name_1, name_2, age_diference);

        scanner.close();

    }
}