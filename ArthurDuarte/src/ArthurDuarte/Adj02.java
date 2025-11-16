package ArthurDuarte;

import java.util.Scanner;

public class Adj02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("***********************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: 0024326 *");
		System.out.println("* Classe ADJ02 - Par ou ímpar                 *");
		System.out.println("***********************************************");
		
Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== VERIFICADOR DE NÚMERO PAR OU ÍMPAR ===");
        System.out.print("Digite um número inteiro: ");
        
        int numero = scanner.nextInt();
        
        if (numero % 2 == 0) {
            System.out.println("O número " + numero + " é PAR.");
        } else {
            System.out.println("O número " + numero + " é ÍMPAR.");
        }
        
        scanner.close();
			
	}

}
