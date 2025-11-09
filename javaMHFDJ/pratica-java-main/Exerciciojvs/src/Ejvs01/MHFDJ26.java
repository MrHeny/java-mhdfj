package Ejvs01;
import java.util.Scanner;
public class MHFDJ26 {
    public static void main(String[] args) {
        System.out.println("************************************************");
System.out.println("* Aluno: MATEUS HENRY FIGUEIREDO DE JESUS -  *");
System.out.println("* Classe MHFDJ(MHFDJ26) - Maior de dois números *");
System.out.println("************************************************");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número inteiro positivo: ");
        int numero = scanner.nextInt();
        boolean ehPrimo = true;
        int i = 2;
        if (numero <= 1) {
            ehPrimo = false;
        } else {
            while (i * i <= numero) {
                if (numero % i == 0) {
                    ehPrimo = false;
                    break;
                }
                i++;
            }
        }
        if (ehPrimo) {
            System.out.println("O número " + numero + " é primo.");
        } else {
            System.out.println("O número " + numero + " não é primo.");
        }
        scanner.close();
    }
}
