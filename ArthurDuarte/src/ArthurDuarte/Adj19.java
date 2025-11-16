package ArthurDuarte;

import java.util.Scanner;

public class Adj19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326  *");
		System.out.println("* Classe ADJ19 - Verificar se um número é primo *");
		System.out.println("*************************************************");
		
		Scanner scanner = new Scanner(System.in);
        
        System.out.print("Número: ");
        int n = scanner.nextInt();
        
        boolean primo = n > 1;
        for (int i = 2; i <= n/2 && primo; i++) {
            if (n % i == 0) primo = false;
        }
        
        System.out.println(n + (primo ? " é primo" : " não é primo"));
        scanner.close();
		
	}

}
