package ArthurDuarte;

import java.util.Scanner;

public class ADJ10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326  *");
		System.out.println("* Classe ADJ10 - Ano bissexto                   *");
		System.out.println("*************************************************");
		
		Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite um ano: ");
        int ano = scanner.nextInt();
        
        // Regra do ano bissexto
        boolean bissexto = (ano % 4 == 0) && (ano % 100 != 0 || ano % 400 == 0);
        
        if (bissexto) {
            System.out.println(ano + " é bissexto!");
        } else {
            System.out.println(ano + " não é bissexto.");
        }
        
        scanner.close();

	}

}
