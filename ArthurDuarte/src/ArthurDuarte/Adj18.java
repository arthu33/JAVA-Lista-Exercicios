package ArthurDuarte;

public class Adj18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326  *");
		System.out.println("* Classe ADJ18 - Múltiplos de 3 entre 1 e 30    *");
		System.out.println("*************************************************");
		
		 int contador = 0;
	        
	        System.out.println("Múltiplos de 3 entre 1 e 30:");
	        for (int i = 3; i <= 30; i += 3) {
	            contador++;
	            System.out.println(contador + ". " + i);
	        }
	        
	        System.out.println("Total: " + contador + " múltiplos");
		
	}

}
