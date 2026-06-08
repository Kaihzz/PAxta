package lojapedro;
import lojapedro.Compra;
import lojapedro.Produto;

public class Cliente {
	//atributos
	private String nome = null;
	private String cpf = null;
	private double saldo = 0.0;
	
	//métodos
	public void Cliente (String nom, String fpc, double sal) {
		this.nome = nom;
		this.cpf = fpc;
		this.saldo = sal;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCpf() {
		return cpf;
	}
	
		public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	public String mostrarInformacoes() {
		return "O nome do cliente é " + getNome() + "\nCPF é " + getCpf() + 
				"\nO saldo " + getSaldo();
	}
	
}

