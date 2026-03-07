package aula20260306;

class Pessoa{//Classe pessoa
	String nome;//atributo
	int idade;//atributo
	double altura;//atributo
	
	//void retorna vazio=nada
	void exibir() {//Método que exibi os atributos
		System.out.println("Olá meu nome é " + nome + ", tenho " + idade + " e tenho " + altura + " de altura");
	}
	void atividade(){
		System.out.println(nome + " Estuda!");
	}
	void aniversario() {
		idade++;
		System.out.println("Feliz aniversario "+ nome + " , sua idade agora é " + idade);
	}
	int anoNascimento() { //Retorna o ano de nascimento
		return 2025 - idade;
	}
}

public class Exericio02 {
	public static void main(String[] args) {
		//Crie um objeto atribuindo nome e idade
		var objeto = new Pessoa();
		objeto.nome="David";
		objeto.idade=19;
		objeto.altura=1.80;
		objeto.exibir();//Chamando o método na classe
		objeto.atividade();//Chamando o método na classe
		objeto.anoNascimento();
		System.out.println( objeto.nome + " nasceu em: " + objeto.anoNascimento());
		
		
		var BelezaEmPessoa = new Pessoa();
		BelezaEmPessoa.nome="Sofia";
		BelezaEmPessoa.idade=17;
		BelezaEmPessoa.altura=1.68;
		BelezaEmPessoa.exibir();//Chamando o método na classe
		BelezaEmPessoa.aniversario();//Chamando o método na classe
		
	}
}