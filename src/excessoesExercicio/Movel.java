package excessoesExercicio;

public class Movel extends Produto{
	private String material;

	public Movel(String cod, String nome, Integer estoque, String cor, String material) {
		super(cod, nome, estoque, cor);
		this.material = material;
	}

	public String getMaterial() {
		return material;
	}

	public void setMaterial(String material) {
		this.material = material;
	}
	
	public String exibirInfo() {

		return "Código: " + super.getCod() + "\nNome: " + super.getNome() + "\nEstoque: " + super.getEstoque() + "\nCor: " + super.getCor()  + "\nMaterial: " + this.material;	
	}
}