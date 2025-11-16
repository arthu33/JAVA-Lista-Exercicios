package ArthurDuarte;

import java.util.Scanner;

public class Adj32 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("***************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326    *");
		System.out.println("* Classe ADJ32 - Tabuada de um número             *");
		System.out.println("***************************************************");
		
		 Scanner scanner = new Scanner(System.in);
	        
	        System.out.print("Digite um número: ");
	        int numero = scanner.nextInt();
	        
	        System.out.println("Tabuada do " + numero + ":");
	        
	        int i = 1;
	        do {
	            System.out.println(numero + " x " + i + " = " + (numero * i));
	            i++;
	        } while (i <= 10);
	        
	        scanner.close();
	    }
	}
