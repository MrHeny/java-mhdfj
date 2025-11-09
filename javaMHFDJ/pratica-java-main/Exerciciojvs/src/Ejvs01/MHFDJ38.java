package Ejvs01;
import java.util.Scanner;
public class MHFDJ38 {
    public static void main(String[] args) {
        System.out.println("************************************************");
System.out.println("* Aluno: MATEUS HENRY FIGUEIREDO DE JESUS -  *");
System.out.println("* Classe MHFDJ(MHFDJ38) - Maior de dois números *");
System.out.println("************************************************");
        Scanner scanner = new Scanner(System.in);
        char resposta;
        do {
            System.out.println("\n--- Menu Principal ---");
            System.out.println("Executando alguma funcionalidade...");
            System.out.print("Deseja sair? (s/n): ");
            String linha = scanner.nextLine().toLowerCase();
            if (linha.length() > 0) {
                resposta = linha.charAt(0);
            } else {
                resposta = 'n'; 
            }
        } while (resposta != 's');
        System.out.println("Programa encerrado.");
        scanner.close();
    }
}
