package ArthurDuarte;

import java.util.Scanner;

public class Adj22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("***************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326    *");
		System.out.println("* Classe ADJ22 - Soma de números até digitar zero *");
		System.out.println("***************************************************");
		
		Scanner scanner = new Scanner(System.in);
        
        int soma = 0;
        int n;
        
        System.out.println("Digite números (0 para parar):");
        
        while ((n = scanner.nextInt()) != 0) {
            soma += n;
        }
        
        System.out.println("Soma: " + soma);
        scanner.close();
	
	}

}
