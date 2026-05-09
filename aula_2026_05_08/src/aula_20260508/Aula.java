package aula_20260508;

import java.util.Scanner; //Importa scanner.

import java.util.InputMismatchException; //Importa esta utilidade para
										//tratar especificamente de
										//Exceções
public class Aula {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("Digite a nota do aluno:");
			double notaAluno = sc.nextDouble();
			
			if (notaAluno < 0.0) {
				throw new Exception("Proibido nota negativa!");
			}
			if (notaAluno > 10.0) {
				throw new Exception("Proibido superior a dez!");
			}
			if (notaAluno >= 7.0) {
				System.out.println("Aprovar");
			}
			else {
				System.out.println("Realizar exame");
			}
		}
		catch( InputMismatchException imexc) {
			System.out.println("ERRO! Formato invalido!")
		}
		catch( Exception exc ) {
			System.out.println(exc.getMessage());
			return;
		}
		finally {
			System.out.println("Finally executa sempre.");
			sc.close();
		}
	}
}
