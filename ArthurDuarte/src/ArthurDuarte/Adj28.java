package ArthurDuarte;

public class Adj28 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("**********************************************************");
		System.out.println("* Aluno: Arthur Duarte de Jesus - RA: O0024326           *");
		System.out.println("* Classe ADJ28 - Soma dos pares entre 1 e 100            *");
		System.out.println("**********************************************************");
		
		int numero = 2;
        int soma = 0;
        
        while (numero <= 100) {
            soma += numero;
            numero += 2;
        }
        
        System.out.println("Soma dos pares de 1 a 100: " + soma);
		
	}

}
