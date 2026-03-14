package aula20260313;

class Pessoa{//Classe pessoa
	String nome;//atributo
	private int idade;//atributo privado: Somente pode ser acessado por metodos da própria classe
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
	void setIdade(int novaIdade) {//Metodo
		if(novaIdade >= 0) {//Idade possui valor valido?
			idade = novaIdade; //Atribui o valor
		}else {//Se nçao, atribui mensagem de erro
			System.out.println("Proibido atribuir idade negativa");
		}
	}
}

public class Aula {
	public static void main(String[] args) {
		//Crie um objeto atribuindo nome e idade
		var objeto = new Pessoa();
		objeto.nome="David";
		objeto.setIdade(20);
		objeto.altura=1.80;
		objeto.exibir();//Chamando o método na classe
		objeto.atividade();//Chamando o método na classe
		objeto.anoNascimento();//Chamando o método na classe
		System.out.println( objeto.nome + " nasceu em: " + objeto.anoNascimento());
		
		
		var BelezaEmPessoa = new Pessoa();
		BelezaEmPessoa.nome="Sofia";
		BelezaEmPessoa.setIdade(30);
		BelezaEmPessoa.altura=1.68;
		BelezaEmPessoa.exibir();//Chamando o método na classe
		BelezaEmPessoa.aniversario();//Chamando o método na classe
		
		var Teste = new Pessoa();
		Teste.nome="Teste";
		Teste.setIdade(10);
		Teste.altura=1.50;
		Teste.exibir();//Chamando o método na classe
		Teste.aniversario();//Chamando o método na classe
	}
}