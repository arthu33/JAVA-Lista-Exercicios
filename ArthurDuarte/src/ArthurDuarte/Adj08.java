package ArthurDuarte;

import java.util.Scanner;

public class Adj08 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("***********************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: 0024326 *");
		System.out.println("* Classe ADJ08 - Login simples                *");
		System.out.println("***********************************************");
		
		Scanner scanner = new Scanner(System.in);

        String usuarioCorreto = "Willians";
        String senhaCorreta = "Prof2025";
        
        System.out.println("=== LOGIN SIMPLES ===");
        System.out.print("Usuário: ");
        String usuario = scanner.nextLine();
        
        System.out.print("Senha: ");
        String senha = scanner.nextLine();
        
        if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {
            System.out.println("Login realizado com sucesso!");
        } else {
            System.out.println("Usuário ou senha incorretos!");
        }
        
        scanner.close();
  
	}

}
