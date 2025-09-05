package excessoesExercicio;

public class Produto {
	private String cod;
	private String nome;
	private Integer estoque;
	private String cor;
	
	public Produto(String cod, String nome, Integer estoque, String cor){
		this.cod = cod;
		this.nome = nome;
		this.estoque = estoque;
		this.cor = cor;
	}

	public String getCod() {
		return cod;
	}

	public void setCod(String cod) {
		this.cod = cod;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getEstoque() {
		return estoque;
	}

	public void setEstoque(Integer estoque) {
		this.estoque = estoque;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String exibirInfo() {

		return "Código: " + cod + "\nNome: " + nome + "\nEstoque: " + estoque + "\nCor: " + cor ;	
	}
	
	@Override
	public String toString() {
		return "Produto [cod=" + cod + ", nome=" + nome + ", estoque=" + estoque + ", cor=" + cor + "]";
	}
	
	
	
	
	
	
	
	
}
