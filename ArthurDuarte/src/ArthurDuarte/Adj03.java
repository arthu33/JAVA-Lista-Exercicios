package ArthurDuarte;

import java.util.Scanner;

public class Adj03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("***********************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: 0024326 *");
		System.out.println("* Classe ADJ03 - Maior de dois números        *");
		System.out.println("***********************************************");
		
		
		Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== VERIFICAR MAIOR DE DOIS NÚMEROS ===");
        
        System.out.print("Digite o primeiro número: ");
        double numero1 = scanner.nextDouble();
        
        System.out.print("Digite o segundo número: ");
        double numero2 = scanner.nextDouble();
        
        if (numero1 > numero2) {
            System.out.println("O maior número é: " + numero1);
        } else if (numero2 > numero1) {
            System.out.println("O maior número é: " + numero2);
        } else {
            System.out.println("Os números são iguais: " + numero1);
        }
        
        scanner.close();
    }
}
