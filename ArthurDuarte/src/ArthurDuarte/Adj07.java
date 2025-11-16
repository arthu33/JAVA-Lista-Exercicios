package ArthurDuarte;

import java.util.Scanner;

public class Adj07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("***********************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: 0024326 *");
		System.out.println("* Classe ADJ07 - Triângulo válido             *");
		System.out.println("***********************************************");
		
		Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== TRIÂNGULO VÁLIDO ===");
        System.out.print("Lado A: ");
        double a = scanner.nextDouble();
        System.out.print("Lado B: ");
        double b = scanner.nextDouble();
        System.out.print("Lado C: ");
        double c = scanner.nextDouble();
        
        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("É um triângulo válido!");
            
            if (a == b && b == c) {
                System.out.println("Triângulo Equilátero");
            } else if (a == b || a == c || b == c) {
                System.out.println("Triângulo Isósceles");
            } else {
                System.out.println("Triângulo Escaleno");
            }
        } else {
            System.out.println("Não é um triângulo válido!");
        }
        
        scanner.close();
	
	}

}
