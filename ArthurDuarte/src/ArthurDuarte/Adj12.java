package ArthurDuarte;

import java.util.Scanner;

public class Adj12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326  *");
		System.out.println("* Classe ADJ12 - Tabuada de um número           *");
		System.out.println("*************************************************");
		
		Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite um número: ");
        int numero = scanner.nextInt();
        
        System.out.println("Tabuada do " + numero + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
        
        scanner.close();
		
	}

}
