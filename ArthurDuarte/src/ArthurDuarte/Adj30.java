package ArthurDuarte;

import java.util.Scanner;

public class Adj30 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("***************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326    *");
		System.out.println("* Classe ADJ30 - Menu até escolher sair           *");
		System.out.println("***************************************************");
		
		 Scanner scanner = new Scanner(System.in);
		 
	        int opcao;
	        
	        do {
	            System.out.println("\n1. Mensagem 1");
	            System.out.println("2. Mensagem 2");
	            System.out.println("0. Sair");
	            System.out.print("Opção: ");
	            
	            opcao = scanner.nextInt();
	            
	            if (opcao == 1) {
	                System.out.println("Olá! Esta é a mensagem 1.");
	            } else if (opcao == 2) {
	                System.out.println("Oi! Esta é a mensagem 2.");
	            } else if (opcao != 0) {
	                System.out.println("Opção inválida!");
	            }
	        } while (opcao != 0);
	        
	        System.out.println("Fim!");
	        scanner.close();

	}

}
