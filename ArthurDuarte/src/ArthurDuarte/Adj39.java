package ArthurDuarte;

import java.util.Scanner;

public class Adj39 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*******************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326        *");
		System.out.println("* Classe ADJ39 - Validar número entre 1 e 5           *");
		System.out.println("*******************************************************");
		
		Scanner scanner = new Scanner(System.in);
        int n;
        
        do {
            System.out.print("Número (1-5): ");
            n = scanner.nextInt();
        } while (n < 1 || n > 5);
        
        System.out.println("Válido: " + n);
        scanner.close();
		
	}

}
