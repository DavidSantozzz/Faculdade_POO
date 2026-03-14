package aula20260313_02;

public class Aluno {
	String nome;
	private int idade;
	private double nota;
	
	void setIdade(int novaIdade) {//metodo setter para idade
		idade = novaIdade >= 0 ? novaIdade : 0;
	}
	
	void setNota(double novaNota) {//metodo setter para nota
		if(novaNota >= 0 && novaNota <= 0) {
			nota=novaNota;
		}else {
			nota=0;
		}
	}
	
	int getIdade() {//Metodo getter
		return idade;
	}
	
	double getNota() {//Metodo getter
		return nota;
	}
	
	void aniversario() {
		idade++;
		System.out.println("Feliz aniversario "+ nome + " , sua idade agora é " + idade);
	}
	
	void exibir() {
		System.out.println("Aluno" + nome + "com idade" + idade);
	}
}
