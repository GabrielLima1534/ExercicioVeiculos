package veiculos;

public class Veiculos {
	
	private String nome;
	private String cor;
	private double preco;
	public Veiculos(String nome, String cor, double preco) {
		super();
		this.nome = nome;
		this.cor = cor;
		this.preco = preco;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	public double getPreco() {
		return preco;
	}
	public void setPreco(double preco) {
		this.preco = preco;
	}
	
	public void iniciar() {
		System.out.println("veiculo está iniciando...");
	}
	
	

}
