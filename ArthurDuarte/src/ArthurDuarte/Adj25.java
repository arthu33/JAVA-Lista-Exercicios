package ArthurDuarte;

import java.util.Scanner;

public class Adj25 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("**************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326   *");
		System.out.println("* Classe ADJ25 - Tabuada com while               *");
		System.out.println("**************************************************");
		
		 Scanner scanner = new Scanner(System.in);
	        
	        System.out.print("Digite um número para ver sua tabuada: ");
	        int numero = scanner.nextInt();
	        
	        int i = 1;
	        
	        System.out.println("Tabuada do " + numero + ":");
	        while (i <= 10) {
	            System.out.println(numero + " x " + i + " = " + (numero * i));
	            i++;
	        }
	        
	        scanner.close();
	        
	}

}
