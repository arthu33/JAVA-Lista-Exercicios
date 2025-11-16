package ArthurDuarte;

import java.util.Scanner;

public class Adj35 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("***************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326    *");
		System.out.println("* Classe ADJ35 - Número positivo obrigatório      *");
		System.out.println("***************************************************");
		
		Scanner scanner = new Scanner(System.in);
        int n;
        
        do {
            System.out.print("Digite um positivo: ");
            n = scanner.nextInt();
        } while (n <= 0);
        
        System.out.println("Obrigado! Número: " + n);
        scanner.close();

		
	}

}
