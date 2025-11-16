package ArthurDuarte;

import java.util.Scanner;

public class Adj15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326  *");
		System.out.println("* Classe ADJ15 - Fatorial de um número          *");
		System.out.println("*************************************************");
		
		Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite um número: ");
        int numero = scanner.nextInt();
        
        long fatorial = 1;
        
        for (int i = 1; i <= numero; i++) {
            fatorial *= i;
        }
        
        System.out.println(numero + "! = " + fatorial);
        
        scanner.close();

	}

}
