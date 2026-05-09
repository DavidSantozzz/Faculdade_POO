package aula_20260508;

class MinhaThread{
	private String nome;
	public MinhaThread(String nome) {
		System.out.println("Construtor MinhaThread" + nome);
		this.nome=nome;
	}
}

public class Aula {
	public static void main(String[] args) throws InterruptedException {
		for (int i=0; i < 5; i++) {
			System.out.println(i);
			Thread.sleep(1000);
		}
	}
}
