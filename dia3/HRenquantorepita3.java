	import java.util.Scanner;
	public class HRenquantorepita3 {
		public static void main(String[] args) {
			Scanner entrada = new Scanner(System.in);
			int quantEstoque, quantVendidos, quantRestante;
			String nomeProduto, respostaUsuario;
			do {
				System.out.println("Informe o nome do produto: ");
				nomeProduto = entrada.nextLine();
				System.out.println("Informe a quantidade em estoque: ");
				quantEstoque = entrada.nextInt();
				System.out.println("Informe a quantidade de produtos vendidos: ");
				quantVendidos = entrada.nextInt();
				if (quantEstoque >= quantVendidos && quantVendidos > 0) {
					quantRestante = quantEstoque - quantVendidos;
					System.out.println("\n=========== RESUMO DAS OPERAÇÕES ============");
					System.out.println("Produto: " + nomeProduto);
					System.out.println("Quantidade restante em estoque: " + quantRestante);
				}
				else {
					System.out.println("Estoque insuficiente ou quantidade inválida.");
				}
				System.out.println("Deseja registrar outra venda? (S/N)");
				respostaUsuario = entrada.nextLine();
			} while (respostaUsuario != "N");
			System.out.println("Programa encerrado com sucesso.");
		}
	}