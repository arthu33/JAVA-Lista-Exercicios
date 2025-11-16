package ArthurDuarte;

public class Adj14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326  *");
		System.out.println("* Classe ADJ14 - Números pares de 0 a 50        *");
		System.out.println("*************************************************");
		
		int contador = 0;
        
        System.out.println("Números pares de 0 a 50:");
        for (int i = 0; i <= 50; i += 2) {
            contador++;
            System.out.println(contador + ". " + i);
        }
        
        System.out.println("Total: " + contador + " números pares");
	
	}

}
