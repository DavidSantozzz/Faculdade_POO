package aula_20260508;

import java.util.Scanner;
import java.util.InputMismatchException;

class Aluno{
	private String nome;
	private double prova;
	private double trabalho;
	public Aluno(String nome) {
		this.nome = nome;
	}
	
	public double getProva() {
		return prova;
	}
	//Retorna double e recebe parametro double e pode lançar exceção
	private double verificarIntervalo(double nota) throws Exception {
		if(nota < 0.0) {
			throw new Exception("NOTA NEGATIVA!");
		}
		if(nota > 10.0) {
			throw new Exception("NOTA SUPERIOR A DEZ!");
		}
		return nota;
	}
	
	public void solicitarProva() throws InputMismatchException, Exception {
		try(Scanner sc = new Scanner(System.in)) {
			System.out.println("Digite a nota da prova");
			double valor = sc.nextDouble();
			prova = verificarIntervalo(valor);
		} //Try com recursos. Não possui catch!
	}
	
	public void solicitarTrabalho() throws InputMismatchException {
		try(Scanner sc = new Scanner(System.in)) {
			System.out.println("Digite a nota do trabalho");
			trabalho = sc.nextDouble();
		} //Try com recursos. Não possui catch!
	}
}

public class Aula {
	public static void main(String[] args) throws Exception {
		var aluno = new Aluno("Fulano");
		
		try {
			aluno.solicitarProva();
			
			double p = aluno.getProva() / 3.0; 
			System.out.println(p);
		}
		catch(InputMismatchException imexc){
			System.out.println("Formato invalido!asd");
		}
	}
		
}
