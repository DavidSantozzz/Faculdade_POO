package aula20260306; //Nome do pacote

class Aluno{ // Objeto Aluno
	String nome; //Atributo nome
}

public class Instancia_de_Objetos { //Nome da classe e inicio do bloco da classe
	//Bloco principal abaixo
	public static void main( String[] args ) {
		System.out.println("Boa noite a todos");
		//Criando um objeto abaixo:
		var a1 = new Aluno(); //Instanciando a Classe
		a1.nome="Mayara";//Dando um nome a ao objeto
		
		var a2 = new Aluno(); //Instanciando a Classe
		a2.nome="David";//Dando um nome a ao objeto
		
		System.out.println("Exibindo objetos:"); //Exibe texto no console
		System.out.println(a1.nome);//Exibe atributo nome do objeto Aluno(Mayara)
		System.out.println(a2.nome);//Exibe atributo nome do objeto Aluno(David)
	}
}
