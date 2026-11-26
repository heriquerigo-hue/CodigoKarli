import java.util.Scanner;
public class HRenquantorepita2 {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		float quantPessoas, consumo, media;
		int contador = 0, quantSetores;
		String nomeSetor;
		System.out.println("Informe o número de setores: ");
		quantSetores = entrada.nextInt();
		while (contador < quantSetores) {
			System.out.println("Digite o nome do setor: ");
			nomeSetor = entrada.nextLine();
			System.out.println("Informe a quantidade de pessoas: ");
			quantPessoas = entrada.nextFloat();
			System.out.println("Informe o consumo de água em litros: ");
			consumo = entrada.nextFloat();
			media = consumo/quantPessoas;
			System.out.println("Nome do setor: " + nomeSetor);
			System.out.println("Quantidade de pessoas: " + quantPessoas);
			System.out.println("Consumo: " + consumo + " litros.");
			System.out.println("Consumo médio por pessoa: " + media);
			if (media <= 50) {
				System.out.println("Consumo adequado."); // erro
			}
			else {
				System.out.println("Atenção: consumo elevado.");
			}
			contador +=1;
		}
	}
}