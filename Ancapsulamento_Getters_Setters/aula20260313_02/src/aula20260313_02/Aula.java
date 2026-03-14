package aula20260313_02;
import outropacote.Carro;

public class Aula {
	public static void main(String[] args) {
		var a1 = new Aluno();
		a1.nome= "João";
		a1.setIdade(20);
		a1.setNota(10);
		
		var a2 = new Aluno();
		a2.nome= "João";
		a2.setNota(18);
		a2.setIdade(-5);
		
		var c1=new Carro();
		c1.modelo="Civic";
		
		var c2=new Carro();
		c2.modelo="Monza";
		
		var c3=new Carro();
		c3.modelo="C3";
	}
	
}
