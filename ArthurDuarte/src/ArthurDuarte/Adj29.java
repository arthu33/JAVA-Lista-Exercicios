package ArthurDuarte;

import java.util.Scanner;

public class Adj29 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("**********************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326           *");
		System.out.println("* Classe ADJ29 - Contar dígitos de um número             *");
		System.out.println("**********************************************************");
		
		Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite um número positivo: ");
        int numero = scanner.nextInt();
        
        int contador = 0;
        int temp = numero;
        
        if (numero == 0) {
            contador = 1;
        } else {
            while (temp != 0) {
                contador++;
                temp = temp / 10;
            }
        }
        
        System.out.println("O número " + numero + " tem " + contador + " dígito(s).");
        
        scanner.close();
	
	}

}
