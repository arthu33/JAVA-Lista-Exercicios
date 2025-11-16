package ArthurDuarte;

import java.util.Scanner;

public class Adj16 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326  *");
		System.out.println("* Classe ADJ16 - Contagem regressiva            *");
		System.out.println("*************************************************");
		
		Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite o número inicial: ");
        int inicio = scanner.nextInt();
        
        System.out.println("Contagem regressiva:");
        for (int i = inicio; i >= 1; i--) {
            System.out.println(i);
        }
        
        scanner.close();
	
	}

}
