package Ejvs01;
import java.util.Scanner;
public class Exercicio05 {
    public static void main(String[] args) {
        System.out.println("************************************************");
System.out.println("* Aluno: MATEUS HENRY FIGUEIREDO DE JESUS -  *");
System.out.println("* Classe MHFDJ(Exercicio05) - Maior de dois números *");
System.out.println("************************************************");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite a primeira nota (0-10): ");
        double nota1 = scanner.nextDouble();
        System.out.print("Digite a segunda nota (0-10): ");
        double nota2 = scanner.nextDouble();
        double media = (nota1 + nota2) / 2;
        System.out.println("Média: " + media);
        if (media >= 7.0) {
            System.out.println("Aluno APROVADO!");
        } else if (media >= 5.0) {
            System.out.println("Aluno em RECUPERAÇÃO.");
        } else {
            System.out.println("Aluno REPROVADO.");
        }
        scanner.close();
    }
}