package veiculos;

public class Carro extends Veiculos{

	public Carro(String nome, String cor, double preco) {
		super(nome, cor, preco);
		}
	
	public void iniciar() {
		System.out.print("O carro está iniciando...");
	}
	

}
