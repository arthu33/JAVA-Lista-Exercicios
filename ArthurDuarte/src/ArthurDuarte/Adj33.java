package ArthurDuarte;

import java.util.Scanner;

public class Adj33 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("***************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326    *");
		System.out.println("* Classe ADJ33 - Menu com opção de sair            *");
		System.out.println("***************************************************");
		
		Scanner scanner = new Scanner(System.in);
        int opcao;
        
        do {
            System.out.println("\n1 - Mensagem");
            System.out.println("2 - Sair");
            System.out.print("Opção: ");
            
            opcao = scanner.nextInt();
            
            if (opcao == 1) {
                System.out.println("Você escolheu a mensagem!");
            } else if (opcao != 2) {
                System.out.println("Opção inválida!");
            }
        } while (opcao != 2);
        
        System.out.println("Fim!");
        scanner.close();
		
	}

}
