package ArthurDuarte;

import java.util.Scanner;

public class Adj24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("****************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326     *");
		System.out.println("* Classe ADJ24 - Verificar se um número é positivo *");
		System.out.println("****************************************************");
		
		Scanner scanner = new Scanner(System.in);
        
        int numero;
        
        do {
            System.out.print("Digite um número positivo: ");
            numero = scanner.nextInt();
            
            if (numero <= 0) {
                System.out.println("Número inválido!");
            }
        } while (numero <= 0);
        
        System.out.println("Obrigado! Você digitou: " + numero);
        
        scanner.close();
	
	}

}
