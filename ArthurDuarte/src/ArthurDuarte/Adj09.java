package ArthurDuarte;

import java.util.Scanner;

public class Adj09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: 0024326   *");
		System.out.println("* Classe ADJ09 - Ordem crescente (três números) *");
		System.out.println("*************************************************");
		

		Scanner scanner = new Scanner(System.in);
        
        System.out.println("Digite três números:");
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();
        
        if (a > b) { double temp = a; a = b; b = temp; }
        if (a > c) { double temp = a; a = c; c = temp; }
        if (b > c) { double temp = b; b = c; c = temp; }
        
        System.out.println("Ordem crescente: " + a + ", " + b + ", " + c);
        
        scanner.close();
	
	}

}
