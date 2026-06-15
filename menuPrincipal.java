package lojapedro;
import java.util.Scanner;
public class menuPrincipal {

	public static void main(String[] args) {
		
		int menu;
		Scanner tecScanner = new Scanner(System.in);
		
		do {
		System.out.println("====== Loja do Pedro ======");
		System.out.println("1 - Cadastrar novo cliente");
		System.out.println("2 - Mostrar clientes ");
		System.out.println("===========================");
		System.out.print("Insira uma opção: ");
		menu = tecScanner.nextInt();
				}
		while(menu != 0);
		
			switch(menu) {
			case 1:
			System.out.println("=== Cadastrar novo Cliente ===");
			System.out.println("Nome do cliente: ");
			String nome = tecScanner.nextLine();
			case 2:
				System.out.println("");
			}
		
	}

}
