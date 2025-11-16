package ArthurDuarte;

import java.util.Scanner;

public class Adj37 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*******************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326        *");
		System.out.println("* Classe ADJ37 - Soma até o número ser múltiplo de 10 *");
		System.out.println("*******************************************************");
		
		 Scanner scanner = new Scanner(System.in);
	        int soma = 0;
	        int n;
	        
	        do {
	            System.out.print("Número: ");
	            n = scanner.nextInt();
	            soma += n;
	        } while (n % 10 != 0);
	        
	        System.out.println("Soma: " + soma);
	        scanner.close();
		
	}

}
