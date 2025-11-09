package Ejvs01;
import java.util.Scanner;
public class MHFDJ35 {
    public static void main(String[] args) {
        System.out.println("************************************************");
System.out.println("* Aluno: MATEUS HENRY FIGUEIREDO DE JESUS -  *");
System.out.println("* Classe MHFDJ(MHFDJ35) - Maior de dois números *");
System.out.println("************************************************");
        Scanner scanner = new Scanner(System.in);
        int numero;
        do {
            System.out.print("Digite um número positivo: ");
            numero = scanner.nextInt();
            if (numero <= 0) {
                System.out.println("O número deve ser positivo. Tente novamente.");
            }
        } while (numero <= 0);
        System.out.println("Número positivo digitado: " + numero);
        scanner.close();
    }
}
