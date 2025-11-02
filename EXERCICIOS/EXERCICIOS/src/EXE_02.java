import java.util.Scanner;

public class EXE_02 {
    public static void main(String[] args){
        var scanner = new Scanner(System.in);
        System.out.println("Vamos calcular a área do quadrado :) ");
        System.out.println("Digite o valor em do primeiro lado da figura: ");
        var lado_1 = scanner.nextInt();
        var area = Math.pow(lado_1, 2);
        System.out.println("A área do quadrado é de: " + area);
        scanner.close();

    }
}