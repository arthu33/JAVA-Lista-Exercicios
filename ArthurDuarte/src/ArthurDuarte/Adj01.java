package ArthurDuarte;

import java.util.Scanner;

public class Adj01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("***********************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: 0024326 *");
		System.out.println("* Classe ADJ01 - Número positivo ou negativo  *");
		System.out.println("***********************************************");
		
		Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== VERIFICADOR DE NÚMERO POSITIVO OU NEGATIVO ===");
        System.out.print("Digite um número: ");
        
        double numero = scanner.nextDouble();
        
        if (numero > 0) {
            System.out.println("O número " + numero + " é POSITIVO.");
        } else if (numero < 0) {
            System.out.println("O número " + numero + " é NEGATIVO.");
        } else {
            System.out.println("O número é ZERO (nem positivo nem negativo).");
        }
        
        scanner.close();
    }
		
}
