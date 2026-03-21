package aula20260320_02;

class Aluno{
	protected String nome;// Com "protected" o atributo é acessivel
						  // apenas pela classe e suas subclasses
	
	public Aluno() {
		nome = "Fulano";
		System.out.println("Construtor de aluno " + nome);
	}
	
	public Aluno(String nomeAluno) {
		nome = nomeAluno;
		System.out.println("Construtor de aluno " + nome);
	}
	
	public void exibir() {
		System.out.println("Exibindo aluno: " + nome);
	}
	
	public void atividade() {
		System.out.println("Aluno " + nome + " estuda.");
	}
}

//AlunoComp é um Aluno.A classe AlunoComp herda Aluno
class AlunoComp extends Aluno {
	private String linguagem = "java"; //Atributo exclusivo de AlunoComp
	
	public AlunoComp(String nomeAluno) {
		//nome= nomeAluno;
		super(nomeAluno);//Invocando o contrutor da superclasse.
	}
	
	public void setLinguagem(String nomeLinguagem) {
		linguagem= nomeLinguagem;
		System.out.println("A linguagem que " + nome + " estuda é " + linguagem);	
	}
	
	public String getLinguagem() {
		return linguagem;
	}

	public void programar() {
		System.out.println("Aluno " + nome + " programa em " + linguagem);
	}
	
	@Override
	public void atividade() {
		System.out.println("AlunoComp " + nome + " estuda programando");
	}
}

public class ExemploHeranca {
	public static void main(String[] args) {
		System.out.println("Exemplo usando herança em POO.");
		
		var a1 = new Aluno("João"); //Cria novo objeto aluno
		a1.exibir(); //Invoca o método exibir()
		a1.atividade(); //Invoca o método atividade()
		
		var a2 = new AlunoComp("Sofia"); //Cria novo objeto aluno
		a2.exibir(); //Invoca o método exibir()
		a2.atividade(); //Invoca o método atividade()
		a2.setLinguagem("Amor");

		
		var a3 = new AlunoComp("David"); //Cria novo objeto aluno
		a3.exibir(); //Invoca o método exibir()
		a3.atividade(); //Invoca o método atividade()
		a3.setLinguagem("Python");
		a3.programar();
	}
}
