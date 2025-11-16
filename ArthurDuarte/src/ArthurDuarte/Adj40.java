package ArthurDuarte;

import java.util.Scanner;

public class Adj40 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*********************************************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326                                  *");
		System.out.println("* Classe ADJ40 - Ler números e mostrar o maior (até digitar negativo)           *");
		System.out.println("*********************************************************************************");
		
		 Scanner scanner = new Scanner(System.in);
	        int numero;
	        int maior = Integer.MIN_VALUE;
	        
	        System.out.println("Digite números (negativo para parar):");
	        
	        do {
	            System.out.print("Número: ");
	            numero = scanner.nextInt();
	            
	            if (numero >= 0 && numero > maior) {
	                maior = numero;
	            }
	        } while (numero >= 0);
	        
	        if (maior != Integer.MIN_VALUE) {
	            System.out.println("Maior número positivo: " + maior);
	        } else {
	            System.out.println("Nenhum número positivo foi digitado.");
	        }
	        
	        scanner.close();
		
	}

}
