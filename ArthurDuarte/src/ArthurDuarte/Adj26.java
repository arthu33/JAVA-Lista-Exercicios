package ArthurDuarte;

import java.util.Scanner;

public class Adj26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("**************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326   *");
		System.out.println("* Classe ADJ26 - Número primo com while          *");
		System.out.println("**************************************************");
		
		Scanner scanner = new Scanner(System.in);
        
        System.out.print("Número: ");
        int n = scanner.nextInt();
        
        boolean primo = n > 1;
        int i = 2;
        
        while (i <= n/2) {
            if (n % i == 0) {
                primo = false;
                break;
            }
            i++;
        }
        
        System.out.println(n + (primo ? " é primo" : " não é primo"));
        scanner.close();
	
	}

}
