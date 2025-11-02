import java.util.Scanner;

public class EXE_01 {
    public static void main(String[] args){
        var scanner = new Scanner(System.in);
        System.out.println("Informe o seu nome: ");
        var name = scanner.nextLine();
        System.out.println("Informe o seu ano de nascimento: ");
        var year = scanner.nextInt();
        System.out.println("Seu nome é " + name + " e seu ano de nascimento é " + year);
        scanner.close();
    }
}
