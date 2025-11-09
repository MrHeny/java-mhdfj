package Ejvs01;
import java.util.Scanner;
public class Exercicio06 {
    public static void main(String[] args) {
        System.out.println("************************************************");
System.out.println("* Aluno: MATEUS HENRY FIGUEIREDO DE JESUS -  *");
System.out.println("* Classe MHFDJ(Exercicio06) - Maior de dois números *");
System.out.println("************************************************");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();
        if (numero % 3 == 0 && numero % 5 == 0) {
            System.out.println("O número é múltiplo de 3 e de 5.");
        } else if (numero % 3 == 0) {
            System.out.println("O número é múltiplo de 3, mas não de 5.");
        } else if (numero % 5 == 0) {
            System.out.println("O número é múltiplo de 5, mas não de 3.");
        } else {
            System.out.println("O número não é múltiplo de 3 nem de 5.");
        }
        scanner.close();
    }
}