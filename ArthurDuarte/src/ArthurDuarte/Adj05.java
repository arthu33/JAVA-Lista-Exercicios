package ArthurDuarte;

import java.util.Scanner;

public class Adj05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("***********************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: 0024326 *");
		System.out.println("* Classe ADJ05 - Notas e aprovação            *");
		System.out.println("***********************************************");
		
Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== SISTEMA DE VERIFICAÇÃO DE APROVAÇÃO ===");
        
        System.out.print("Digite a nota da 1ª prova: ");
        double nota1 = scanner.nextDouble();
        
        System.out.print("Digite a nota da 2ª prova: ");
        double nota2 = scanner.nextDouble();
        
        System.out.print("Digite a nota da 3ª prova: ");
        double nota3 = scanner.nextDouble();
        
        System.out.print("Digite a nota da 4ª prova: ");
        double nota4 = scanner.nextDouble();
        
        double media = (nota1 + nota2 + nota3 + nota4) / 4;
        
        System.out.println("\n--- RESULTADO ---");
        System.out.printf("Nota 1: %.1f\n", nota1);
        System.out.printf("Nota 2: %.1f\n", nota2);
        System.out.printf("Nota 3: %.1f\n", nota3);
        System.out.printf("Nota 4: %.1f\n", nota4);
        System.out.printf("Média: %.1f\n", media);
        
        if (media >= 7.0) {
            System.out.println("✅ APROVADO!");
            System.out.println("Parabéns! Você atingiu a média necessária.");
        } else if (media >= 5.0) {
            System.out.println("🟡 RECUPERAÇÃO");
            System.out.println("Você precisa fazer prova de recuperação.");
            double notaNecessaria = 10.0 - media;
            System.out.printf("Precisa de %.1f na recuperação para ser aprovado.\n", notaNecessaria);
        } else {
            System.out.println("❌ REPROVADO");
            System.out.println("Infelizmente você não atingiu a média mínima.");
        }
        
        scanner.close();

	}

}
