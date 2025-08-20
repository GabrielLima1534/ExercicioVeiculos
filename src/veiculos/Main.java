package veiculos;

public class Main {

	public static void main(String[] args) {
		
		Veiculos veiculo = new Veiculos("celta rebaixado","preto", 200);
		Carro carro = new Carro("Celta rebaixado","preto", 200);
		
		veiculo.iniciar();
		carro.iniciar();
	}

}
