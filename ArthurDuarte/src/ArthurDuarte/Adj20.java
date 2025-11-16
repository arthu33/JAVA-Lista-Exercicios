package ArthurDuarte;

import java.util.Scanner;

public class Adj20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("**************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326   *");
		System.out.println("* Classe ADJ20 - Números de Fibonacci (n termos) *");
		System.out.println("**************************************************");
		
		 Scanner scanner = new Scanner(System.in);
	        
	        System.out.print("Quantos termos da sequência de Fibonacci? ");
	        int n = scanner.nextInt();
	        
	        int primeiro = 0, segundo = 1;
	        
	        System.out.println("Sequência de Fibonacci (" + n + " termos):");
	        for (int i = 1; i <= n; i++) {
	            System.out.print(primeiro + " ");
	            int proximo = primeiro + segundo;
	            primeiro = segundo;
	            segundo = proximo;
	        }
	        
	        scanner.close();
		
	}

}
