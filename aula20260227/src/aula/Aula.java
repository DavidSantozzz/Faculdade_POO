package aula;

import java.util.Scanner;

public class Aula {
	//Método principal
	public static void main(String[] args){
		//Cria um objeto da classe scanner
		Scanner sc = new Scanner(System.in);
		int tentativas = 0;
		double numero;
		while (tentativas < 3) {
			try {
				System.out.println("Digite um numero:");
				numero = sc.nextInt();
				System.out.println(2*numero);
				break;
			}catch( Exception exc ) {
				//Trata a exceção
				System.out.println("Formato invalido!");
			}
			tentativas += 1;
			if (tentativas == 3) {
				System.out.println("Você atingiu o numero maximo de tentativas");
			}else {				
				System.out.println("Você tera que digitar novamente!");
			}
			sc.nextLine();
		}
		
	}
}
