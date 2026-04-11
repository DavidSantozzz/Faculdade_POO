package aula202604110_04;

import java.util.ArrayList;

class Profissional{
	private static ArrayList<Profissional> lista;//Lista é atributo privado e estatico
	private static int contador;
	private int id;
	protected String nome;
	
	static {//atributos estaticos devem ser inicializados pelo consultor estatico
		contador= 0;
		lista= new ArrayList<Profissional>();
	}
	
	public Profissional() { //Construtor sem parametro
		nome="Fulano";
		inicializar();
	}
	public Profissional(String nome) { //Construtor com parametro
		this.nome=nome;
		inicializar();
	}
	protected void inicializar() {
		id = ++contador;
		lista.add(this);//Cada novo objeto adiciona a si mesmo na lista
	}
	
	public void exibir() {
		System.out.println("ID: " +  id + "\tNome: " + nome);
	}
	
	public  static void exibirTodos() {
		System.out.println("\nExibindo todos os  profissionais: ");
		for (var profissional : lista) {
			profissional.exibir();
		}
	}
}

class Desenvolvedor extends Profissional {
	public  Desenvolvedor() {
		super();
		inicializar();
	}
	public Desenvolvedor(String nome) {
		super(nome);
		inicializar();
	}
}
public class Aula {
	public static void main (String[]args) {
		var p1=new Profissional(); //Fulano
		var p2=new Profissional(); 
		
		p1.exibir(); //objeto.metodo
		p2.exibir();
		
		new Profissional("Cicrano");//Não foi referenciado
		
		System.out.println("Agora vou exibir todos: ");
		Profissional.exibirTodos();//Classe.metodo()
	}
}
