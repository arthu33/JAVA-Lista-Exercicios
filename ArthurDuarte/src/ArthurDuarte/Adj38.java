package ArthurDuarte;

import java.util.Scanner;

public class Adj38 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*******************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326        *");
		System.out.println("* Classe ADJ38 - Confirmar saída com 's'              *");
		System.out.println("*******************************************************");
		
		 Scanner scanner = new Scanner(System.in);
	        char resp;
	        
	        do {
	            System.out.println("Executando programa...");
	            System.out.print("Continuar? (s/n): ");
	            resp = scanner.next().charAt(0);
	        } while (resp == 's' || resp == 'S');
	        
	        System.out.println("Fim!");
	        scanner.close();

	}

}
