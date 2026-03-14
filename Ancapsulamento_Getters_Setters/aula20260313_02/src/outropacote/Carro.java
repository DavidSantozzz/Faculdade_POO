package outropacote;

//Classe publica Carro no arquivo Carro.java
public class Carro {
	public String modelo; //Atributo modelo tipo string
	private int ano;//Atributo ano tipo int
	
	public void setAno(int anoFabricacao) {//Metodo para que o ano do carro seja apartir do ano 1900, se não, 
		if(anoFabricacao < 0) {
			ano = 1900;
		}else {
			System.out.println("O carro deve ser a partir de 1900!");
		}
	}
}
