package aula20260410_02;

import java.util.ArrayList;

public class Aula {
	public static void main(String[]args) {
		var listaAlunos = new ArrayList<String>();
		
		listaAlunos.add("João");
		listaAlunos.add("David");
		
		System.out.println("A lista possui" + listaAlunos.size() + "elementos.");
		System.out.println("Percorrendo o ArrayList:");
		for(String nome : listaAlunos) {
			System.out.print(nome+"\t");
		}
		System.out.println();
		listaAlunos.add("Wesley");
		System.out.println();
		System.out.println("A  lista aagora possui" + listaAlunos.size() + "elementos.");
		System.out.println("Percorrendo o ArrayList:");
		for (String nome : listaAlunos) {
			System.out.print(nome + "\t");
		}
	}
}
