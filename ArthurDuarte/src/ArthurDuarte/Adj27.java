package ArthurDuarte;

import java.util.Scanner;

public class Adj27 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("**********************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326           *");
		System.out.println("* Classe ADJ27 - Quantidade de números ímpares digitados *");
		System.out.println("**********************************************************");
		
		  Scanner scanner = new Scanner(System.in);
	        
	        int contadorImpares = 0;
	        
	        System.out.println("Digite 10 números:");
	        
	        for (int i = 1; i <= 10; i++) {
	            System.out.print("Número " + i + ": ");
	            int numero = scanner.nextInt();
	            
	            if (numero % 2 != 0) {
	                contadorImpares++;
	            }
	        }
	        
	        System.out.println("\nQuantidade de números ímpares: " + contadorImpares);
	        
	        scanner.close();
		
	}

}
