package excessoesExercicio;


public class Eletro extends Produto {

	private Integer voltagem;

	public Eletro(String cod, String nome, Integer estoque, String cor, Integer voltagem) {
		super(cod, nome, estoque, cor);
		this.voltagem = voltagem;
	}

	public Integer getVoltagem() {
		return voltagem;
	}
	
	public String exibirInfo() {

		return "Código: " + super.getCod() + "\nNome: " + super.getNome() + "\nEstoque: " + super.getEstoque() + "\nCor: " + super.getCor() ;	
	}

	public void setVoltagem(Integer voltagem) {
		this.voltagem = voltagem;
	}
	
	@Override
	public String toString() {
		return "Eletrodomestico [voltagem=" + voltagem + "]";
	}
}
