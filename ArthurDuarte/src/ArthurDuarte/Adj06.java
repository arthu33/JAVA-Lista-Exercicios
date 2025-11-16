package ArthurDuarte;

import java.util.Scanner;

public class Adj06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("***********************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: 0024326 *");
		System.out.println("* Classe ADJ06 - Múltiplo de 3 e/ou5          *");
		System.out.println("***********************************************");
		
		Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== MÚLTIPLO DE 3 E/OU 5 ===");
        System.out.print("Digite um número: ");
        int numero = scanner.nextInt();
        
        if (numero % 3 == 0 && numero % 5 == 0) {
            System.out.println("É múltiplo de 3 e 5");
        } else if (numero % 3 == 0) {
            System.out.println("É múltiplo de 3");
        } else if (numero % 5 == 0) {
            System.out.println("É múltiplo de 5");
        } else {
            System.out.println("Não é múltiplo de 3 nem de 5");
        }
        
        scanner.close();
	
	}

}
