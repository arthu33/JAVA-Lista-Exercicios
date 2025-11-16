package ArthurDuarte;

import java.util.Scanner;

public class Adj23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326  *");
		System.out.println("* Classe ADJ23 - Senha correta                  *");
		System.out.println("*************************************************");
		
		Scanner scanner = new Scanner(System.in);
        
        final String SENHA_CORRETA = "1234";
        String senhaDigitada;
        
        do {
            System.out.print("Digite a senha: ");
            senhaDigitada = scanner.nextLine();
            
            if (!senhaDigitada.equals(SENHA_CORRETA)) {
                System.out.println("Senha incorreta! Tente novamente.");
            }
        } while (!senhaDigitada.equals(SENHA_CORRETA));
        
        System.out.println("Senha correta! Acesso permitido.");
        
        scanner.close();
	
	}

}
