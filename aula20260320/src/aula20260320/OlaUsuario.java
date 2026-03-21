package aula20260320;

import java.util.Scanner;

public class OlaUsuario {
	public static void main(String[] args) {
		String pais;
		
		java.util.Scanner sc = new Scanner(System.in);
		System.out.println("Digite o nome de um país: ");
		pais= sc.nextLine();
		
		if(pais.equals("Brasil")) {
			System.out.println("Capital: Brasília");
		}
		else if(pais.equals("Estados Unidos")) {
			System.out.println("Capital: Washington");
		}
		else if(pais.equals("Itália")) {
			System.out.println("Capital: Roma");
		}
		else {
			System.out.println("Não conheço este país");
		}
		
		switch (pais) {
			case "Brasil":
				System.out.println("Terra do Futebol");
			case "Estados Unidos":
				System.out.println("Terra do Trump");
			case "Itália":
				System.out.println("Terra da Pizza");
			default:
				System.out.println("Não conheço este país");
		}
	}
}
