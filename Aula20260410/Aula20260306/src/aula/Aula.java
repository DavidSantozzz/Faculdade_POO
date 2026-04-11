package aula;


class Aluno{ 		// Uma classe chamada Aluno
	String nome; 	// Atributo nome
}
public class Aula { // Única Classe pública = nome do arquivo
	public static void main(String [] args) { 
	
		//Vamos criar  umm obbjeto
		
		var a1 = new Aluno();		// Operador new cria novo objetto
		a1.nome = "Mayara";			// Define valor ddo atributo nome
									// a1 é uma referenncia a cada objeto
		var a2 = new  Aluno();
		a2.nome = "David";
		
		var a3 = new Aluno();
		a3.nome = "João";
		
		System.out.println("Exibindo objetos: ");
		System.out.println(a1.nome);
		System.out.println(a2.nome);
		System.out.println(a3.nome);
		
	}
}