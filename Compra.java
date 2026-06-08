package lojapedro;

public class Compra {
	//atributos
	private Cliente cliente;
	private Produto produto;
	private int quantidade;
	
		
		public void Compra (Cliente clie, Produto pro, int qtd) {
			this.cliente = clie;
			this.produto = pro;
			this.quantidade = qtd;
			
		}


		public Cliente getCliente() {
			return cliente;
		}


		public void setCliente(Cliente cliente) {
			this.cliente = cliente;
		}


		public Produto getProduto() {
			return produto;
		}


		public void setProduto(Produto produto) {
			this.produto = produto;
		}


		public int getQuantidade() {
			return quantidade;
		}


		public void setQuantidade(int quantidade) {
			this.quantidade = quantidade;
		}	
		
			
}
