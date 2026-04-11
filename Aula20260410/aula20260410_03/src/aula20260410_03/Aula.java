package aula20260410_03;

import java.util.ArrayList;

class Aluno {
	private String nome;
	private int id;
	private static int contador;
	static { //Construtor estatico.Inicializa a classe
		contador  = 0;
	}
	public Aluno(String nome) {
		this.nome= nome;
		id=++contador;
	}
	public void exibir() {
		System.out.println("Aluno " + nome);
	}
}
public class Aula {
	public static void main(String[]args) {
		var lista = new ArrayList<Aluno>();
		
		//Cria novo objeto
		lista.add(new Aluno("João"));
		lista.add(new Aluno("Davi"));
		lista.add(new Aluno("Vitor"));
		//Percorre a lista, execultando metodo exibir() de cada objeto
		for(var aluno : lista) {
			aluno.exibir();
		}
	}
}
