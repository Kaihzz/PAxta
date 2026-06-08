package lojapedro;

public class Produto {
	private String nome;
	private double preco;
	private int estoque;
	
	public Produto(String nom, double pre, int esto) {
		this.nome = nom;
		this.preco = pre;
		this.estoque = esto;
		
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public int getEstoque() {
		return estoque;
	}

	public void setEstoque(int estoque) {
		this.estoque = estoque;
	}
	
}
