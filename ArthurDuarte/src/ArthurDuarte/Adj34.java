package ArthurDuarte;

import java.util.Scanner;

public class Adj34 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("***************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326    *");
		System.out.println("* Classe ADJ34 - Pedir senha até acertar           *");
		System.out.println("***************************************************");
		
		 Scanner scanner = new Scanner(System.in);
	        int senha;
	        
	        do {
	            System.out.print("Senha: ");
	            senha = scanner.nextInt();
	        } while (senha != 3333);
	        
	        System.out.println("Acesso liberado!");
	        scanner.close();
		
	}

}
