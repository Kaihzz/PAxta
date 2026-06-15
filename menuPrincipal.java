package lojapedro;
import java.util.Scanner;
public class menuPrincipal {

	public static void main(String[] args) {
		
		int menu;
		int indiceCliente = 0;
		Cliente cliente[] = new Cliente[100];
		Scanner tecScanner = new Scanner(System.in);
		
		do {
		System.out.println("====== Loja do Pedro ======");
		System.out.println("1 - Cadastrar novo cliente");
		System.out.println("2 - Mostrar clientes ");
		System.out.println("===========================");
		System.out.print("Insira uma opção: ");
		menu = tecScanner.nextInt();
		
		switch(menu) {
		case 1:
		System.out.println("=== Cadastrar novo Cliente ===");
		System.out.println("Nome do cliente: ");
		String nome = tecScanner.nextLine();
		tecScanner.nextLine();
		System.out.println("CPF do cliente: ");
		String cpf = tecScanner.nextLine();
		tecScanner.nextLine();
		System.out.println("Saldo do cliente: ");
		Double saldo = tecScanner.nextDouble();
		
		cliente[indiceCliente] = new Cliente(nome, cpf, saldo);
		indiceCliente++;
		break;
		case 2:
			for(int i = 0; i < indiceCliente; i++) {
			System.out.println("Cliente Nº " + (i + 1) + cliente[i].mostrarInformacoes());
			
			}
			
		}
		
				}
		while(menu != 0);
		
			
		
	}

}
