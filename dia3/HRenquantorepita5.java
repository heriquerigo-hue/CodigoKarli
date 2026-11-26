import java.util.Scanner;
public class HRenquantorepita5 {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		String nomeProduto;
		int quantEstoque, quantVendas, quantVendida, varControle;
		System.out.println("Digite o nome do produto: ");
		nomeProduto entrada.nextLine();
		System.out.println("Digite a quantidade em estoque: ");
		quantEstoque entrada.nextInt();
		System.out.println("Quantas vendas quer registrar?: ");
		quantVendas = entrada.nextInt();
		for (varCon = 1; varCon <= quantVendas; varCon = varCon + 1) {
			System.out.println("\n========== VENDA " + varCon + " ==========");
			System.out.println("Digite a quantidade que deseja vender: ");
			quantVendida = entrada.nextInt();
			if (quantVendida > 0 && quantEstoque >= quantVendida) {
				quantEstoque = quantEstoque - quantVendida;
				System.out.println("Produto vendido: " + nomeProduto);
				System.out.println("Estoque restante: " + quantEstoque);
			}
			else {
				System.out.println("Não é possível realizar a venda!");
				System.out.println("Falta de estoque!");
				System.out.println("Estoque disponível: " + quantEstoque);
			}
		}
		System.out.println("Registro de vendas finalizado com sucesso!");
	}
}