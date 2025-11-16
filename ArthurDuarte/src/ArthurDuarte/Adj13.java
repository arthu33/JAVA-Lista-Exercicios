package ArthurDuarte;

public class Adj13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("***********************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326            *");
		System.out.println("* Classe ADJ13 - Soma dos 100 primeiros números naturais  *");
		System.out.println("***********************************************************");
		
		int soma = 0;
        
        System.out.println("Soma acumulada a cada 10 números:");
        for (int i = 1; i <= 100; i++) {
            soma += i;
            
            if (i % 10 == 0) {
                System.out.println("Soma até " + i + ": " + soma);
            }
        }
        
        System.out.println("\nSoma final (1-100): " + soma);
		
	}

}
