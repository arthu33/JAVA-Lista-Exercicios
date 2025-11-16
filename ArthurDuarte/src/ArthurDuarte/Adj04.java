package ArthurDuarte;

import java.util.Scanner;

public class Adj04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("***********************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: 0024326 *");
		System.out.println("* Classe ADJ04 - Pode votar?                  *");
		System.out.println("***********************************************");
		
		Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== PODE VOTAR? ===");
        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();
        
        if (idade < 16) {
            System.out.println("NÃO PODE VOTAR");
        } else if (idade < 18 || idade > 70) {
            System.out.println("VOTO FACULTATIVO");
        } else {
            System.out.println("VOTO OBRIGATÓRIO");
        }
        
        scanner.close();

	}

}
